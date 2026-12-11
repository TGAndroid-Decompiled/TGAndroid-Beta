package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import org.telegram.tgnet.TLObject;
public final class rs9 extends MetricAffectingSpan {
    public final us9 a;
    public final int b;
    public final boolean c;
    public boolean d;
    public int e;

    public rs9(us9 us9Var, int i, boolean z) {
        this.a = us9Var;
        this.b = i;
        this.c = z;
    }

    public final void a(TextPaint textPaint) {
        boolean z;
        Typeface typeface;
        int M;
        int i;
        int w0;
        int i2;
        int i3;
        int i4 = this.b;
        int i5 = i4 & 15;
        if (i5 == 8) {
            typeface = Typeface.MONOSPACE;
        } else if (i5 == 11) {
            typeface = am.o();
        } else if (i5 >= 1 && i5 <= 6) {
            if (TLObject.hasFlag(i4, 32)) {
                typeface = am.q1("fonts/rmediumitalic.ttf");
            } else {
                typeface = am.o();
            }
        } else if (TLObject.hasFlag(i4, 256)) {
            typeface = Typeface.MONOSPACE;
        } else {
            boolean hasFlag = TLObject.hasFlag(i4, 16);
            if (!TLObject.hasFlag(i4, 32) && i5 != 12) {
                z = false;
            } else {
                z = true;
            }
            if (hasFlag) {
                if (z) {
                    typeface = am.q1("fonts/rmediumitalic.ttf");
                } else {
                    typeface = am.o();
                }
            } else if (z) {
                typeface = am.q1("fonts/ritalic.ttf");
            } else {
                typeface = null;
            }
        }
        if (typeface != null) {
            textPaint.setTypeface(typeface);
        }
        int i6 = uma.R0;
        if (i5 == 14 && this.d) {
            M = am.M(i6);
        } else {
            switch (i5) {
                case 1:
                    M = am.M(i6 + 4);
                    break;
                case 2:
                    M = am.M(i6 + 2);
                    break;
                case 3:
                    M = am.M(i6 + 1);
                    break;
                case 4:
                case 5:
                case 6:
                    M = am.M(i6);
                    break;
                case 7:
                case 13:
                    M = am.M(i6 - 2);
                    break;
                case 8:
                    int i7 = i6 - 2;
                    M = am.M(Math.max(Math.min(10, i7), i7 - this.e));
                    break;
                case 9:
                case 11:
                case 12:
                    M = am.M(i6 - 2);
                    break;
                case 10:
                    M = am.M(i6 - 2);
                    break;
                case 14:
                    M = am.M(Math.max(8, i6 - 2));
                    break;
                case 15:
                    M = am.M(i6 - 2);
                    break;
                default:
                    M = am.M(i6);
                    break;
            }
        }
        if (TLObject.hasFlag(i4, 6144)) {
            M -= am.M(4.0f);
        }
        textPaint.setTextSize(M);
        if (!this.c) {
            textPaint.setFlags(TLObject.setFlag(TLObject.setFlag(textPaint.getFlags(), 8, TLObject.hasFlag(i4, 64)), 16, TLObject.hasFlag(i4, 128)));
            if (i5 != 8) {
                us9 us9Var = this.a;
                if (i5 == 11) {
                    if (us9Var.D()) {
                        i3 = jwb.Tb;
                    } else {
                        i3 = jwb.Nd;
                    }
                    w0 = jwb.w0(i3, us9Var.D);
                } else if (i5 == 10) {
                    if (us9Var.D()) {
                        i2 = jwb.Wc;
                    } else {
                        i2 = jwb.Vc;
                    }
                    w0 = jwb.r1(0.5f, jwb.w0(i2, us9Var.D));
                } else {
                    if (us9Var.D()) {
                        i = jwb.Wc;
                    } else {
                        i = jwb.Vc;
                    }
                    w0 = jwb.w0(i, us9Var.D);
                }
                textPaint.setColor(w0);
            }
        }
        if (TLObject.hasFlag(i4, 4096)) {
            textPaint.baselineShift -= am.M(6.0f);
        } else if (TLObject.hasFlag(i4, 2048)) {
            textPaint.baselineShift = am.M(2.0f) + textPaint.baselineShift;
        }
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        a(textPaint);
    }

    @Override
    public final void updateMeasureState(TextPaint textPaint) {
        a(textPaint);
    }
}
