package defpackage;

import android.text.TextPaint;
public final class lic extends oic {
    public static boolean h = true;
    public final int e;
    public final zwb f;

    public lic(String str, int i, zwb zwbVar) {
        super(str, (zwb) null);
        this.e = i;
        this.f = zwbVar;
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
                    i2 = gyb.Sc;
                } else {
                    i2 = gyb.Qc;
                }
                textPaint.setColor(gyb.v0(null, i2, false));
            } else {
                if (z) {
                    i = gyb.Rc;
                } else {
                    i = gyb.Pc;
                }
                textPaint.setColor(gyb.v0(null, i, false));
            }
        }
        zwb zwbVar = this.f;
        if (zwbVar != null) {
            zwbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
