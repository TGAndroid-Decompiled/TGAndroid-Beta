package defpackage;

import android.text.TextPaint;
public final class e3f extends h3f {
    public static boolean h = true;
    public final int e;
    public final she f;

    public e3f(String str, int i, she sheVar) {
        super(str, (she) null);
        this.e = i;
        this.f = sheVar;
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
                    i2 = aje.Sc;
                } else {
                    i2 = aje.Qc;
                }
                textPaint.setColor(aje.v0(null, i2, false));
            } else {
                if (z) {
                    i = aje.Rc;
                } else {
                    i = aje.Pc;
                }
                textPaint.setColor(aje.v0(null, i, false));
            }
        }
        she sheVar = this.f;
        if (sheVar != null) {
            sheVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
