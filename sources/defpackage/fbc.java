package defpackage;

import android.text.TextPaint;
public final class fbc extends ibc {
    public static boolean h = true;
    public final int e;
    public final spb f;

    public fbc(String str, int i, spb spbVar) {
        super(str, (spb) null);
        this.e = i;
        this.f = spbVar;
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
                    i2 = brb.Yc;
                } else {
                    i2 = brb.Wc;
                }
                textPaint.setColor(brb.w0(null, i2, false));
            } else {
                if (z) {
                    i = brb.Xc;
                } else {
                    i = brb.Vc;
                }
                textPaint.setColor(brb.w0(null, i, false));
            }
        }
        spb spbVar = this.f;
        if (spbVar != null) {
            spbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
