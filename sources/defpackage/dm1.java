package defpackage;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
public final class dm1 {
    public float a;
    public float b;
    public int c;
    public StaticLayout d;
    public TextPaint e;
    public final ArrayList f = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public lm h;
    public final fm1 i;

    public dm1(fm1 fm1Var) {
        this.i = fm1Var;
    }

    public final void a(int i, TextPaint textPaint, CharSequence charSequence) {
        this.e = textPaint;
        this.c = i;
        StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.1f, 0.0f, false);
        this.d = staticLayout;
        fm1 fm1Var = this.i;
        u87 u87Var = fm1Var.Q0;
        ArrayList arrayList = this.f;
        if (u87Var != null && u87Var.N0) {
            arrayList.clear();
        } else {
            fva.b(fm1Var, staticLayout, -1, i, null, arrayList);
        }
        this.h = pm.update(0, (View) fm1Var, false, this.h, this.d);
    }
}
