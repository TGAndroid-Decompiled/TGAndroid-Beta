package defpackage;

import android.text.TextPaint;
public final class tgc extends wgc {
    public static boolean h = true;
    public final int e;
    public final fvb f;

    public tgc(String str, int i, fvb fvbVar) {
        super(str, (fvb) null);
        this.e = i;
        this.f = fvbVar;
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
                    i2 = nwb.Yc;
                } else {
                    i2 = nwb.Wc;
                }
                textPaint.setColor(nwb.x0(null, i2, false));
            } else {
                if (z) {
                    i = nwb.Xc;
                } else {
                    i = nwb.Vc;
                }
                textPaint.setColor(nwb.x0(null, i, false));
            }
        }
        fvb fvbVar = this.f;
        if (fvbVar != null) {
            fvbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
