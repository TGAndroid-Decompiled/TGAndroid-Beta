package defpackage;

import android.text.TextPaint;
public final class arc extends drc {
    public static boolean h = true;
    public final int e;
    public final a5c f;

    public arc(String str, int i, a5c a5cVar) {
        super(str, (a5c) null);
        this.e = i;
        this.f = a5cVar;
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
                    i2 = j6c.Sc;
                } else {
                    i2 = j6c.Qc;
                }
                textPaint.setColor(j6c.v0(null, i2, false));
            } else {
                if (z) {
                    i = j6c.Rc;
                } else {
                    i = j6c.Pc;
                }
                textPaint.setColor(j6c.v0(null, i, false));
            }
        }
        a5c a5cVar = this.f;
        if (a5cVar != null) {
            a5cVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
