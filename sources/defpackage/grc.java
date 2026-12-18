package defpackage;

import android.text.TextPaint;
public final class grc extends drc {
    public final int e;
    public final a5c f;

    public grc(String str, int i, a5c a5cVar) {
        super(str, (a5c) null);
        this.e = i;
        this.f = a5cVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 3) {
            textPaint.setColor(j6c.v0(null, j6c.D6, false));
        } else if (i == 2) {
            textPaint.setColor(-1);
        } else if (i == 1) {
            textPaint.setColor(j6c.v0(null, j6c.Sc, false));
        } else {
            textPaint.setColor(j6c.v0(null, j6c.Rc, false));
        }
        a5c a5cVar = this.f;
        if (a5cVar != null) {
            a5cVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
