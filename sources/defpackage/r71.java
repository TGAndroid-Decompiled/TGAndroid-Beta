package defpackage;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
public final class r71 {
    public float a;
    public float b;
    public int c;
    public StaticLayout d;
    public TextPaint e;
    public final ArrayList f = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public wn h;
    public final s71 i;

    public r71(s71 s71Var) {
        this.i = s71Var;
    }

    public final void a(int i, TextPaint textPaint, CharSequence charSequence) {
        this.e = textPaint;
        this.c = i;
        StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.1f, 0.0f, false);
        this.d = staticLayout;
        s71 s71Var = this.i;
        vh7 vh7Var = s71Var.i;
        ArrayList arrayList = this.f;
        if (vh7Var != null && vh7Var.N0) {
            arrayList.clear();
        } else {
            r8b.b(s71Var.a, staticLayout, -1, i, null, arrayList);
        }
        this.h = ao.update(0, (View) s71Var.a, false, this.h, this.d);
    }
}
