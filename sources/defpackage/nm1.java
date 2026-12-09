package defpackage;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
public final class nm1 {
    public float a;
    public float b;
    public int c;
    public StaticLayout d;
    public TextPaint e;
    public final ArrayList f = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public xm h;
    public final pm1 i;

    public nm1(pm1 pm1Var) {
        this.i = pm1Var;
    }

    public final void a(int i, TextPaint textPaint, CharSequence charSequence) {
        this.e = textPaint;
        this.c = i;
        StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.1f, 0.0f, false);
        this.d = staticLayout;
        pm1 pm1Var = this.i;
        pa7 pa7Var = pm1Var.P0;
        ArrayList arrayList = this.f;
        if (pa7Var != null && pa7Var.N0) {
            arrayList.clear();
        } else {
            wxa.b(pm1Var, staticLayout, -1, i, null, arrayList);
        }
        this.h = bn.update(0, (View) pm1Var, false, this.h, this.d);
    }
}
