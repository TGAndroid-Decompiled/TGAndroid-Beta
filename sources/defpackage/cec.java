package defpackage;

import android.text.TextPaint;
public final class cec extends fec {
    public static boolean h = true;
    public final int e;
    public final osb f;

    public cec(String str, int i, osb osbVar) {
        super(str, (osb) null);
        this.e = i;
        this.f = osbVar;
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
                    i2 = wtb.Yc;
                } else {
                    i2 = wtb.Wc;
                }
                textPaint.setColor(wtb.w0(null, i2, false));
            } else {
                if (z) {
                    i = wtb.Xc;
                } else {
                    i = wtb.Vc;
                }
                textPaint.setColor(wtb.w0(null, i, false));
            }
        }
        osb osbVar = this.f;
        if (osbVar != null) {
            osbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
