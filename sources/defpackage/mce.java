package defpackage;

import android.text.TextPaint;
public final class mce extends pce {
    public static boolean h = true;
    public final int e;
    public final gqd f;

    public mce(String str, int i, gqd gqdVar) {
        super(str, (gqd) null);
        this.e = i;
        this.f = gqdVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        int i;
        int i2;
        super.updateDrawState(textPaint);
        int i3 = this.e;
        if (i3 == 2) {
            textPaint.setColor(-1);
        } else {
            boolean z = h;
            if (i3 == 1) {
                if (z) {
                    i2 = ord.Sc;
                } else {
                    i2 = ord.Qc;
                }
                textPaint.setColor(ord.v0(null, i2, false));
            } else {
                if (z) {
                    i = ord.Rc;
                } else {
                    i = ord.Pc;
                }
                textPaint.setColor(ord.v0(null, i, false));
            }
        }
        gqd gqdVar = this.f;
        if (gqdVar != null) {
            gqdVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
