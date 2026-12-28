package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class fm extends CharacterStyle {
    public final byte a;
    public final Object b;

    public fm(fa9 fa9Var) {
        this.a = (byte) 1;
        this.b = fa9Var;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                textPaint.setTypeface(nm.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(aje.u0(aje.h6, (wie) obj));
                textPaint.setAlpha(alpha);
                return;
            case 1:
                textPaint.setColor(aje.s(aje.q1(0.55f, textPaint.getColor()), aje.q1(0.4f, ((fa9) obj).M)));
                return;
            case 2:
                textPaint.setColor(aje.s(aje.q1(0.55f, textPaint.getColor()), aje.q1(0.4f, aje.u0(aje.xi, ((hu9) obj).a))));
                return;
            case 3:
                textPaint.setColor(((gmf) obj).t0);
                return;
            default:
                float[] fArr = ((oof) obj).f0;
                int i = -9577217;
                if (fArr != null) {
                    i = ro2.f(fArr[8], vpf.q(-9577217, 0, fArr), vpf.q(-9577217, 3, fArr));
                }
                textPaint.setColor(i);
                return;
        }
    }

    public fm(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
