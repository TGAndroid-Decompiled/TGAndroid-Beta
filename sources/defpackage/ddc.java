package defpackage;

import android.text.TextPaint;
public final class ddc extends gdc {
    public static boolean h = true;
    public final int e;
    public final rrb f;

    public ddc(String str, int i, rrb rrbVar) {
        super(str, (rrb) null);
        this.e = i;
        this.f = rrbVar;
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
                    i2 = zsb.Yc;
                } else {
                    i2 = zsb.Wc;
                }
                textPaint.setColor(zsb.w0(null, i2, false));
            } else {
                if (z) {
                    i = zsb.Xc;
                } else {
                    i = zsb.Vc;
                }
                textPaint.setColor(zsb.w0(null, i, false));
            }
        }
        rrb rrbVar = this.f;
        if (rrbVar != null) {
            rrbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
