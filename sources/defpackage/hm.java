package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class hm extends CharacterStyle {
    public final byte a;
    public final Object b;

    public hm(q69 q69Var) {
        this.a = (byte) 1;
        this.b = q69Var;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                textPaint.setTypeface(pm.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(ave.u0(ave.h6, (wue) obj));
                textPaint.setAlpha(alpha);
                return;
            case 1:
                textPaint.setColor(ave.s(ave.q1(0.55f, textPaint.getColor()), ave.q1(0.4f, ((q69) obj).M)));
                return;
            case 2:
                textPaint.setColor(ave.s(ave.q1(0.55f, textPaint.getColor()), ave.q1(0.4f, ave.u0(ave.xi, ((cq9) obj).a))));
                return;
            case 3:
                textPaint.setColor(((dyf) obj).t0);
                return;
            default:
                float[] fArr = ((i0g) obj).f0;
                int i = -9577217;
                if (fArr != null) {
                    i = en2.f(fArr[8], p1g.q(-9577217, 0, fArr), p1g.q(-9577217, 3, fArr));
                }
                textPaint.setColor(i);
                return;
        }
    }

    public hm(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
