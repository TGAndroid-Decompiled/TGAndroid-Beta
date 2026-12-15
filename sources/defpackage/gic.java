package defpackage;

import android.text.TextPaint;
public final class gic extends dic {
    public final int e;
    public final owb f;

    public gic(String str, int i, owb owbVar) {
        super(str, (owb) null);
        this.e = i;
        this.f = owbVar;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        int i = this.e;
        if (i == 3) {
            textPaint.setColor(vxb.v0(null, vxb.D6, false));
        } else if (i == 2) {
            textPaint.setColor(-1);
        } else if (i == 1) {
            textPaint.setColor(vxb.v0(null, vxb.Sc, false));
        } else {
            textPaint.setColor(vxb.v0(null, vxb.Rc, false));
        }
        owb owbVar = this.f;
        if (owbVar != null) {
            owbVar.a(textPaint);
        } else {
            textPaint.setUnderlineText(false);
        }
    }
}
