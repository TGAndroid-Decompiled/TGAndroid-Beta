package defpackage;

import android.text.TextPaint;
public final class ric extends oic {
    public final int e;
    public final zwb f;

    public ric(String str, int i, zwb zwbVar) {
        super(str, (zwb) null);
        this.e = i;
        this.f = zwbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 3) {
            textPaint.setColor(gyb.v0(null, gyb.D6, false));
        } else if (i == 2) {
            textPaint.setColor(-1);
        } else if (i == 1) {
            textPaint.setColor(gyb.v0(null, gyb.Sc, false));
        } else {
            textPaint.setColor(gyb.v0(null, gyb.Rc, false));
        }
        zwb zwbVar = this.f;
        if (zwbVar != null) {
            zwbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
