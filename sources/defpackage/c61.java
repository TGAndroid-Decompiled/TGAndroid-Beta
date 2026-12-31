package defpackage;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
public final class c61 {
    public float a;
    public float b;
    public int c;
    public StaticLayout d;
    public TextPaint e;
    public final ArrayList f = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public ln h;
    public final d61 i;

    public c61(d61 d61Var) {
        this.i = d61Var;
    }

    public final void a(int i, TextPaint textPaint, CharSequence charSequence) {
        this.e = textPaint;
        this.c = i;
        StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.1f, 0.0f, false);
        this.d = staticLayout;
        d61 d61Var = this.i;
        z77 z77Var = d61Var.i;
        ArrayList arrayList = this.f;
        if (z77Var != null && z77Var.N0) {
            arrayList.clear();
        } else {
            ssa.b(d61Var.a, staticLayout, -1, i, null, arrayList);
        }
        this.h = pn.update(0, (View) d61Var.a, false, this.h, this.d);
    }
}
