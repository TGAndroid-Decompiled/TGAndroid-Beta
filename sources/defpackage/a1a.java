package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import org.telegram.tgnet.TLObject;
public final class a1a extends MetricAffectingSpan {
    public final d1a a;
    public final int b;
    public final boolean c;
    public boolean d;
    public int e;

    public a1a(d1a d1aVar, int i, boolean z) {
        this.a = d1aVar;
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
            typeface = cm.o();
        } else if (i5 >= 1 && i5 <= 6) {
            if (TLObject.hasFlag(i4, 32)) {
                typeface = cm.q1("fonts/rmediumitalic.ttf");
            } else {
                typeface = cm.o();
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
                    typeface = cm.q1("fonts/rmediumitalic.ttf");
                } else {
                    typeface = cm.o();
                }
            } else if (z) {
                typeface = cm.q1("fonts/ritalic.ttf");
            } else {
                typeface = null;
            }
        }
        if (typeface != null) {
            textPaint.setTypeface(typeface);
        }
        int i6 = hwa.S0;
        if (i5 == 14 && this.d) {
            M = cm.M(i6);
        } else {
            switch (i5) {
                case 1:
                    M = cm.M(i6 + 4);
                    break;
                case 2:
                    M = cm.M(i6 + 2);
                    break;
                case 3:
                    M = cm.M(i6 + 1);
                    break;
                case 4:
                case 5:
                case 6:
                    M = cm.M(i6);
                    break;
                case 7:
                case 13:
                    M = cm.M(i6 - 2);
                    break;
                case 8:
                    int i7 = i6 - 2;
                    M = cm.M(Math.max(Math.min(10, i7), i7 - this.e));
                    break;
                case 9:
                case 11:
                case 12:
                    M = cm.M(i6 - 2);
                    break;
                case 10:
                    M = cm.M(i6 - 2);
                    break;
                case 14:
                    M = cm.M(Math.max(8, i6 - 2));
                    break;
                case 15:
                    M = cm.M(i6 - 2);
                    break;
                default:
                    M = cm.M(i6);
                    break;
            }
        }
        if (TLObject.hasFlag(i4, 6144)) {
            M -= cm.M(4.0f);
        }
        textPaint.setTextSize(M);
        if (!this.c) {
            textPaint.setFlags(TLObject.setFlag(TLObject.setFlag(textPaint.getFlags(), 8, TLObject.hasFlag(i4, 64)), 16, TLObject.hasFlag(i4, 128)));
            if (i5 != 8) {
                d1a d1aVar = this.a;
                if (i5 == 11) {
                    if (d1aVar.D()) {
                        i3 = j6c.Nb;
                    } else {
                        i3 = j6c.Hd;
                    }
                    u0 = j6c.u0(i3, d1aVar.D);
                } else if (i5 == 10) {
                    if (d1aVar.D()) {
                        i2 = j6c.Qc;
                    } else {
                        i2 = j6c.Pc;
                    }
                    u0 = j6c.p1(0.5f, j6c.u0(i2, d1aVar.D));
                } else {
                    if (d1aVar.D()) {
                        i = j6c.Qc;
                    } else {
                        i = j6c.Pc;
                    }
                    u0 = j6c.u0(i, d1aVar.D);
                }
                textPaint.setColor(u0);
            }
        }
        if (TLObject.hasFlag(i4, 4096)) {
            textPaint.baselineShift -= cm.M(6.0f);
        } else if (TLObject.hasFlag(i4, 2048)) {
            textPaint.baselineShift = cm.M(2.0f) + textPaint.baselineShift;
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
