package defpackage;

import android.text.TextPaint;
public final class jdc extends gdc {
    public final int e;
    public final rrb f;

    public jdc(String str, int i, rrb rrbVar) {
        super(str, (rrb) null);
        this.e = i;
        this.f = rrbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 3) {
            textPaint.setColor(zsb.w0(null, zsb.J6, false));
        } else if (i == 2) {
            textPaint.setColor(-1);
        } else if (i == 1) {
            textPaint.setColor(zsb.w0(null, zsb.Yc, false));
        } else {
            textPaint.setColor(zsb.w0(null, zsb.Xc, false));
        }
        rrb rrbVar = this.f;
        if (rrbVar != null) {
            rrbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
