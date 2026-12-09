package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class tl extends CharacterStyle {
    public final byte a;
    public final Object b;

    public tl(y99 y99Var) {
        this.a = (byte) 1;
        this.b = y99Var;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                textPaint.setTypeface(bm.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(nwb.w0(nwb.n6, (iwb) obj));
                textPaint.setAlpha(alpha);
                return;
            case 1:
                textPaint.setColor(nwb.v(nwb.r1(0.55f, textPaint.getColor()), nwb.r1(0.4f, ((y99) obj).J)));
                return;
            case 2:
                textPaint.setColor(nwb.v(nwb.r1(0.55f, textPaint.getColor()), nwb.r1(0.4f, nwb.w0(nwb.Di, ((fu9) obj).a))));
                return;
            case 3:
                textPaint.setColor(((txc) obj).t0);
                return;
            default:
                float[] fArr = ((b0d) obj).b0;
                int i = -9577217;
                if (fArr != null) {
                    i = vo2.f(fArr[8], i1d.p(-9577217, 0, fArr), i1d.p(-9577217, 3, fArr));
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
