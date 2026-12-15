package defpackage;

import android.text.TextPaint;
public final class jic extends mic {
    public static boolean h = true;
    public final int e;
    public final xwb f;

    public jic(String str, int i, xwb xwbVar) {
        super(str, (xwb) null);
        this.e = i;
        this.f = xwbVar;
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
                    i2 = eyb.Sc;
                } else {
                    i2 = eyb.Qc;
                }
                textPaint.setColor(eyb.v0(null, i2, false));
            } else {
                if (z) {
                    i = eyb.Rc;
                } else {
                    i = eyb.Pc;
                }
                textPaint.setColor(eyb.v0(null, i, false));
            }
        }
        xwb xwbVar = this.f;
        if (xwbVar != null) {
            xwbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
