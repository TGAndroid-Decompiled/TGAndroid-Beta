package defpackage;

import android.text.TextPaint;
public final class itc extends ltc {
    public static boolean h = true;
    public final int e;
    public final c7c f;

    public itc(String str, int i, c7c c7cVar) {
        super(str, (c7c) null);
        this.e = i;
        this.f = c7cVar;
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
                    i2 = l8c.Sc;
                } else {
                    i2 = l8c.Qc;
                }
                textPaint.setColor(l8c.v0(null, i2, false));
            } else {
                if (z) {
                    i = l8c.Rc;
                } else {
                    i = l8c.Pc;
                }
                textPaint.setColor(l8c.v0(null, i, false));
            }
        }
        c7c c7cVar = this.f;
        if (c7cVar != null) {
            c7cVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
