package defpackage;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
public final class cm1 {
    public float a;
    public float b;
    public int c;
    public StaticLayout d;
    public TextPaint e;
    public final ArrayList f = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public km h;
    public final em1 i;

    public cm1(em1 em1Var) {
        this.i = em1Var;
    }

    public final void a(int i, TextPaint textPaint, CharSequence charSequence) {
        this.e = textPaint;
        this.c = i;
        StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.1f, 0.0f, false);
        this.d = staticLayout;
        em1 em1Var = this.i;
        t87 t87Var = em1Var.Q0;
        ArrayList arrayList = this.f;
        if (t87Var != null && t87Var.N0) {
            arrayList.clear();
        } else {
            fva.b(em1Var, staticLayout, -1, i, null, arrayList);
        }
        this.h = om.update(0, (View) em1Var, false, this.h, this.d);
    }
}
