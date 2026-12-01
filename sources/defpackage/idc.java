package defpackage;

import android.text.TextPaint;
public final class idc extends ldc {
    public static boolean h = true;
    public final int e;
    public final wrb f;

    public idc(String str, int i, wrb wrbVar) {
        super(str, (wrb) null);
        this.e = i;
        this.f = wrbVar;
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
                    i2 = etb.Yc;
                } else {
                    i2 = etb.Wc;
                }
                textPaint.setColor(etb.w0(null, i2, false));
            } else {
                if (z) {
                    i = etb.Xc;
                } else {
                    i = etb.Vc;
                }
                textPaint.setColor(etb.w0(null, i, false));
            }
        }
        wrb wrbVar = this.f;
        if (wrbVar != null) {
            wrbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
