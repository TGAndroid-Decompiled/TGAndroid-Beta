package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class un9 extends sn9 {
    public final tn9[] Z;
    public final int a0;
    public int b0;
    public tn9 c0;
    public tn9 d0;
    public final mj2 e0;

    public un9(wo9 wo9Var, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(wo9Var, rect, i);
        this.b0 = -1;
        this.e0 = new mj2(new d39(this, (byte) 6));
        this.Z = new tn9[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            tn9[] tn9VarArr = this.Z;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            tn9VarArr[i2] = new tn9(wo9Var, i, wo9Var.l(pageButton.text, wo9.Q(16, 13)), pageButton, pageButton.type, pageButton.style, blb.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new j99(this, (byte) 11));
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
        tn9[] tn9VarArr = this.Z;
        if (tn9VarArr.length == 0) {
            c = hl.M(this.a.M + 18);
        } else {
            c = tn9VarArr[0].c();
        }
        Rect rect = this.b;
        return hl.M(4.333f) + rect.top + c + rect.bottom;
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
        tn9[] tn9VarArr;
        for (tn9 tn9Var : this.Z) {
            tn9Var.a.k(this.Y);
        }
    }

    @Override
    public final void W() {
        tn9[] tn9VarArr;
        for (tn9 tn9Var : this.Z) {
            tn9Var.a.h(this.Y);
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

    public final tn9 j0(float f, float f2) {
        int c;
        int i;
        n0();
        tn9[] tn9VarArr = this.Z;
        if (tn9VarArr.length == 0) {
            c = hl.M(this.a.M + 18);
        } else {
            c = tn9VarArr[0].c();
        }
        float J = (J() - c) / 2.0f;
        if (f2 >= J && f2 <= J + c) {
            for (tn9 tn9Var : tn9VarArr) {
                if (f >= tn9Var.d && f <= i + tn9Var.e) {
                    return tn9Var;
                }
            }
            return null;
        }
        return null;
    }

    public final int k0() {
        tn9[] tn9VarArr = this.Z;
        int length = tn9VarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * hl.M(7.0f);
        for (tn9 tn9Var : tn9VarArr) {
            M += tn9Var.h();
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
        tn9[] tn9VarArr = this.Z;
        int length = tn9VarArr.length;
        if (length != 0) {
            int M = hl.M(7.0f);
            int i7 = (length - 1) * M;
            int max = Math.max(0, i - i7);
            int i8 = 0;
            for (tn9 tn9Var : tn9VarArr) {
                int h = tn9Var.h();
                tn9Var.e = h;
                i8 += h;
            }
            int i9 = this.a0;
            if (i8 > max) {
                int i10 = 0;
                for (tn9 tn9Var2 : tn9VarArr) {
                    i10 += tn9Var2.e - tn9Var2.e();
                }
                if (i10 <= 0) {
                    for (tn9 tn9Var3 : tn9VarArr) {
                        tn9Var3.e = tn9Var3.e();
                    }
                } else {
                    int min = Math.min(i8 - max, i10);
                    int i11 = 0;
                    int i12 = 0;
                    while (i11 < tn9VarArr.length) {
                        tn9 tn9Var4 = tn9VarArr[i11];
                        int e = tn9Var4.e - tn9Var4.e();
                        if (i11 == tn9VarArr.length - 1) {
                            i6 = min - i12;
                            i5 = i11;
                        } else {
                            i5 = i11;
                            i6 = (int) ((min * e) / i10);
                        }
                        int min2 = Math.min(i6, e);
                        tn9Var4.e -= min2;
                        i12 += min2;
                        i11 = i5 + 1;
                    }
                }
            } else if (i9 == 4) {
                boolean[] zArr = new boolean[tn9VarArr.length];
                int length2 = tn9VarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i13 = max / length2;
                    z = false;
                    for (int i14 = 0; i14 < tn9VarArr.length; i14++) {
                        if (!zArr[i14] && (i3 = tn9VarArr[i14].e) > i13) {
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
                    for (int i17 = 0; i17 < tn9VarArr.length; i17++) {
                        if (!zArr[i17]) {
                            tn9 tn9Var5 = tn9VarArr[i17];
                            int i18 = i16 - 1;
                            if (i16 > 0) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            tn9Var5.e = i2 + i15;
                            i16 = i18;
                        }
                    }
                }
            }
            for (tn9 tn9Var6 : tn9VarArr) {
                i7 += tn9Var6.e;
            }
            int F = tn8.F(i9);
            if (F != 1) {
                if (F != 2) {
                    i4 = 0;
                } else {
                    i4 = (i - i7) / 2;
                }
            } else {
                i4 = i - i7;
            }
            for (tn9 tn9Var7 : tn9VarArr) {
                tn9Var7.d = i4;
                i4 += tn9Var7.e + M;
            }
        }
    }

    public final void m0(tn9 tn9Var) {
        tn9 tn9Var2 = this.c0;
        if (tn9Var2 != tn9Var) {
            if (tn9Var2 != null) {
                tn9Var2.m(false);
            }
            this.c0 = tn9Var;
            if (tn9Var != null) {
                tn9Var.m(true);
            }
        }
    }

    public final void n0() {
        wo9 wo9Var = this.a;
        int i = wo9Var.C;
        int i2 = wo9Var.S;
        Rect rect = this.b;
        int max = Math.max(0, ((((i + i2) + wo9Var.T) - (i2 << 1)) - rect.left) - rect.right);
        if (this.b0 != max) {
            l0(max);
        }
    }

    @Override
    public final void r(Canvas canvas) {
        tn9[] tn9VarArr;
        n0();
        for (tn9 tn9Var : this.Z) {
            canvas.save();
            canvas.translate(tn9Var.d, Math.round((J() - tn9Var.c()) / 2.0f));
            tn9Var.a(canvas);
            canvas.restore();
        }
    }
}
