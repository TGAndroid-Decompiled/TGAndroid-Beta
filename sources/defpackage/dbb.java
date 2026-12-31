package defpackage;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
public final class dbb {
    public final vb8 a;
    public final un b;
    public final TextPaint c;
    public final StaticLayout d;
    public final float e;
    public final float f;
    public float g;
    public boolean h;
    public int i;

    public dbb(xb8 xb8Var, vb8 vb8Var) {
        float f;
        this.a = vb8Var;
        this.b = new un(xb8Var, 0L, 360L, t43.h);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(pm.M(14.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(pm.M(3.0f), 0.0f, pm.M(1.0f), 805306368);
        StaticLayout staticLayout = new StaticLayout(rf6.M0(2131743894, null), textPaint, pm.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
