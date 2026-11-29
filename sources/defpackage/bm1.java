package defpackage;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
public final class bm1 {
    public float a;
    public float b;
    public int c;
    public StaticLayout d;
    public TextPaint e;
    public final ArrayList f = new ArrayList();
    public final AtomicReference g = new AtomicReference();
    public dn h;
    public final dm1 i;

    public bm1(dm1 dm1Var) {
        this.i = dm1Var;
    }

    public final void a(int i, TextPaint textPaint, CharSequence charSequence) {
        this.e = textPaint;
        this.c = i;
        StaticLayout staticLayout = new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.1f, 0.0f, false);
        this.d = staticLayout;
        dm1 dm1Var = this.i;
        s67 s67Var = dm1Var.Q0;
        ArrayList arrayList = this.f;
        if (s67Var != null && s67Var.N0) {
            arrayList.clear();
        } else {
            isa.b(dm1Var, staticLayout, -1, i, null, arrayList);
        }
        this.h = hn.update(0, (View) dm1Var, false, this.h, this.d);
    }
}
