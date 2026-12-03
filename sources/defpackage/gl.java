package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class gl extends CharacterStyle {
    public final byte a;
    public final Object b;

    public gl(a79 a79Var) {
        this.a = (byte) 1;
        this.b = a79Var;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                textPaint.setTypeface(ol.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(wtb.v0(wtb.n6, (rtb) obj));
                textPaint.setAlpha(alpha);
                return;
            case 1:
                textPaint.setColor(wtb.v(wtb.p1(0.55f, textPaint.getColor()), wtb.p1(0.4f, ((a79) obj).J)));
                return;
            case 2:
                textPaint.setColor(wtb.v(wtb.p1(0.55f, textPaint.getColor()), wtb.p1(0.4f, wtb.v0(wtb.Fi, ((tr9) obj).a))));
                return;
            case 3:
                textPaint.setColor(((cvc) obj).t0);
                return;
            default:
                float[] fArr = ((kxc) obj).b0;
                int i = -9577217;
                if (fArr != null) {
                    i = lo2.f(fArr[8], syc.p(-9577217, 0, fArr), syc.p(-9577217, 3, fArr));
                }
                textPaint.setColor(i);
                return;
        }
    }

    public gl(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
