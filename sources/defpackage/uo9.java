package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class uo9 extends so9 {
    public final to9[] Z;
    public final int a0;
    public int b0;
    public to9 c0;
    public to9 d0;
    public final fk2 e0;

    public uo9(wp9 wp9Var, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(wp9Var, rect, i);
        this.b0 = -1;
        this.e0 = new fk2(new nu8(this, (byte) 8));
        this.Z = new to9[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            to9[] to9VarArr = this.Z;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            to9VarArr[i2] = new to9(wp9Var, i, wp9Var.l(pageButton.text, wp9.Q(16, 13)), pageButton, pageButton.type, pageButton.style, dmb.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new r89(this, (byte) 15));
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
        int d;
        to9[] to9VarArr = this.Z;
        if (to9VarArr.length == 0) {
            d = gl.M(this.a.M + 18);
        } else {
            d = to9VarArr[0].d();
        }
        Rect rect = this.b;
        return gl.M(4.333f) + rect.top + d + rect.bottom;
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
        for (to9 to9Var : this.Z) {
            to9Var.a(this.Y);
        }
    }

    @Override
    public final void W() {
        to9[] to9VarArr;
        for (to9 to9Var : this.Z) {
            to9Var.a.h(this.Y);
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

    public final to9 j0(float f, float f2) {
        int d;
        int i;
        n0();
        to9[] to9VarArr = this.Z;
        if (to9VarArr.length == 0) {
            d = gl.M(this.a.M + 18);
        } else {
            d = to9VarArr[0].d();
        }
        float J = (J() - d) / 2.0f;
        if (f2 >= J && f2 <= J + d) {
            for (to9 to9Var : to9VarArr) {
                if (f >= to9Var.d && f <= i + to9Var.e) {
                    return to9Var;
                }
            }
            return null;
        }
        return null;
    }

    public final int k0() {
        to9[] to9VarArr = this.Z;
        int length = to9VarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * gl.M(7.0f);
        for (to9 to9Var : to9VarArr) {
            M += to9Var.i();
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
        to9[] to9VarArr = this.Z;
        int length = to9VarArr.length;
        if (length != 0) {
            int M = gl.M(7.0f);
            int i7 = (length - 1) * M;
            int max = Math.max(0, i - i7);
            int i8 = 0;
            for (to9 to9Var : to9VarArr) {
                int i9 = to9Var.i();
                to9Var.e = i9;
                i8 += i9;
            }
            int i10 = this.a0;
            if (i8 > max) {
                int i11 = 0;
                for (to9 to9Var2 : to9VarArr) {
                    i11 += to9Var2.e - to9Var2.f();
                }
                if (i11 <= 0) {
                    for (to9 to9Var3 : to9VarArr) {
                        to9Var3.e = to9Var3.f();
                    }
                } else {
                    int min = Math.min(i8 - max, i11);
                    int i12 = 0;
                    int i13 = 0;
                    while (i12 < to9VarArr.length) {
                        to9 to9Var4 = to9VarArr[i12];
                        int f = to9Var4.e - to9Var4.f();
                        if (i12 == to9VarArr.length - 1) {
                            i6 = min - i13;
                            i5 = i12;
                        } else {
                            i5 = i12;
                            i6 = (int) ((min * f) / i11);
                        }
                        int min2 = Math.min(i6, f);
                        to9Var4.e -= min2;
                        i13 += min2;
                        i12 = i5 + 1;
                    }
                }
            } else if (i10 == 4) {
                boolean[] zArr = new boolean[to9VarArr.length];
                int length2 = to9VarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i14 = max / length2;
                    z = false;
                    for (int i15 = 0; i15 < to9VarArr.length; i15++) {
                        if (!zArr[i15] && (i3 = to9VarArr[i15].e) > i14) {
                            zArr[i15] = true;
                            max -= i3;
                            length2--;
                            z = true;
                        }
                    }
                }
                if (length2 > 0) {
                    int i16 = max / length2;
                    int i17 = max - (length2 * i16);
                    for (int i18 = 0; i18 < to9VarArr.length; i18++) {
                        if (!zArr[i18]) {
                            to9 to9Var5 = to9VarArr[i18];
                            int i19 = i17 - 1;
                            if (i17 > 0) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            to9Var5.e = i2 + i16;
                            i17 = i19;
                        }
                    }
                }
            }
            for (to9 to9Var6 : to9VarArr) {
                i7 += to9Var6.e;
            }
            int F = vo8.F(i10);
            if (F != 1) {
                if (F != 2) {
                    i4 = 0;
                } else {
                    i4 = (i - i7) / 2;
                }
            } else {
                i4 = i - i7;
            }
            for (to9 to9Var7 : to9VarArr) {
                to9Var7.d = i4;
                i4 += to9Var7.e + M;
            }
        }
    }

    public final void m0(to9 to9Var) {
        to9 to9Var2 = this.c0;
        if (to9Var2 != to9Var) {
            if (to9Var2 != null) {
                to9Var2.n(false);
            }
            this.c0 = to9Var;
            if (to9Var != null) {
                to9Var.n(true);
            }
        }
    }

    public final void n0() {
        wp9 wp9Var = this.a;
        int i = wp9Var.C;
        int i2 = wp9Var.S;
        Rect rect = this.b;
        int max = Math.max(0, ((((i + i2) + wp9Var.T) - (i2 << 1)) - rect.left) - rect.right);
        if (this.b0 != max) {
            l0(max);
        }
    }

    @Override
    public final void r(Canvas canvas) {
        to9[] to9VarArr;
        n0();
        for (to9 to9Var : this.Z) {
            canvas.save();
            canvas.translate(to9Var.d, Math.round((J() - to9Var.d()) / 2.0f));
            to9Var.b(canvas);
            canvas.restore();
        }
    }
}
