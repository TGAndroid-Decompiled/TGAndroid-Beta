package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class at9 extends ys9 {
    public final zs9[] Z;
    public final int a0;
    public int b0;
    public zs9 c0;
    public zs9 d0;
    public final nl2 e0;

    public at9(cu9 cu9Var, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(cu9Var, rect, i);
        this.b0 = -1;
        this.e0 = new nl2(new zz8(this, (byte) 8));
        this.Z = new zs9[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            zs9[] zs9VarArr = this.Z;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            zs9VarArr[i2] = new zs9(cu9Var, i, cu9Var.l(pageButton.text, cu9.Q(16, 13)), pageButton, pageButton.type, pageButton.style, frb.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new i49(this, (byte) 26));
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
        zs9[] zs9VarArr = this.Z;
        if (zs9VarArr.length == 0) {
            d = bm.M(this.a.M + 18);
        } else {
            d = zs9VarArr[0].d();
        }
        Rect rect = this.b;
        return bm.M(4.333f) + rect.top + d + rect.bottom;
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
        for (zs9 zs9Var : this.Z) {
            zs9Var.a(this.Y);
        }
    }

    @Override
    public final void W() {
        zs9[] zs9VarArr;
        for (zs9 zs9Var : this.Z) {
            zs9Var.a.h(this.Y);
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

    public final zs9 j0(float f, float f2) {
        int d;
        int i;
        n0();
        zs9[] zs9VarArr = this.Z;
        if (zs9VarArr.length == 0) {
            d = bm.M(this.a.M + 18);
        } else {
            d = zs9VarArr[0].d();
        }
        float J = (J() - d) / 2.0f;
        if (f2 >= J && f2 <= J + d) {
            for (zs9 zs9Var : zs9VarArr) {
                if (f >= zs9Var.d && f <= i + zs9Var.e) {
                    return zs9Var;
                }
            }
            return null;
        }
        return null;
    }

    public final int k0() {
        zs9[] zs9VarArr = this.Z;
        int length = zs9VarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * bm.M(7.0f);
        for (zs9 zs9Var : zs9VarArr) {
            M += zs9Var.i();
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
        zs9[] zs9VarArr = this.Z;
        int length = zs9VarArr.length;
        if (length != 0) {
            int M = bm.M(7.0f);
            int i7 = (length - 1) * M;
            int max = Math.max(0, i - i7);
            int i8 = 0;
            for (zs9 zs9Var : zs9VarArr) {
                int i9 = zs9Var.i();
                zs9Var.e = i9;
                i8 += i9;
            }
            int i10 = this.a0;
            if (i8 > max) {
                int i11 = 0;
                for (zs9 zs9Var2 : zs9VarArr) {
                    i11 += zs9Var2.e - zs9Var2.f();
                }
                if (i11 <= 0) {
                    for (zs9 zs9Var3 : zs9VarArr) {
                        zs9Var3.e = zs9Var3.f();
                    }
                } else {
                    int min = Math.min(i8 - max, i11);
                    int i12 = 0;
                    int i13 = 0;
                    while (i12 < zs9VarArr.length) {
                        zs9 zs9Var4 = zs9VarArr[i12];
                        int f = zs9Var4.e - zs9Var4.f();
                        if (i12 == zs9VarArr.length - 1) {
                            i6 = min - i13;
                            i5 = i12;
                        } else {
                            i5 = i12;
                            i6 = (int) ((min * f) / i11);
                        }
                        int min2 = Math.min(i6, f);
                        zs9Var4.e -= min2;
                        i13 += min2;
                        i12 = i5 + 1;
                    }
                }
            } else if (i10 == 4) {
                boolean[] zArr = new boolean[zs9VarArr.length];
                int length2 = zs9VarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i14 = max / length2;
                    z = false;
                    for (int i15 = 0; i15 < zs9VarArr.length; i15++) {
                        if (!zArr[i15] && (i3 = zs9VarArr[i15].e) > i14) {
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
                    for (int i18 = 0; i18 < zs9VarArr.length; i18++) {
                        if (!zArr[i18]) {
                            zs9 zs9Var5 = zs9VarArr[i18];
                            int i19 = i17 - 1;
                            if (i17 > 0) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            zs9Var5.e = i2 + i16;
                            i17 = i19;
                        }
                    }
                }
            }
            for (zs9 zs9Var6 : zs9VarArr) {
                i7 += zs9Var6.e;
            }
            int F = ct8.F(i10);
            if (F != 1) {
                if (F != 2) {
                    i4 = 0;
                } else {
                    i4 = (i - i7) / 2;
                }
            } else {
                i4 = i - i7;
            }
            for (zs9 zs9Var7 : zs9VarArr) {
                zs9Var7.d = i4;
                i4 += zs9Var7.e + M;
            }
        }
    }

    public final void m0(zs9 zs9Var) {
        zs9 zs9Var2 = this.c0;
        if (zs9Var2 != zs9Var) {
            if (zs9Var2 != null) {
                zs9Var2.n(false);
            }
            this.c0 = zs9Var;
            if (zs9Var != null) {
                zs9Var.n(true);
            }
        }
    }

    public final void n0() {
        cu9 cu9Var = this.a;
        int i = cu9Var.C;
        int i2 = cu9Var.S;
        Rect rect = this.b;
        int max = Math.max(0, ((((i + i2) + cu9Var.T) - (i2 << 1)) - rect.left) - rect.right);
        if (this.b0 != max) {
            l0(max);
        }
    }

    @Override
    public final void r(Canvas canvas) {
        zs9[] zs9VarArr;
        n0();
        for (zs9 zs9Var : this.Z) {
            canvas.save();
            canvas.translate(zs9Var.d, Math.round((J() - zs9Var.d()) / 2.0f));
            zs9Var.b(canvas);
            canvas.restore();
        }
    }
}
