package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class er9 extends cr9 {
    public final dr9[] Z;
    public final int a0;
    public int b0;
    public dr9 c0;
    public dr9 d0;
    public final xk2 e0;

    public er9(gs9 gs9Var, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(gs9Var, rect, i);
        this.b0 = -1;
        this.e0 = new xk2(new he9(this, (byte) 4));
        this.Z = new dr9[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            dr9[] dr9VarArr = this.Z;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            dr9VarArr[i2] = new dr9(gs9Var, i, gs9Var.l(pageButton.text, gs9.Q(16, 13)), pageButton, pageButton.type, pageButton.style, vob.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new u79(this, (byte) 19));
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
        dr9[] dr9VarArr = this.Z;
        if (dr9VarArr.length == 0) {
            c = ul.M(this.a.M + 18);
        } else {
            c = dr9VarArr[0].c();
        }
        Rect rect = this.b;
        return ul.M(4.333f) + rect.top + c + rect.bottom;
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
        dr9[] dr9VarArr;
        for (dr9 dr9Var : this.Z) {
            dr9Var.a.k(this.Y);
        }
    }

    @Override
    public final void W() {
        dr9[] dr9VarArr;
        for (dr9 dr9Var : this.Z) {
            dr9Var.a.h(this.Y);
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

    public final dr9 j0(float f, float f2) {
        int c;
        int i;
        n0();
        dr9[] dr9VarArr = this.Z;
        if (dr9VarArr.length == 0) {
            c = ul.M(this.a.M + 18);
        } else {
            c = dr9VarArr[0].c();
        }
        float J = (J() - c) / 2.0f;
        if (f2 >= J && f2 <= J + c) {
            for (dr9 dr9Var : dr9VarArr) {
                if (f >= dr9Var.d && f <= i + dr9Var.e) {
                    return dr9Var;
                }
            }
            return null;
        }
        return null;
    }

    public final int k0() {
        dr9[] dr9VarArr = this.Z;
        int length = dr9VarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * ul.M(7.0f);
        for (dr9 dr9Var : dr9VarArr) {
            M += dr9Var.h();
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
        dr9[] dr9VarArr = this.Z;
        int length = dr9VarArr.length;
        if (length != 0) {
            int M = ul.M(7.0f);
            int i7 = (length - 1) * M;
            int max = Math.max(0, i - i7);
            int i8 = 0;
            for (dr9 dr9Var : dr9VarArr) {
                int h = dr9Var.h();
                dr9Var.e = h;
                i8 += h;
            }
            int i9 = this.a0;
            if (i8 > max) {
                int i10 = 0;
                for (dr9 dr9Var2 : dr9VarArr) {
                    i10 += dr9Var2.e - dr9Var2.e();
                }
                if (i10 <= 0) {
                    for (dr9 dr9Var3 : dr9VarArr) {
                        dr9Var3.e = dr9Var3.e();
                    }
                } else {
                    int min = Math.min(i8 - max, i10);
                    int i11 = 0;
                    int i12 = 0;
                    while (i11 < dr9VarArr.length) {
                        dr9 dr9Var4 = dr9VarArr[i11];
                        int e = dr9Var4.e - dr9Var4.e();
                        if (i11 == dr9VarArr.length - 1) {
                            i6 = min - i12;
                            i5 = i11;
                        } else {
                            i5 = i11;
                            i6 = (int) ((min * e) / i10);
                        }
                        int min2 = Math.min(i6, e);
                        dr9Var4.e -= min2;
                        i12 += min2;
                        i11 = i5 + 1;
                    }
                }
            } else if (i9 == 4) {
                boolean[] zArr = new boolean[dr9VarArr.length];
                int length2 = dr9VarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i13 = max / length2;
                    z = false;
                    for (int i14 = 0; i14 < dr9VarArr.length; i14++) {
                        if (!zArr[i14] && (i3 = dr9VarArr[i14].e) > i13) {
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
                    for (int i17 = 0; i17 < dr9VarArr.length; i17++) {
                        if (!zArr[i17]) {
                            dr9 dr9Var5 = dr9VarArr[i17];
                            int i18 = i16 - 1;
                            if (i16 > 0) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            dr9Var5.e = i2 + i15;
                            i16 = i18;
                        }
                    }
                }
            }
            for (dr9 dr9Var6 : dr9VarArr) {
                i7 += dr9Var6.e;
            }
            int F = er8.F(i9);
            if (F != 1) {
                if (F != 2) {
                    i4 = 0;
                } else {
                    i4 = (i - i7) / 2;
                }
            } else {
                i4 = i - i7;
            }
            for (dr9 dr9Var7 : dr9VarArr) {
                dr9Var7.d = i4;
                i4 += dr9Var7.e + M;
            }
        }
    }

    public final void m0(dr9 dr9Var) {
        dr9 dr9Var2 = this.c0;
        if (dr9Var2 != dr9Var) {
            if (dr9Var2 != null) {
                dr9Var2.m(false);
            }
            this.c0 = dr9Var;
            if (dr9Var != null) {
                dr9Var.m(true);
            }
        }
    }

    public final void n0() {
        gs9 gs9Var = this.a;
        int i = gs9Var.C;
        int i2 = gs9Var.S;
        Rect rect = this.b;
        int max = Math.max(0, ((((i + i2) + gs9Var.T) - (i2 << 1)) - rect.left) - rect.right);
        if (this.b0 != max) {
            l0(max);
        }
    }

    @Override
    public final void r(Canvas canvas) {
        dr9[] dr9VarArr;
        n0();
        for (dr9 dr9Var : this.Z) {
            canvas.save();
            canvas.translate(dr9Var.d, Math.round((J() - dr9Var.c()) / 2.0f));
            dr9Var.a(canvas);
            canvas.restore();
        }
    }
}
