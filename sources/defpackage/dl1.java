package defpackage;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
public final class dl1 {
    public float a;
    public float b;
    public int c;
    public StaticLayout d;
    public TextPaint e;
    public final ArrayList f = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public dm h;
    public final fl1 i;

    public dl1(fl1 fl1Var) {
        this.i = fl1Var;
    }

    public final void a(int i, TextPaint textPaint, CharSequence charSequence) {
        this.e = textPaint;
        this.c = i;
        StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.1f, 0.0f, false);
        this.d = staticLayout;
        fl1 fl1Var = this.i;
        a77 a77Var = fl1Var.Q0;
        ArrayList arrayList = this.f;
        if (a77Var != null && a77Var.N0) {
            arrayList.clear();
        } else {
            hta.b(fl1Var, staticLayout, -1, i, null, arrayList);
        }
        this.h = hm.update(0, (View) fl1Var, false, this.h, this.d);
    }
}
