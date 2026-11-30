package defpackage;

import android.text.TextPaint;
public final class bcc extends ecc {
    public static boolean h = true;
    public final int e;
    public final pqb f;

    public bcc(String str, int i, pqb pqbVar) {
        super(str, (pqb) null);
        this.e = i;
        this.f = pqbVar;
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
                    i2 = xrb.Yc;
                } else {
                    i2 = xrb.Wc;
                }
                textPaint.setColor(xrb.w0(null, i2, false));
            } else {
                if (z) {
                    i = xrb.Xc;
                } else {
                    i = xrb.Vc;
                }
                textPaint.setColor(xrb.w0(null, i, false));
            }
        }
        pqb pqbVar = this.f;
        if (pqbVar != null) {
            pqbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
