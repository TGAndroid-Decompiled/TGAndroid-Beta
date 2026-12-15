package defpackage;

import android.text.TextPaint;
public final class nic extends kic {
    public final int e;
    public final vwb f;

    public nic(String str, int i, vwb vwbVar) {
        super(str, (vwb) null);
        this.e = i;
        this.f = vwbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 3) {
            textPaint.setColor(cyb.v0(null, cyb.D6, false));
        } else if (i == 2) {
            textPaint.setColor(-1);
        } else if (i == 1) {
            textPaint.setColor(cyb.v0(null, cyb.Sc, false));
        } else {
            textPaint.setColor(cyb.v0(null, cyb.Rc, false));
        }
        vwb vwbVar = this.f;
        if (vwbVar != null) {
            vwbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
