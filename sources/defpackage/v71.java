package defpackage;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
public final class v71 {
    public float a;
    public float b;
    public int c;
    public StaticLayout d;
    public TextPaint e;
    public final ArrayList f = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public yn h;
    public final w71 i;

    public v71(w71 w71Var) {
        this.i = w71Var;
    }

    public final void a(int i, TextPaint textPaint, CharSequence charSequence) {
        this.e = textPaint;
        this.c = i;
        StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.1f, 0.0f, false);
        this.d = staticLayout;
        w71 w71Var = this.i;
        qh7 qh7Var = w71Var.i;
        ArrayList arrayList = this.f;
        if (qh7Var != null && qh7Var.N0) {
            arrayList.clear();
        } else {
            z7b.b(w71Var.a, staticLayout, -1, i, null, arrayList);
        }
        this.h = co.update(0, (View) w71Var.a, false, this.h, this.d);
    }
}
