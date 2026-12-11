package defpackage;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
public final class km1 {
    public float a;
    public float b;
    public int c;
    public StaticLayout d;
    public TextPaint e;
    public final ArrayList f = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public wm h;
    public final mm1 i;

    public km1(mm1 mm1Var) {
        this.i = mm1Var;
    }

    public final void a(int i, TextPaint textPaint, CharSequence charSequence) {
        this.e = textPaint;
        this.c = i;
        StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.1f, 0.0f, false);
        this.d = staticLayout;
        mm1 mm1Var = this.i;
        ca7 ca7Var = mm1Var.P0;
        ArrayList arrayList = this.f;
        if (ca7Var != null && ca7Var.N0) {
            arrayList.clear();
        } else {
            qxa.b(mm1Var, staticLayout, -1, i, null, arrayList);
        }
        this.h = an.update(0, (View) mm1Var, false, this.h, this.d);
    }
}
