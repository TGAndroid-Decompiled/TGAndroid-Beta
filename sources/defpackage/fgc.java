package defpackage;

import android.text.TextPaint;
public final class fgc extends cgc {
    public final int e;
    public final jub f;

    public fgc(String str, int i, jub jubVar) {
        super(str, (jub) null);
        this.e = i;
        this.f = jubVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 3) {
            textPaint.setColor(svb.x0(null, svb.J6, false));
        } else if (i == 2) {
            textPaint.setColor(-1);
        } else if (i == 1) {
            textPaint.setColor(svb.x0(null, svb.Yc, false));
        } else {
            textPaint.setColor(svb.x0(null, svb.Xc, false));
        }
        jub jubVar = this.f;
        if (jubVar != null) {
            jubVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
