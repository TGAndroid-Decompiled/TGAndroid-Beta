package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import org.telegram.tgnet.TLObject;
public final class p1a extends MetricAffectingSpan {
    public final s1a a;
    public final int b;
    public final boolean c;
    public boolean d;
    public int e;

    public p1a(s1a s1aVar, int i, boolean z) {
        this.a = s1aVar;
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
        int i6 = xwa.S0;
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
                s1a s1aVar = this.a;
                if (i5 == 11) {
                    if (s1aVar.D()) {
                        i3 = d7c.Nb;
                    } else {
                        i3 = d7c.Hd;
                    }
                    u0 = d7c.u0(i3, s1aVar.D);
                } else if (i5 == 10) {
                    if (s1aVar.D()) {
                        i2 = d7c.Qc;
                    } else {
                        i2 = d7c.Pc;
                    }
                    u0 = d7c.q1(0.5f, d7c.u0(i2, s1aVar.D));
                } else {
                    if (s1aVar.D()) {
                        i = d7c.Qc;
                    } else {
                        i = d7c.Pc;
                    }
                    u0 = d7c.u0(i, s1aVar.D);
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
