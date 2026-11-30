package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class nm9 extends lm9 {
    public final mm9[] X;
    public final int Y;
    public int Z;
    public mm9 a0;
    public mm9 b0;
    public final lj2 c0;

    public nm9(pn9 pn9Var, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(pn9Var, rect, i);
        this.Z = -1;
        this.c0 = new lj2(new t29(this, (byte) 5));
        this.X = new mm9[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            mm9[] mm9VarArr = this.X;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            mm9VarArr[i2] = new mm9(pn9Var, i, pn9Var.l(pageButton.text, pn9.Q(16, 13)), pageButton, pageButton.type, pageButton.style, ujb.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new d89(this, (byte) 11));
        }
        if (pageblockbuttonrow.align_left) {
            this.Y = 1;
        } else if (pageblockbuttonrow.align_center) {
            this.Y = 3;
        } else if (pageblockbuttonrow.align_right) {
            this.Y = 2;
        } else {
            this.Y = 4;
        }
        j0(i0());
    }

    @Override
    public final int H() {
        int c;
        mm9[] mm9VarArr = this.X;
        if (mm9VarArr.length == 0) {
            c = gl.M(this.a.M + 18);
        } else {
            c = mm9VarArr[0].c();
        }
        Rect rect = this.b;
        return gl.M(4.333f) + rect.top + c + rect.bottom;
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return i0() + rect.left + rect.right;
    }

    @Override
    public final boolean P() {
        if (this.b0 != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void S() {
        mm9[] mm9VarArr;
        for (mm9 mm9Var : this.X) {
            mm9Var.a.i(this.W);
        }
    }

    @Override
    public final void U() {
        mm9[] mm9VarArr;
        for (mm9 mm9Var : this.X) {
            mm9Var.a.f(this.W);
        }
    }

    @Override
    public final boolean X(MotionEvent motionEvent) {
        View view = this.W;
        if (view == null) {
            return false;
        }
        return this.c0.a(view, motionEvent);
    }

    public final mm9 h0(float f, float f2) {
        int c;
        int i;
        l0();
        mm9[] mm9VarArr = this.X;
        if (mm9VarArr.length == 0) {
            c = gl.M(this.a.M + 18);
        } else {
            c = mm9VarArr[0].c();
        }
        float H = (H() - c) / 2.0f;
        if (f2 >= H && f2 <= H + c) {
            for (mm9 mm9Var : mm9VarArr) {
                if (f >= mm9Var.d && f <= i + mm9Var.e) {
                    return mm9Var;
                }
            }
            return null;
        }
        return null;
    }

    public final int i0() {
        mm9[] mm9VarArr = this.X;
        int length = mm9VarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * gl.M(7.0f);
        for (mm9 mm9Var : mm9VarArr) {
            M += mm9Var.h();
        }
        return Math.min(this.c, M);
    }

    public final void j0(int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        int i5;
        int i6;
        this.Z = i;
        mm9[] mm9VarArr = this.X;
        int length = mm9VarArr.length;
        if (length != 0) {
            int M = gl.M(7.0f);
            int i7 = (length - 1) * M;
            int max = Math.max(0, i - i7);
            int i8 = 0;
            for (mm9 mm9Var : mm9VarArr) {
                int h = mm9Var.h();
                mm9Var.e = h;
                i8 += h;
            }
            int i9 = this.Y;
            if (i8 > max) {
                int i10 = 0;
                for (mm9 mm9Var2 : mm9VarArr) {
                    i10 += mm9Var2.e - mm9Var2.e();
                }
                if (i10 <= 0) {
                    for (mm9 mm9Var3 : mm9VarArr) {
                        mm9Var3.e = mm9Var3.e();
                    }
                } else {
                    int min = Math.min(i8 - max, i10);
                    int i11 = 0;
                    int i12 = 0;
                    while (i11 < mm9VarArr.length) {
                        mm9 mm9Var4 = mm9VarArr[i11];
                        int e = mm9Var4.e - mm9Var4.e();
                        if (i11 == mm9VarArr.length - 1) {
                            i6 = min - i12;
                            i5 = i11;
                        } else {
                            i5 = i11;
                            i6 = (int) ((min * e) / i10);
                        }
                        int min2 = Math.min(i6, e);
                        mm9Var4.e -= min2;
                        i12 += min2;
                        i11 = i5 + 1;
                    }
                }
            } else if (i9 == 4) {
                boolean[] zArr = new boolean[mm9VarArr.length];
                int length2 = mm9VarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i13 = max / length2;
                    z = false;
                    for (int i14 = 0; i14 < mm9VarArr.length; i14++) {
                        if (!zArr[i14] && (i3 = mm9VarArr[i14].e) > i13) {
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
                    for (int i17 = 0; i17 < mm9VarArr.length; i17++) {
                        if (!zArr[i17]) {
                            mm9 mm9Var5 = mm9VarArr[i17];
                            int i18 = i16 - 1;
                            if (i16 > 0) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            mm9Var5.e = i2 + i15;
                            i16 = i18;
                        }
                    }
                }
            }
            for (mm9 mm9Var6 : mm9VarArr) {
                i7 += mm9Var6.e;
            }
            int F = km8.F(i9);
            if (F != 1) {
                if (F != 2) {
                    i4 = 0;
                } else {
                    i4 = (i - i7) / 2;
                }
            } else {
                i4 = i - i7;
            }
            for (mm9 mm9Var7 : mm9VarArr) {
                mm9Var7.d = i4;
                i4 += mm9Var7.e + M;
            }
        }
    }

    public final void k0(mm9 mm9Var) {
        mm9 mm9Var2 = this.a0;
        if (mm9Var2 != mm9Var) {
            if (mm9Var2 != null) {
                mm9Var2.m(false);
            }
            this.a0 = mm9Var;
            if (mm9Var != null) {
                mm9Var.m(true);
            }
        }
    }

    public final void l0() {
        pn9 pn9Var = this.a;
        int i = pn9Var.C;
        int i2 = pn9Var.S;
        Rect rect = this.b;
        int max = Math.max(0, ((((i + i2) + pn9Var.T) - (i2 << 1)) - rect.left) - rect.right);
        if (this.Z != max) {
            j0(max);
        }
    }

    @Override
    public final void p(Canvas canvas) {
        mm9[] mm9VarArr;
        l0();
        for (mm9 mm9Var : this.X) {
            canvas.save();
            canvas.translate(mm9Var.d, Math.round((H() - mm9Var.c()) / 2.0f));
            mm9Var.a(canvas);
            canvas.restore();
        }
    }
}
