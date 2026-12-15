package defpackage;

import android.text.TextPaint;
public final class pic extends mic {
    public final int e;
    public final xwb f;

    public pic(String str, int i, xwb xwbVar) {
        super(str, (xwb) null);
        this.e = i;
        this.f = xwbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 3) {
            textPaint.setColor(eyb.v0(null, eyb.D6, false));
        } else if (i == 2) {
            textPaint.setColor(-1);
        } else if (i == 1) {
            textPaint.setColor(eyb.v0(null, eyb.Sc, false));
        } else {
            textPaint.setColor(eyb.v0(null, eyb.Rc, false));
        }
        xwb xwbVar = this.f;
        if (xwbVar != null) {
            xwbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
