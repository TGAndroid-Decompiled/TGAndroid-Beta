package defpackage;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
public final class fdb {
    public final wa8 a;
    public final lm b;
    public final TextPaint c;
    public final StaticLayout d;
    public final float e;
    public final float f;
    public float g;
    public boolean h;
    public int i;

    public fdb(ya8 ya8Var, wa8 wa8Var) {
        float f;
        this.a = wa8Var;
        this.b = new lm(ya8Var, 0L, 360L, q53.h);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(gl.M(14.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(gl.M(3.0f), 0.0f, gl.M(1.0f), 805306368);
        StaticLayout staticLayout = new StaticLayout(ue6.M0(2131744124, null), textPaint, gl.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
