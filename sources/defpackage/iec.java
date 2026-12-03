package defpackage;

import android.text.TextPaint;
public final class iec extends fec {
    public final int e;
    public final osb f;

    public iec(String str, int i, osb osbVar) {
        super(str, (osb) null);
        this.e = i;
        this.f = osbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 3) {
            textPaint.setColor(wtb.w0(null, wtb.J6, false));
        } else if (i == 2) {
            textPaint.setColor(-1);
        } else if (i == 1) {
            textPaint.setColor(wtb.w0(null, wtb.Yc, false));
        } else {
            textPaint.setColor(wtb.w0(null, wtb.Xc, false));
        }
        osb osbVar = this.f;
        if (osbVar != null) {
            osbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
