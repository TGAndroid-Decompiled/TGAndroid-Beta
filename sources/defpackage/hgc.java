package defpackage;

import android.text.TextPaint;
public final class hgc extends kgc {
    public static boolean h = true;
    public final int e;
    public final bvb f;

    public hgc(String str, int i, bvb bvbVar) {
        super(str, (bvb) null);
        this.e = i;
        this.f = bvbVar;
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
                    i2 = jwb.Yc;
                } else {
                    i2 = jwb.Wc;
                }
                textPaint.setColor(jwb.x0(null, i2, false));
            } else {
                if (z) {
                    i = jwb.Xc;
                } else {
                    i = jwb.Vc;
                }
                textPaint.setColor(jwb.x0(null, i, false));
            }
        }
        bvb bvbVar = this.f;
        if (bvbVar != null) {
            bvbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
