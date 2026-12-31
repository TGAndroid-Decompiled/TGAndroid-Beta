package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_keyboard;
public final class do9 extends bo9 {
    public final co9[] c0;
    public final int d0;
    public int e0;
    public co9 f0;
    public co9 g0;
    public final kj2 h0;

    public do9(fp9 fp9Var, Rect rect, int i, hkc hkcVar) {
        super(fp9Var, rect, i);
        this.e0 = -1;
        this.h0 = new kj2(new fx6(this, (byte) 22));
        this.c0 = new co9[hkcVar.buttons.size()];
        int size = hkcVar.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            co9[] co9VarArr = this.c0;
            TL_keyboard.PageButton pageButton = hkcVar.buttons.get(i2);
            co9VarArr[i2] = new co9(fp9Var, i, fp9Var.l(pageButton.text, fp9.Q(16, 13)), pageButton, pageButton.type, pageButton.style, jvd.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new jj9(this, (byte) 5));
        }
        if (hkcVar.align_left) {
            this.d0 = 1;
        } else if (hkcVar.align_center) {
            this.d0 = 3;
        } else if (hkcVar.align_right) {
            this.d0 = 2;
        } else {
            this.d0 = 4;
        }
        l0(k0());
    }

    @Override
    public final int J() {
        int c;
        co9[] co9VarArr = this.c0;
        if (co9VarArr.length == 0) {
            c = pm.M(this.a.M + 18);
        } else {
            c = co9VarArr[0].c();
        }
        Rect rect = this.b;
        return pm.M(4.333f) + rect.top + c + rect.bottom;
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        return k0() + rect.left + rect.right;
    }

    @Override
    public final boolean Q() {
        if (this.g0 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void U() {
        co9[] co9VarArr;
        for (co9 co9Var : this.c0) {
            co9Var.a.k(this.b0);
        }
    }

    @Override
    public final void W() {
        co9[] co9VarArr;
        for (co9 co9Var : this.c0) {
            co9Var.a.h(this.b0);
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        View view = this.b0;
        if (view == null) {
            return false;
        }
        return this.h0.a(view, motionEvent);
    }

    public final co9 j0(float f, float f2) {
        int c;
        int i;
        n0();
        co9[] co9VarArr = this.c0;
        if (co9VarArr.length == 0) {
            c = pm.M(this.a.M + 18);
        } else {
            c = co9VarArr[0].c();
        }
        float J = (J() - c) / 2.0f;
        if (f2 >= J && f2 <= J + c) {
            for (co9 co9Var : co9VarArr) {
                if (f >= co9Var.d && f <= i + co9Var.e) {
                    return co9Var;
                }
            }
            return null;
        }
        return null;
    }

    public final int k0() {
        co9[] co9VarArr = this.c0;
        int length = co9VarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * pm.M(7.0f);
        for (co9 co9Var : co9VarArr) {
            M += co9Var.h();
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
        this.e0 = i;
        co9[] co9VarArr = this.c0;
        int length = co9VarArr.length;
        if (length != 0) {
            int M = pm.M(7.0f);
            int i7 = (length - 1) * M;
            int max = Math.max(0, i - i7);
            int i8 = 0;
            for (co9 co9Var : co9VarArr) {
                int h = co9Var.h();
                co9Var.e = h;
                i8 += h;
            }
            int i9 = this.d0;
            if (i8 > max) {
                int i10 = 0;
                for (co9 co9Var2 : co9VarArr) {
                    i10 += co9Var2.e - co9Var2.e();
                }
                if (i10 <= 0) {
                    for (co9 co9Var3 : co9VarArr) {
                        co9Var3.e = co9Var3.e();
                    }
                } else {
                    int min = Math.min(i8 - max, i10);
                    int i11 = 0;
                    int i12 = 0;
                    while (i11 < co9VarArr.length) {
                        co9 co9Var4 = co9VarArr[i11];
                        int e = co9Var4.e - co9Var4.e();
                        if (i11 == co9VarArr.length - 1) {
                            i6 = min - i12;
                            i5 = i11;
                        } else {
                            i5 = i11;
                            i6 = (int) ((min * e) / i10);
                        }
                        int min2 = Math.min(i6, e);
                        co9Var4.e -= min2;
                        i12 += min2;
                        i11 = i5 + 1;
                    }
                }
            } else if (i9 == 4) {
                boolean[] zArr = new boolean[co9VarArr.length];
                int length2 = co9VarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i13 = max / length2;
                    z = false;
                    for (int i14 = 0; i14 < co9VarArr.length; i14++) {
                        if (!zArr[i14] && (i3 = co9VarArr[i14].e) > i13) {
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
                    for (int i17 = 0; i17 < co9VarArr.length; i17++) {
                        if (!zArr[i17]) {
                            co9 co9Var5 = co9VarArr[i17];
                            int i18 = i16 - 1;
                            if (i16 > 0) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            co9Var5.e = i2 + i15;
                            i16 = i18;
                        }
                    }
                }
            }
            for (co9 co9Var6 : co9VarArr) {
                i7 += co9Var6.e;
            }
            int F = qp8.F(i9);
            if (F != 1) {
                if (F != 2) {
                    i4 = 0;
                } else {
                    i4 = (i - i7) / 2;
                }
            } else {
                i4 = i - i7;
            }
            for (co9 co9Var7 : co9VarArr) {
                co9Var7.d = i4;
                i4 += co9Var7.e + M;
            }
        }
    }

    public final void m0(co9 co9Var) {
        co9 co9Var2 = this.f0;
        if (co9Var2 != co9Var) {
            if (co9Var2 != null) {
                co9Var2.m(false);
            }
            this.f0 = co9Var;
            if (co9Var != null) {
                co9Var.m(true);
            }
        }
    }

    public final void n0() {
        fp9 fp9Var = this.a;
        int i = fp9Var.C;
        int i2 = fp9Var.S;
        Rect rect = this.b;
        int max = Math.max(0, ((((i + i2) + fp9Var.T) - (i2 << 1)) - rect.left) - rect.right);
        if (this.e0 != max) {
            l0(max);
        }
    }

    @Override
    public final void r(Canvas canvas) {
        co9[] co9VarArr;
        n0();
        for (co9 co9Var : this.c0) {
            canvas.save();
            canvas.translate(co9Var.d, Math.round((J() - co9Var.c()) / 2.0f));
            co9Var.a(canvas);
            canvas.restore();
        }
    }
}
