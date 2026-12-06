package defpackage;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
public final class im1 {
    public float a;
    public float b;
    public int c;
    public StaticLayout d;
    public TextPaint e;
    public final ArrayList f = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public qm h;
    public final km1 i;

    public im1(km1 km1Var) {
        this.i = km1Var;
    }

    public final void a(int i, TextPaint textPaint, CharSequence charSequence) {
        this.e = textPaint;
        this.c = i;
        StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.1f, 0.0f, false);
        this.d = staticLayout;
        km1 km1Var = this.i;
        k97 k97Var = km1Var.P0;
        ArrayList arrayList = this.f;
        if (k97Var != null && k97Var.N0) {
            arrayList.clear();
        } else {
            axa.b(km1Var, staticLayout, -1, i, null, arrayList);
        }
        this.h = um.update(0, (View) km1Var, false, this.h, this.d);
    }
}
