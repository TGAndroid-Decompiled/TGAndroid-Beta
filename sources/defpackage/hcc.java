package defpackage;

import android.text.TextPaint;
public final class hcc extends ecc {
    public final int e;
    public final pqb f;

    public hcc(String str, int i, pqb pqbVar) {
        super(str, (pqb) null);
        this.e = i;
        this.f = pqbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 3) {
            textPaint.setColor(xrb.w0(null, xrb.J6, false));
        } else if (i == 2) {
            textPaint.setColor(-1);
        } else if (i == 1) {
            textPaint.setColor(xrb.w0(null, xrb.Yc, false));
        } else {
            textPaint.setColor(xrb.w0(null, xrb.Xc, false));
        }
        pqb pqbVar = this.f;
        if (pqbVar != null) {
            pqbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
