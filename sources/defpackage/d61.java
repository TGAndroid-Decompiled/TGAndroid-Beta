package defpackage;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
public final class d61 {
    public float a;
    public float b;
    public int c;
    public StaticLayout d;
    public TextPaint e;
    public final ArrayList f = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public xm h;
    public final e61 i;

    public d61(e61 e61Var) {
        this.i = e61Var;
    }

    public final void a(int i, TextPaint textPaint, CharSequence charSequence) {
        this.e = textPaint;
        this.c = i;
        StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.1f, 0.0f, false);
        this.d = staticLayout;
        e61 e61Var = this.i;
        fc7 fc7Var = e61Var.i;
        ArrayList arrayList = this.f;
        if (fc7Var != null && fc7Var.N0) {
            arrayList.clear();
        } else {
            d1b.b(e61Var.a, staticLayout, -1, i, null, arrayList);
        }
        this.h = bn.update(0, (View) e61Var.a, false, this.h, this.d);
    }
}
