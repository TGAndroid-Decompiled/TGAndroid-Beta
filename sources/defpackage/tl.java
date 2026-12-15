package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class tl extends CharacterStyle {
    public final byte a;
    public final Object b;

    public tl(qa9 qa9Var) {
        this.a = (byte) 1;
        this.b = qa9Var;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                textPaint.setTypeface(bm.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(vxb.u0(vxb.h6, (rxb) obj));
                textPaint.setAlpha(alpha);
                return;
            case 1:
                textPaint.setColor(vxb.s(vxb.p1(0.55f, textPaint.getColor()), vxb.p1(0.4f, ((qa9) obj).J)));
                return;
            case 2:
                textPaint.setColor(vxb.s(vxb.p1(0.55f, textPaint.getColor()), vxb.p1(0.4f, vxb.u0(vxb.xi, ((cv9) obj).a))));
                return;
            case 3:
                textPaint.setColor(((dzc) obj).t0);
                return;
            default:
                float[] fArr = ((l1d) obj).b0;
                int i = -9577217;
                if (fArr != null) {
                    i = hp2.f(fArr[8], t2d.p(-9577217, 0, fArr), t2d.p(-9577217, 3, fArr));
                }
                textPaint.setColor(i);
                return;
        }
    }

    public tl(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
