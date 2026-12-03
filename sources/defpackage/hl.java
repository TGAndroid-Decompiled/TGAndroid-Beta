package defpackage;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
public final class hl extends CharacterStyle {
    public final byte a;
    public final Object b;

    public hl(b79 b79Var) {
        this.a = (byte) 1;
        this.b = b79Var;
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                textPaint.setTypeface(pl.o());
                int alpha = textPaint.getAlpha();
                textPaint.setColor(wtb.v0(wtb.n6, (stb) obj));
                textPaint.setAlpha(alpha);
                return;
            case 1:
                textPaint.setColor(wtb.v(wtb.p1(0.55f, textPaint.getColor()), wtb.p1(0.4f, ((b79) obj).J)));
                return;
            case 2:
                textPaint.setColor(wtb.v(wtb.p1(0.55f, textPaint.getColor()), wtb.p1(0.4f, wtb.v0(wtb.Fi, ((ur9) obj).a))));
                return;
            case 3:
                textPaint.setColor(((dvc) obj).t0);
                return;
            default:
                float[] fArr = ((lxc) obj).b0;
                int i = -9577217;
                if (fArr != null) {
                    i = mo2.f(fArr[8], tyc.p(-9577217, 0, fArr), tyc.p(-9577217, 3, fArr));
                }
                textPaint.setColor(i);
                return;
        }
    }

    public hl(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
