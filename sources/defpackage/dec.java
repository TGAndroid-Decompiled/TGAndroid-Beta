package defpackage;

import android.text.TextPaint;
public final class dec extends gec {
    public static boolean h = true;
    public final int e;
    public final psb f;

    public dec(String str, int i, psb psbVar) {
        super(str, (psb) null);
        this.e = i;
        this.f = psbVar;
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
        psb psbVar = this.f;
        if (psbVar != null) {
            psbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
