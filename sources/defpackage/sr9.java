package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class sr9 extends qr9 {
    public final rr9[] Z;
    public final int a0;
    public int b0;
    public rr9 c0;
    public rr9 d0;
    public final bl2 e0;

    public sr9(us9 us9Var, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(us9Var, rect, i);
        this.b0 = -1;
        this.e0 = new bl2(new fu8(this, (byte) 9));
        this.Z = new rr9[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            rr9[] rr9VarArr = this.Z;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            rr9VarArr[i2] = new rr9(us9Var, i, us9Var.l(pageButton.text, us9.Q(16, 13)), pageButton, pageButton.type, pageButton.style, npb.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new b59(this, (byte) 23));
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
        rr9[] rr9VarArr = this.Z;
        if (rr9VarArr.length == 0) {
            c = am.M(this.a.M + 18);
        } else {
            c = rr9VarArr[0].c();
        }
        Rect rect = this.b;
        return am.M(4.333f) + rect.top + c + rect.bottom;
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
        rr9[] rr9VarArr;
        for (rr9 rr9Var : this.Z) {
            rr9Var.a.k(this.Y);
        }
    }

    @Override
    public final void W() {
        rr9[] rr9VarArr;
        for (rr9 rr9Var : this.Z) {
            rr9Var.a.h(this.Y);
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

    public final rr9 j0(float f, float f2) {
        int c;
        int i;
        n0();
        rr9[] rr9VarArr = this.Z;
        if (rr9VarArr.length == 0) {
            c = am.M(this.a.M + 18);
        } else {
            c = rr9VarArr[0].c();
        }
        float J = (J() - c) / 2.0f;
        if (f2 >= J && f2 <= J + c) {
            for (rr9 rr9Var : rr9VarArr) {
                if (f >= rr9Var.d && f <= i + rr9Var.e) {
                    return rr9Var;
                }
            }
            return null;
        }
        return null;
    }

    public final int k0() {
        rr9[] rr9VarArr = this.Z;
        int length = rr9VarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * am.M(7.0f);
        for (rr9 rr9Var : rr9VarArr) {
            M += rr9Var.h();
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
        rr9[] rr9VarArr = this.Z;
        int length = rr9VarArr.length;
        if (length != 0) {
            int M = am.M(7.0f);
            int i7 = (length - 1) * M;
            int max = Math.max(0, i - i7);
            int i8 = 0;
            for (rr9 rr9Var : rr9VarArr) {
                int h = rr9Var.h();
                rr9Var.e = h;
                i8 += h;
            }
            int i9 = this.a0;
            if (i8 > max) {
                int i10 = 0;
                for (rr9 rr9Var2 : rr9VarArr) {
                    i10 += rr9Var2.e - rr9Var2.e();
                }
                if (i10 <= 0) {
                    for (rr9 rr9Var3 : rr9VarArr) {
                        rr9Var3.e = rr9Var3.e();
                    }
                } else {
                    int min = Math.min(i8 - max, i10);
                    int i11 = 0;
                    int i12 = 0;
                    while (i11 < rr9VarArr.length) {
                        rr9 rr9Var4 = rr9VarArr[i11];
                        int e = rr9Var4.e - rr9Var4.e();
                        if (i11 == rr9VarArr.length - 1) {
                            i6 = min - i12;
                            i5 = i11;
                        } else {
                            i5 = i11;
                            i6 = (int) ((min * e) / i10);
                        }
                        int min2 = Math.min(i6, e);
                        rr9Var4.e -= min2;
                        i12 += min2;
                        i11 = i5 + 1;
                    }
                }
            } else if (i9 == 4) {
                boolean[] zArr = new boolean[rr9VarArr.length];
                int length2 = rr9VarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i13 = max / length2;
                    z = false;
                    for (int i14 = 0; i14 < rr9VarArr.length; i14++) {
                        if (!zArr[i14] && (i3 = rr9VarArr[i14].e) > i13) {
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
                    for (int i17 = 0; i17 < rr9VarArr.length; i17++) {
                        if (!zArr[i17]) {
                            rr9 rr9Var5 = rr9VarArr[i17];
                            int i18 = i16 - 1;
                            if (i16 > 0) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            rr9Var5.e = i2 + i15;
                            i16 = i18;
                        }
                    }
                }
            }
            for (rr9 rr9Var6 : rr9VarArr) {
                i7 += rr9Var6.e;
            }
            int F = zr8.F(i9);
            if (F != 1) {
                if (F != 2) {
                    i4 = 0;
                } else {
                    i4 = (i - i7) / 2;
                }
            } else {
                i4 = i - i7;
            }
            for (rr9 rr9Var7 : rr9VarArr) {
                rr9Var7.d = i4;
                i4 += rr9Var7.e + M;
            }
        }
    }

    public final void m0(rr9 rr9Var) {
        rr9 rr9Var2 = this.c0;
        if (rr9Var2 != rr9Var) {
            if (rr9Var2 != null) {
                rr9Var2.m(false);
            }
            this.c0 = rr9Var;
            if (rr9Var != null) {
                rr9Var.m(true);
            }
        }
    }

    public final void n0() {
        us9 us9Var = this.a;
        int i = us9Var.C;
        int i2 = us9Var.S;
        Rect rect = this.b;
        int max = Math.max(0, ((((i + i2) + us9Var.T) - (i2 << 1)) - rect.left) - rect.right);
        if (this.b0 != max) {
            l0(max);
        }
    }

    @Override
    public final void r(Canvas canvas) {
        rr9[] rr9VarArr;
        n0();
        for (rr9 rr9Var : this.Z) {
            canvas.save();
            canvas.translate(rr9Var.d, Math.round((J() - rr9Var.c()) / 2.0f));
            rr9Var.a(canvas);
            canvas.restore();
        }
    }
}
