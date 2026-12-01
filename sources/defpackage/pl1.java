package defpackage;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
public final class pl1 {
    public float a;
    public float b;
    public int c;
    public StaticLayout d;
    public TextPaint e;
    public final ArrayList f = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public cm h;
    public final rl1 i;

    public pl1(rl1 rl1Var) {
        this.i = rl1Var;
    }

    public final void a(int i, TextPaint textPaint, CharSequence charSequence) {
        this.e = textPaint;
        this.c = i;
        StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.1f, 0.0f, false);
        this.d = staticLayout;
        rl1 rl1Var = this.i;
        a87 a87Var = rl1Var.Q0;
        ArrayList arrayList = this.f;
        if (a87Var != null && a87Var.N0) {
            arrayList.clear();
        } else {
            lua.b(rl1Var, staticLayout, -1, i, null, arrayList);
        }
        this.h = gm.update(0, (View) rl1Var, false, this.h, this.d);
    }
}
