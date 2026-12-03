package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class pp9 extends np9 {
    public final op9[] Z;
    public final int a0;
    public int b0;
    public op9 c0;
    public op9 d0;
    public final tk2 e0;

    public pp9(rq9 rq9Var, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(rq9Var, rect, i);
        this.b0 = -1;
        this.e0 = new tk2(new v59(this, (byte) 5));
        this.Z = new op9[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            op9[] op9VarArr = this.Z;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            op9VarArr[i2] = new op9(rq9Var, i, rq9Var.l(pageButton.text, rq9.Q(16, 13)), pageButton, pageButton.type, pageButton.style, anb.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new n99(this, (byte) 15));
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
        op9[] op9VarArr = this.Z;
        if (op9VarArr.length == 0) {
            c = pl.M(this.a.M + 18);
        } else {
            c = op9VarArr[0].c();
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
        op9[] op9VarArr;
        for (op9 op9Var : this.Z) {
            op9Var.a.k(this.Y);
        }
    }

    @Override
    public final void W() {
        op9[] op9VarArr;
        for (op9 op9Var : this.Z) {
            op9Var.a.h(this.Y);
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

    public final op9 j0(float f, float f2) {
        int c;
        int i;
        n0();
        op9[] op9VarArr = this.Z;
        if (op9VarArr.length == 0) {
            c = pl.M(this.a.M + 18);
        } else {
            c = op9VarArr[0].c();
        }
        float J = (J() - c) / 2.0f;
        if (f2 >= J && f2 <= J + c) {
            for (op9 op9Var : op9VarArr) {
                if (f >= op9Var.d && f <= i + op9Var.e) {
                    return op9Var;
                }
            }
            return null;
        }
        return null;
    }

    public final int k0() {
        op9[] op9VarArr = this.Z;
        int length = op9VarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * pl.M(7.0f);
        for (op9 op9Var : op9VarArr) {
            M += op9Var.h();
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
        op9[] op9VarArr = this.Z;
        int length = op9VarArr.length;
        if (length != 0) {
            int M = pl.M(7.0f);
            int i7 = (length - 1) * M;
            int max = Math.max(0, i - i7);
            int i8 = 0;
            for (op9 op9Var : op9VarArr) {
                int h = op9Var.h();
                op9Var.e = h;
                i8 += h;
            }
            int i9 = this.a0;
            if (i8 > max) {
                int i10 = 0;
                for (op9 op9Var2 : op9VarArr) {
                    i10 += op9Var2.e - op9Var2.e();
                }
                if (i10 <= 0) {
                    for (op9 op9Var3 : op9VarArr) {
                        op9Var3.e = op9Var3.e();
                    }
                } else {
                    int min = Math.min(i8 - max, i10);
                    int i11 = 0;
                    int i12 = 0;
                    while (i11 < op9VarArr.length) {
                        op9 op9Var4 = op9VarArr[i11];
                        int e = op9Var4.e - op9Var4.e();
                        if (i11 == op9VarArr.length - 1) {
                            i6 = min - i12;
                            i5 = i11;
                        } else {
                            i5 = i11;
                            i6 = (int) ((min * e) / i10);
                        }
                        int min2 = Math.min(i6, e);
                        op9Var4.e -= min2;
                        i12 += min2;
                        i11 = i5 + 1;
                    }
                }
            } else if (i9 == 4) {
                boolean[] zArr = new boolean[op9VarArr.length];
                int length2 = op9VarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i13 = max / length2;
                    z = false;
                    for (int i14 = 0; i14 < op9VarArr.length; i14++) {
                        if (!zArr[i14] && (i3 = op9VarArr[i14].e) > i13) {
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
                    for (int i17 = 0; i17 < op9VarArr.length; i17++) {
                        if (!zArr[i17]) {
                            op9 op9Var5 = op9VarArr[i17];
                            int i18 = i16 - 1;
                            if (i16 > 0) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            op9Var5.e = i2 + i15;
                            i16 = i18;
                        }
                    }
                }
            }
            for (op9 op9Var6 : op9VarArr) {
                i7 += op9Var6.e;
            }
            int F = op8.F(i9);
            if (F != 1) {
                if (F != 2) {
                    i4 = 0;
                } else {
                    i4 = (i - i7) / 2;
                }
            } else {
                i4 = i - i7;
            }
            for (op9 op9Var7 : op9VarArr) {
                op9Var7.d = i4;
                i4 += op9Var7.e + M;
            }
        }
    }

    public final void m0(op9 op9Var) {
        op9 op9Var2 = this.c0;
        if (op9Var2 != op9Var) {
            if (op9Var2 != null) {
                op9Var2.m(false);
            }
            this.c0 = op9Var;
            if (op9Var != null) {
                op9Var.m(true);
            }
        }
    }

    public final void n0() {
        rq9 rq9Var = this.a;
        int i = rq9Var.C;
        int i2 = rq9Var.S;
        Rect rect = this.b;
        int max = Math.max(0, ((((i + i2) + rq9Var.T) - (i2 << 1)) - rect.left) - rect.right);
        if (this.b0 != max) {
            l0(max);
        }
    }

    @Override
    public final void r(Canvas canvas) {
        op9[] op9VarArr;
        n0();
        for (op9 op9Var : this.Z) {
            canvas.save();
            canvas.translate(op9Var.d, Math.round((J() - op9Var.c()) / 2.0f));
            op9Var.a(canvas);
            canvas.restore();
        }
    }
}
