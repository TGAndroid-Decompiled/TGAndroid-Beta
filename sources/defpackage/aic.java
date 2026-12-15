package defpackage;

import android.text.TextPaint;
public final class aic extends dic {
    public static boolean h = true;
    public final int e;
    public final owb f;

    public aic(String str, int i, owb owbVar) {
        super(str, (owb) null);
        this.e = i;
        this.f = owbVar;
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
                    i2 = vxb.Sc;
                } else {
                    i2 = vxb.Qc;
                }
                textPaint.setColor(vxb.v0(null, i2, false));
            } else {
                if (z) {
                    i = vxb.Rc;
                } else {
                    i = vxb.Pc;
                }
                textPaint.setColor(vxb.v0(null, i, false));
            }
        }
        owb owbVar = this.f;
        if (owbVar != null) {
            owbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
