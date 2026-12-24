package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class um extends CharacterStyle {
    public final byte a;
    public final Object b;

    public um(lj9 lj9Var) {
        this.a = (byte) 1;
        this.b = lj9Var;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                textPaint.setTypeface(cn.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(l8c.u0(l8c.h6, (h8c) obj));
                textPaint.setAlpha(alpha);
                return;
            case 1:
                textPaint.setColor(l8c.s(l8c.q1(0.55f, textPaint.getColor()), l8c.q1(0.4f, ((lj9) obj).M)));
                return;
            case 2:
                textPaint.setColor(l8c.s(l8c.q1(0.55f, textPaint.getColor()), l8c.q1(0.4f, l8c.u0(l8c.xi, ((w3a) obj).a))));
                return;
            case 3:
                textPaint.setColor(((mcd) obj).t0);
                return;
            default:
                float[] fArr = ((ved) obj).f0;
                int i = -9577217;
                if (fArr != null) {
                    i = or2.f(fArr[8], bgd.q(-9577217, 0, fArr), bgd.q(-9577217, 3, fArr));
                }
                textPaint.setColor(i);
                return;
        }
    }

    public um(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
