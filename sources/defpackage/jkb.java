package defpackage;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
public final class jkb {
    public final tg8 a;
    public final gn b;
    public final TextPaint c;
    public final StaticLayout d;
    public final float e;
    public final float f;
    public float g;
    public boolean h;
    public int i;

    public jkb(vg8 vg8Var, tg8 tg8Var) {
        float f;
        this.a = tg8Var;
        this.b = new gn(vg8Var, 0L, 360L, a73.h);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(bm.M(14.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(bm.M(3.0f), 0.0f, bm.M(1.0f), 805306368);
        StaticLayout staticLayout = new StaticLayout(wi6.M0(2131743958, null), textPaint, bm.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.d = staticLayout;
        if (staticLayout.getLineCount() > 0) {
            f = staticLayout.getLineLeft(0);
        } else {
            f = 0.0f;
        }
        this.e = f;
        this.f = staticLayout.getLineCount() > 0 ? staticLayout.getLineWidth(0) : 0.0f;
    }
}
