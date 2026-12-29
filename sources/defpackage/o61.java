package defpackage;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
public final class o61 {
    public float a;
    public float b;
    public int c;
    public StaticLayout d;
    public TextPaint e;
    public final ArrayList f = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public jn h;
    public final p61 i;

    public o61(p61 p61Var) {
        this.i = p61Var;
    }

    public final void a(int i, TextPaint textPaint, CharSequence charSequence) {
        this.e = textPaint;
        this.c = i;
        StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.1f, 0.0f, false);
        this.d = staticLayout;
        p61 p61Var = this.i;
        dc7 dc7Var = p61Var.i;
        ArrayList arrayList = this.f;
        if (dc7Var != null && dc7Var.N0) {
            arrayList.clear();
        } else {
            kza.b(p61Var.a, staticLayout, -1, i, null, arrayList);
        }
        this.h = nn.update(0, (View) p61Var.a, false, this.h, this.d);
    }
}
