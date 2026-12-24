package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import org.telegram.tgnet.TLObject;
public final class q2a extends MetricAffectingSpan {
    public final t2a a;
    public final int b;
    public final boolean c;
    public boolean d;
    public int e;

    public q2a(t2a t2aVar, int i, boolean z) {
        this.a = t2aVar;
        this.b = i;
        this.c = z;
    }

    public final void a(TextPaint textPaint) {
        boolean z;
        Typeface typeface;
        int M;
        int i;
        int u0;
        int i2;
        int i3;
        int i4 = this.b;
        int i5 = i4 & 15;
        if (i5 == 8) {
            typeface = Typeface.MONOSPACE;
        } else if (i5 == 11) {
            typeface = cn.o();
        } else if (i5 >= 1 && i5 <= 6) {
            if (TLObject.hasFlag(i4, 32)) {
                typeface = cn.r1("fonts/rmediumitalic.ttf");
            } else {
                typeface = cn.o();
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
                    typeface = cn.r1("fonts/rmediumitalic.ttf");
                } else {
                    typeface = cn.o();
                }
            } else if (z) {
                typeface = cn.r1("fonts/ritalic.ttf");
            } else {
                typeface = null;
            }
        }
        if (typeface != null) {
            textPaint.setTypeface(typeface);
        }
        int i6 = yxa.S0;
        if (i5 == 14 && this.d) {
            M = cn.M(i6);
        } else {
            switch (i5) {
                case 1:
                    M = cn.M(i6 + 4);
                    break;
                case 2:
                    M = cn.M(i6 + 2);
                    break;
                case 3:
                    M = cn.M(i6 + 1);
                    break;
                case 4:
                case 5:
                case 6:
                    M = cn.M(i6);
                    break;
                case 7:
                case 13:
                    M = cn.M(i6 - 2);
                    break;
                case 8:
                    int i7 = i6 - 2;
                    M = cn.M(Math.max(Math.min(10, i7), i7 - this.e));
                    break;
                case 9:
                case 11:
                case 12:
                    M = cn.M(i6 - 2);
                    break;
                case 10:
                    M = cn.M(i6 - 2);
                    break;
                case 14:
                    M = cn.M(Math.max(8, i6 - 2));
                    break;
                case 15:
                    M = cn.M(i6 - 2);
                    break;
                default:
                    M = cn.M(i6);
                    break;
            }
        }
        if (TLObject.hasFlag(i4, 6144)) {
            M -= cn.M(4.0f);
        }
        textPaint.setTextSize(M);
        if (!this.c) {
            textPaint.setFlags(TLObject.setFlag(TLObject.setFlag(textPaint.getFlags(), 8, TLObject.hasFlag(i4, 64)), 16, TLObject.hasFlag(i4, 128)));
            if (i5 != 8) {
                t2a t2aVar = this.a;
                if (i5 == 11) {
                    if (t2aVar.D()) {
                        i3 = l8c.Nb;
                    } else {
                        i3 = l8c.Hd;
                    }
                    u0 = l8c.u0(i3, t2aVar.D);
                } else if (i5 == 10) {
                    if (t2aVar.D()) {
                        i2 = l8c.Qc;
                    } else {
                        i2 = l8c.Pc;
                    }
                    u0 = l8c.q1(0.5f, l8c.u0(i2, t2aVar.D));
                } else {
                    if (t2aVar.D()) {
                        i = l8c.Qc;
                    } else {
                        i = l8c.Pc;
                    }
                    u0 = l8c.u0(i, t2aVar.D);
                }
                textPaint.setColor(u0);
            }
        }
        if (TLObject.hasFlag(i4, 4096)) {
            textPaint.baselineShift -= cn.M(6.0f);
        } else if (TLObject.hasFlag(i4, 2048)) {
            textPaint.baselineShift = cn.M(2.0f) + textPaint.baselineShift;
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
