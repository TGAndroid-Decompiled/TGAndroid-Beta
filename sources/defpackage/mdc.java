package defpackage;

import android.text.TextPaint;
public final class mdc extends jdc {
    public final int e;
    public final urb f;

    public mdc(String str, int i, urb urbVar) {
        super(str, (urb) null);
        this.e = i;
        this.f = urbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 3) {
            textPaint.setColor(ctb.w0(null, ctb.J6, false));
        } else if (i == 2) {
            textPaint.setColor(-1);
        } else if (i == 1) {
            textPaint.setColor(ctb.w0(null, ctb.Yc, false));
        } else {
            textPaint.setColor(ctb.w0(null, ctb.Xc, false));
        }
        urb urbVar = this.f;
        if (urbVar != null) {
            urbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
