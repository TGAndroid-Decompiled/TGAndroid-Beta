package defpackage;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
public final class tab {
    public final k88 a;
    public final lm b;
    public final TextPaint c;
    public final StaticLayout d;
    public final float e;
    public final float f;
    public float g;
    public boolean h;
    public int i;

    public tab(m88 m88Var, k88 k88Var) {
        float f;
        this.a = k88Var;
        this.b = new lm(m88Var, 0L, 360L, t43.h);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(gl.M(14.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(gl.M(3.0f), 0.0f, gl.M(1.0f), 805306368);
        StaticLayout staticLayout = new StaticLayout(sc6.M0(2131744126, null), textPaint, gl.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
