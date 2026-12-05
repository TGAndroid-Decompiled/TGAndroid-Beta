package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class tq9 extends rq9 {
    public final sq9[] Z;
    public final int a0;
    public int b0;
    public sq9 c0;
    public sq9 d0;
    public final sk2 e0;

    public tq9(vr9 vr9Var, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(vr9Var, rect, i);
        this.b0 = -1;
        this.e0 = new sk2(new ct8(this, (byte) 9));
        this.Z = new sq9[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            sq9[] sq9VarArr = this.Z;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            sq9VarArr[i2] = new sq9(vr9Var, i, vr9Var.l(pageButton.text, vr9.Q(16, 13)), pageButton, pageButton.type, pageButton.style, nob.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new l79(this, (byte) 19));
        }
        if (pageblockbuttonrow.align_left) {
            this.a0 = 1;
        } else if (pageblockbuttonrow.align_center) {
            this.a0 = 3;
        } else if (pageblockbuttonrow.align_right) {
            this.a0 = 2;
        } else {
            this.a0 = 4;
        }
        l0(k0());
    }

    @Override
    public final int J() {
        int c;
        sq9[] sq9VarArr = this.Z;
        if (sq9VarArr.length == 0) {
            c = pl.M(this.a.M + 18);
        } else {
            c = sq9VarArr[0].c();
        }
        Rect rect = this.b;
        return pl.M(4.333f) + rect.top + c + rect.bottom;
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        return k0() + rect.left + rect.right;
    }

    @Override
    public final boolean R() {
        if (this.d0 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void U() {
        sq9[] sq9VarArr;
        for (sq9 sq9Var : this.Z) {
            sq9Var.a.k(this.Y);
        }
    }

    @Override
    public final void W() {
        sq9[] sq9VarArr;
        for (sq9 sq9Var : this.Z) {
            sq9Var.a.h(this.Y);
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        View view = this.Y;
        if (view == null) {
            return false;
        }
        return this.e0.a(view, motionEvent);
    }

    public final sq9 j0(float f, float f2) {
        int c;
        int i;
        n0();
        sq9[] sq9VarArr = this.Z;
        if (sq9VarArr.length == 0) {
            c = pl.M(this.a.M + 18);
        } else {
            c = sq9VarArr[0].c();
        }
        float J = (J() - c) / 2.0f;
        if (f2 >= J && f2 <= J + c) {
            for (sq9 sq9Var : sq9VarArr) {
                if (f >= sq9Var.d && f <= i + sq9Var.e) {
                    return sq9Var;
                }
            }
            return null;
        }
        return null;
    }

    public final int k0() {
        sq9[] sq9VarArr = this.Z;
        int length = sq9VarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * pl.M(7.0f);
        for (sq9 sq9Var : sq9VarArr) {
            M += sq9Var.h();
        }
        return Math.min(this.c, M);
    }

    public final void l0(int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        int i5;
        int i6;
        this.b0 = i;
        sq9[] sq9VarArr = this.Z;
        int length = sq9VarArr.length;
        if (length != 0) {
            int M = pl.M(7.0f);
            int i7 = (length - 1) * M;
            int max = Math.max(0, i - i7);
            int i8 = 0;
            for (sq9 sq9Var : sq9VarArr) {
                int h = sq9Var.h();
                sq9Var.e = h;
                i8 += h;
            }
            int i9 = this.a0;
            if (i8 > max) {
                int i10 = 0;
                for (sq9 sq9Var2 : sq9VarArr) {
                    i10 += sq9Var2.e - sq9Var2.e();
                }
                if (i10 <= 0) {
                    for (sq9 sq9Var3 : sq9VarArr) {
                        sq9Var3.e = sq9Var3.e();
                    }
                } else {
                    int min = Math.min(i8 - max, i10);
                    int i11 = 0;
                    int i12 = 0;
                    while (i11 < sq9VarArr.length) {
                        sq9 sq9Var4 = sq9VarArr[i11];
                        int e = sq9Var4.e - sq9Var4.e();
                        if (i11 == sq9VarArr.length - 1) {
                            i6 = min - i12;
                            i5 = i11;
                        } else {
                            i5 = i11;
                            i6 = (int) ((min * e) / i10);
                        }
                        int min2 = Math.min(i6, e);
                        sq9Var4.e -= min2;
                        i12 += min2;
                        i11 = i5 + 1;
                    }
                }
            } else if (i9 == 4) {
                boolean[] zArr = new boolean[sq9VarArr.length];
                int length2 = sq9VarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i13 = max / length2;
                    z = false;
                    for (int i14 = 0; i14 < sq9VarArr.length; i14++) {
                        if (!zArr[i14] && (i3 = sq9VarArr[i14].e) > i13) {
                            zArr[i14] = true;
                            max -= i3;
                            length2--;
                            z = true;
                        }
                    }
                }
                if (length2 > 0) {
                    int i15 = max / length2;
                    int i16 = max - (length2 * i15);
                    for (int i17 = 0; i17 < sq9VarArr.length; i17++) {
                        if (!zArr[i17]) {
                            sq9 sq9Var5 = sq9VarArr[i17];
                            int i18 = i16 - 1;
                            if (i16 > 0) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            sq9Var5.e = i2 + i15;
                            i16 = i18;
                        }
                    }
                }
            }
            for (sq9 sq9Var6 : sq9VarArr) {
                i7 += sq9Var6.e;
            }
            int F = xq8.F(i9);
            if (F != 1) {
                if (F != 2) {
                    i4 = 0;
                } else {
                    i4 = (i - i7) / 2;
                }
            } else {
                i4 = i - i7;
            }
            for (sq9 sq9Var7 : sq9VarArr) {
                sq9Var7.d = i4;
                i4 += sq9Var7.e + M;
            }
        }
    }

    public final void m0(sq9 sq9Var) {
        sq9 sq9Var2 = this.c0;
        if (sq9Var2 != sq9Var) {
            if (sq9Var2 != null) {
                sq9Var2.m(false);
            }
            this.c0 = sq9Var;
            if (sq9Var != null) {
                sq9Var.m(true);
            }
        }
    }

    public final void n0() {
        vr9 vr9Var = this.a;
        int i = vr9Var.C;
        int i2 = vr9Var.S;
        Rect rect = this.b;
        int max = Math.max(0, ((((i + i2) + vr9Var.T) - (i2 << 1)) - rect.left) - rect.right);
        if (this.b0 != max) {
            l0(max);
        }
    }

    @Override
    public final void r(Canvas canvas) {
        sq9[] sq9VarArr;
        n0();
        for (sq9 sq9Var : this.Z) {
            canvas.save();
            canvas.translate(sq9Var.d, Math.round((J() - sq9Var.c()) / 2.0f));
            sq9Var.a(canvas);
            canvas.restore();
        }
    }
}
