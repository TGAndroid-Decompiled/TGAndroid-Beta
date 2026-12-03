package defpackage;

import android.text.TextPaint;
public final class jec extends gec {
    public final int e;
    public final psb f;

    public jec(String str, int i, psb psbVar) {
        super(str, (psb) null);
        this.e = i;
        this.f = psbVar;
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
        psb psbVar = this.f;
        if (psbVar != null) {
            psbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
