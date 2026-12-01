package defpackage;

import android.text.TextPaint;
public final class gdc extends jdc {
    public static boolean h = true;
    public final int e;
    public final urb f;

    public gdc(String str, int i, urb urbVar) {
        super(str, (urb) null);
        this.e = i;
        this.f = urbVar;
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
                    i2 = ctb.Yc;
                } else {
                    i2 = ctb.Wc;
                }
                textPaint.setColor(ctb.w0(null, i2, false));
            } else {
                if (z) {
                    i = ctb.Xc;
                } else {
                    i = ctb.Vc;
                }
                textPaint.setColor(ctb.w0(null, i, false));
            }
        }
        urb urbVar = this.f;
        if (urbVar != null) {
            urbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
