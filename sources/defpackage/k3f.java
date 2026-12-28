package defpackage;

import android.text.TextPaint;
public final class k3f extends h3f {
    public final int e;
    public final she f;

    public k3f(String str, int i, she sheVar) {
        super(str, (she) null);
        this.e = i;
        this.f = sheVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 3) {
            textPaint.setColor(aje.v0(null, aje.D6, false));
        } else if (i == 2) {
            textPaint.setColor(-1);
        } else if (i == 1) {
            textPaint.setColor(aje.v0(null, aje.Sc, false));
        } else {
            textPaint.setColor(aje.v0(null, aje.Rc, false));
        }
        she sheVar = this.f;
        if (sheVar != null) {
            sheVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
