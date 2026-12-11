package defpackage;

import android.text.TextPaint;
public final class ngc extends kgc {
    public final int e;
    public final bvb f;

    public ngc(String str, int i, bvb bvbVar) {
        super(str, (bvb) null);
        this.e = i;
        this.f = bvbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 3) {
            textPaint.setColor(jwb.x0(null, jwb.J6, false));
        } else if (i == 2) {
            textPaint.setColor(-1);
        } else if (i == 1) {
            textPaint.setColor(jwb.x0(null, jwb.Yc, false));
        } else {
            textPaint.setColor(jwb.x0(null, jwb.Xc, false));
        }
        bvb bvbVar = this.f;
        if (bvbVar != null) {
            bvbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
