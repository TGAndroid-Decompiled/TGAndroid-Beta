package defpackage;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import org.telegram.tgnet.TLObject;
public final class oq9 extends MetricAffectingSpan {
    public final rq9 a;
    public final int b;
    public final boolean c;
    public boolean d;
    public int e;

    public oq9(rq9 rq9Var, int i, boolean z) {
        this.a = rq9Var;
        this.b = i;
        this.c = z;
    }

    public final void a(TextPaint textPaint) {
        boolean z;
        Typeface typeface;
        int M;
        int i;
        int v0;
        int i2;
        int i3;
        int i4 = this.b;
        int i5 = i4 & 15;
        if (i5 == 8) {
            typeface = Typeface.MONOSPACE;
        } else if (i5 == 11) {
            typeface = pl.o();
        } else if (i5 >= 1 && i5 <= 6) {
            if (TLObject.hasFlag(i4, 32)) {
                typeface = pl.p1("fonts/rmediumitalic.ttf");
            } else {
                typeface = pl.o();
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
                    typeface = pl.p1("fonts/rmediumitalic.ttf");
                } else {
                    typeface = pl.o();
                }
            } else if (z) {
                typeface = pl.p1("fonts/ritalic.ttf");
            } else {
                typeface = null;
            }
        }
        if (typeface != null) {
            textPaint.setTypeface(typeface);
        }
        int i6 = mka.R0;
        if (i5 == 14 && this.d) {
            M = pl.M(i6);
        } else {
            switch (i5) {
                case 1:
                    M = pl.M(i6 + 4);
                    break;
                case 2:
                    M = pl.M(i6 + 2);
                    break;
                case 3:
                    M = pl.M(i6 + 1);
                    break;
                case 4:
                case 5:
                case 6:
                    M = pl.M(i6);
                    break;
                case 7:
                case 13:
                    M = pl.M(i6 - 2);
                    break;
                case 8:
                    int i7 = i6 - 2;
                    M = pl.M(Math.max(Math.min(10, i7), i7 - this.e));
                    break;
                case 9:
                case 11:
                case 12:
                    M = pl.M(i6 - 2);
                    break;
                case 10:
                    M = pl.M(i6 - 2);
                    break;
                case 14:
                    M = pl.M(Math.max(8, i6 - 2));
                    break;
                case 15:
                    M = pl.M(i6 - 2);
                    break;
                default:
                    M = pl.M(i6);
                    break;
            }
        }
        if (TLObject.hasFlag(i4, 6144)) {
            M -= pl.M(4.0f);
        }
        textPaint.setTextSize(M);
        if (!this.c) {
            textPaint.setFlags(TLObject.setFlag(TLObject.setFlag(textPaint.getFlags(), 8, TLObject.hasFlag(i4, 64)), 16, TLObject.hasFlag(i4, 128)));
            if (i5 != 8) {
                rq9 rq9Var = this.a;
                if (i5 == 11) {
                    if (rq9Var.D()) {
                        i3 = wtb.Tb;
                    } else {
                        i3 = wtb.Nd;
                    }
                    v0 = wtb.v0(i3, rq9Var.D);
                } else if (i5 == 10) {
                    if (rq9Var.D()) {
                        i2 = wtb.Wc;
                    } else {
                        i2 = wtb.Vc;
                    }
                    v0 = wtb.p1(0.5f, wtb.v0(i2, rq9Var.D));
                } else {
                    if (rq9Var.D()) {
                        i = wtb.Wc;
                    } else {
                        i = wtb.Vc;
                    }
                    v0 = wtb.v0(i, rq9Var.D);
                }
                textPaint.setColor(v0);
            }
        }
        if (TLObject.hasFlag(i4, 4096)) {
            textPaint.baselineShift -= pl.M(6.0f);
        } else if (TLObject.hasFlag(i4, 2048)) {
            textPaint.baselineShift = pl.M(2.0f) + textPaint.baselineShift;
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
