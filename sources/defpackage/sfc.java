package defpackage;

import android.text.TextPaint;
public final class sfc extends vfc {
    public static boolean h = true;
    public final int e;
    public final cub f;

    public sfc(String str, int i, cub cubVar) {
        super(str, (cub) null);
        this.e = i;
        this.f = cubVar;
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
                    i2 = lvb.Yc;
                } else {
                    i2 = lvb.Wc;
                }
                textPaint.setColor(lvb.w0(null, i2, false));
            } else {
                if (z) {
                    i = lvb.Xc;
                } else {
                    i = lvb.Vc;
                }
                textPaint.setColor(lvb.w0(null, i, false));
            }
        }
        cub cubVar = this.f;
        if (cubVar != null) {
            cubVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
