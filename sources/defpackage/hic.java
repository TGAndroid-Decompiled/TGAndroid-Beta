package defpackage;

import android.text.TextPaint;
public final class hic extends kic {
    public static boolean h = true;
    public final int e;
    public final vwb f;

    public hic(String str, int i, vwb vwbVar) {
        super(str, (vwb) null);
        this.e = i;
        this.f = vwbVar;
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
                    i2 = cyb.Sc;
                } else {
                    i2 = cyb.Qc;
                }
                textPaint.setColor(cyb.v0(null, i2, false));
            } else {
                if (z) {
                    i = cyb.Rc;
                } else {
                    i = cyb.Pc;
                }
                textPaint.setColor(cyb.v0(null, i, false));
            }
        }
        vwb vwbVar = this.f;
        if (vwbVar != null) {
            vwbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
