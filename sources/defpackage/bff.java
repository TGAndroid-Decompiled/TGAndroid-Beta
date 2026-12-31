package defpackage;

import android.text.TextPaint;
public final class bff extends eff {
    public static boolean h = true;
    public final int e;
    public final qte f;

    public bff(String str, int i, qte qteVar) {
        super(str, (qte) null);
        this.e = i;
        this.f = qteVar;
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
                    i2 = ave.Sc;
                } else {
                    i2 = ave.Qc;
                }
                textPaint.setColor(ave.v0(null, i2, false));
            } else {
                if (z) {
                    i = ave.Rc;
                } else {
                    i = ave.Pc;
                }
                textPaint.setColor(ave.v0(null, i, false));
            }
        }
        qte qteVar = this.f;
        if (qteVar != null) {
            qteVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
