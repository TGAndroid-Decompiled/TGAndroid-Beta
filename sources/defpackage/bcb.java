package defpackage;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
public final class bcb {
    public final r98 a;
    public final mm b;
    public final TextPaint c;
    public final StaticLayout d;
    public final float e;
    public final float f;
    public float g;
    public boolean h;
    public int i;

    public bcb(t98 t98Var, r98 r98Var) {
        float f;
        this.a = r98Var;
        this.b = new mm(t98Var, 0L, 360L, v43.h);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(hl.M(14.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(hl.M(3.0f), 0.0f, hl.M(1.0f), 805306368);
        StaticLayout staticLayout = new StaticLayout(xd6.M0(2131744126, null), textPaint, hl.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
