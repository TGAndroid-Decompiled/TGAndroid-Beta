package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class tl extends CharacterStyle {
    public final byte a;
    public final Object b;

    public tl(ta9 ta9Var) {
        this.a = (byte) 1;
        this.b = ta9Var;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                textPaint.setTypeface(bm.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(cyb.u0(cyb.h6, (yxb) obj));
                textPaint.setAlpha(alpha);
                return;
            case 1:
                textPaint.setColor(cyb.s(cyb.p1(0.55f, textPaint.getColor()), cyb.p1(0.4f, ((ta9) obj).J)));
                return;
            case 2:
                textPaint.setColor(cyb.s(cyb.p1(0.55f, textPaint.getColor()), cyb.p1(0.4f, cyb.u0(cyb.xi, ((fv9) obj).a))));
                return;
            case 3:
                textPaint.setColor(((mzc) obj).t0);
                return;
            default:
                float[] fArr = ((u1d) obj).b0;
                int i = -9577217;
                if (fArr != null) {
                    i = hp2.f(fArr[8], c3d.p(-9577217, 0, fArr), c3d.p(-9577217, 3, fArr));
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
