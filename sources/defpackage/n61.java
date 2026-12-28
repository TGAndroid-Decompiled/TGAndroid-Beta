package defpackage;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
public final class n61 {
    public float a;
    public float b;
    public int c;
    public StaticLayout d;
    public TextPaint e;
    public final ArrayList f = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public jn h;
    public final o61 i;

    public n61(o61 o61Var) {
        this.i = o61Var;
    }

    public final void a(int i, TextPaint textPaint, CharSequence charSequence) {
        this.e = textPaint;
        this.c = i;
        StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.1f, 0.0f, false);
        this.d = staticLayout;
        o61 o61Var = this.i;
        xa7 xa7Var = o61Var.i;
        ArrayList arrayList = this.f;
        if (xa7Var != null && xa7Var.N0) {
            arrayList.clear();
        } else {
            pxa.b(o61Var.a, staticLayout, -1, i, null, arrayList);
        }
        this.h = nn.update(0, (View) o61Var.a, false, this.h, this.d);
    }
}
