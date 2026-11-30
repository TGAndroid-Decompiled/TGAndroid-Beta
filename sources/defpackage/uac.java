package defpackage;

import android.text.TextPaint;
public final class uac extends xac {
    public static boolean h = true;
    public final int e;
    public final hpb f;

    public uac(String str, int i, hpb hpbVar) {
        super(str, (hpb) null);
        this.e = i;
        this.f = hpbVar;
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
                    i2 = pqb.Yc;
                } else {
                    i2 = pqb.Wc;
                }
                textPaint.setColor(pqb.w0(null, i2, false));
            } else {
                if (z) {
                    i = pqb.Xc;
                } else {
                    i = pqb.Vc;
                }
                textPaint.setColor(pqb.w0(null, i, false));
            }
        }
        hpb hpbVar = this.f;
        if (hpbVar != null) {
            hpbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
