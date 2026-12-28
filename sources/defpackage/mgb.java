package defpackage;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
public final class mgb {
    public final ze8 a;
    public final sn b;
    public final TextPaint c;
    public final StaticLayout d;
    public final float e;
    public final float f;
    public float g;
    public boolean h;
    public int i;

    public mgb(bf8 bf8Var, ze8 ze8Var) {
        float f;
        this.a = ze8Var;
        this.b = new sn(bf8Var, 0L, 360L, h63.h);
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        textPaint.setTextSize(nm.M(14.0f));
        textPaint.setColor(-1);
        textPaint.setShadowLayer(nm.M(3.0f), 0.0f, nm.M(1.0f), 805306368);
        StaticLayout staticLayout = new StaticLayout(ki6.M0(2131743930, null), textPaint, nm.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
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
