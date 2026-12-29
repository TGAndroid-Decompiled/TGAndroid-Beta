package defpackage;

import android.text.TextPaint;
public final class c7f extends z6f {
    public final int e;
    public final oke f;

    public c7f(String str, int i, oke okeVar) {
        super(str, (oke) null);
        this.e = i;
        this.f = okeVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 3) {
            textPaint.setColor(yle.v0(null, yle.D6, false));
        } else if (i == 2) {
            textPaint.setColor(-1);
        } else if (i == 1) {
            textPaint.setColor(yle.v0(null, yle.Sc, false));
        } else {
            textPaint.setColor(yle.v0(null, yle.Rc, false));
        }
        oke okeVar = this.f;
        if (okeVar != null) {
            okeVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
