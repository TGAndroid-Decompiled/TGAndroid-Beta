package defpackage;

import android.text.TextPaint;
public final class abc extends xac {
    public final int e;
    public final hpb f;

    public abc(String str, int i, hpb hpbVar) {
        super(str, (hpb) null);
        this.e = i;
        this.f = hpbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 3) {
            textPaint.setColor(pqb.w0(null, pqb.J6, false));
        } else if (i == 2) {
            textPaint.setColor(-1);
        } else if (i == 1) {
            textPaint.setColor(pqb.w0(null, pqb.Yc, false));
        } else {
            textPaint.setColor(pqb.w0(null, pqb.Xc, false));
        }
        hpb hpbVar = this.f;
        if (hpbVar != null) {
            hpbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
