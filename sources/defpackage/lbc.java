package defpackage;

import android.text.TextPaint;
public final class lbc extends ibc {
    public final int e;
    public final spb f;

    public lbc(String str, int i, spb spbVar) {
        super(str, (spb) null);
        this.e = i;
        this.f = spbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 3) {
            textPaint.setColor(brb.w0(null, brb.J6, false));
        } else if (i == 2) {
            textPaint.setColor(-1);
        } else if (i == 1) {
            textPaint.setColor(brb.w0(null, brb.Yc, false));
        } else {
            textPaint.setColor(brb.w0(null, brb.Xc, false));
        }
        spb spbVar = this.f;
        if (spbVar != null) {
            spbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
