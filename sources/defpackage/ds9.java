package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class ds9 extends bs9 {
    public final cs9[] c0;
    public final int d0;
    public int e0;
    public cs9 f0;
    public cs9 g0;
    public final vk2 h0;

    public ds9(ft9 ft9Var, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(ft9Var, rect, i);
        this.e0 = -1;
        this.h0 = new vk2(new ph8(this, (byte) 11));
        this.c0 = new cs9[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            cs9[] cs9VarArr = this.c0;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            cs9VarArr[i2] = new cs9(ft9Var, i, ft9Var.l(pageButton.text, ft9.Q(16, 13)), pageButton, pageButton.type, pageButton.style, njd.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new vm9(this, (byte) 6));
        }
        if (pageblockbuttonrow.align_left) {
            this.d0 = 1;
        } else if (pageblockbuttonrow.align_center) {
            this.d0 = 3;
        } else if (pageblockbuttonrow.align_right) {
            this.d0 = 2;
        } else {
            this.d0 = 4;
        }
        l0(k0());
    }

    @Override
    public final int J() {
        int c;
        cs9[] cs9VarArr = this.c0;
        if (cs9VarArr.length == 0) {
            c = nm.M(this.a.M + 18);
        } else {
            c = cs9VarArr[0].c();
        }
        Rect rect = this.b;
        return nm.M(4.333f) + rect.top + c + rect.bottom;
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
        cs9[] cs9VarArr;
        for (cs9 cs9Var : this.c0) {
            cs9Var.a.k(this.b0);
        }
    }

    @Override
    public final void W() {
        cs9[] cs9VarArr;
        for (cs9 cs9Var : this.c0) {
            cs9Var.a.h(this.b0);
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

    public final cs9 j0(float f, float f2) {
        int c;
        int i;
        n0();
        cs9[] cs9VarArr = this.c0;
        if (cs9VarArr.length == 0) {
            c = nm.M(this.a.M + 18);
        } else {
            c = cs9VarArr[0].c();
        }
        float J = (J() - c) / 2.0f;
        if (f2 >= J && f2 <= J + c) {
            for (cs9 cs9Var : cs9VarArr) {
                if (f >= cs9Var.d && f <= i + cs9Var.e) {
                    return cs9Var;
                }
            }
            return null;
        }
        return null;
    }

    public final int k0() {
        cs9[] cs9VarArr = this.c0;
        int length = cs9VarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * nm.M(7.0f);
        for (cs9 cs9Var : cs9VarArr) {
            M += cs9Var.h();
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
        cs9[] cs9VarArr = this.c0;
        int length = cs9VarArr.length;
        if (length != 0) {
            int M = nm.M(7.0f);
            int i7 = (length - 1) * M;
            int max = Math.max(0, i - i7);
            int i8 = 0;
            for (cs9 cs9Var : cs9VarArr) {
                int h = cs9Var.h();
                cs9Var.e = h;
                i8 += h;
            }
            int i9 = this.d0;
            if (i8 > max) {
                int i10 = 0;
                for (cs9 cs9Var2 : cs9VarArr) {
                    i10 += cs9Var2.e - cs9Var2.e();
                }
                if (i10 <= 0) {
                    for (cs9 cs9Var3 : cs9VarArr) {
                        cs9Var3.e = cs9Var3.e();
                    }
                } else {
                    int min = Math.min(i8 - max, i10);
                    int i11 = 0;
                    int i12 = 0;
                    while (i11 < cs9VarArr.length) {
                        cs9 cs9Var4 = cs9VarArr[i11];
                        int e = cs9Var4.e - cs9Var4.e();
                        if (i11 == cs9VarArr.length - 1) {
                            i6 = min - i12;
                            i5 = i11;
                        } else {
                            i5 = i11;
                            i6 = (int) ((min * e) / i10);
                        }
                        int min2 = Math.min(i6, e);
                        cs9Var4.e -= min2;
                        i12 += min2;
                        i11 = i5 + 1;
                    }
                }
            } else if (i9 == 4) {
                boolean[] zArr = new boolean[cs9VarArr.length];
                int length2 = cs9VarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i13 = max / length2;
                    z = false;
                    for (int i14 = 0; i14 < cs9VarArr.length; i14++) {
                        if (!zArr[i14] && (i3 = cs9VarArr[i14].e) > i13) {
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
                    for (int i17 = 0; i17 < cs9VarArr.length; i17++) {
                        if (!zArr[i17]) {
                            cs9 cs9Var5 = cs9VarArr[i17];
                            int i18 = i16 - 1;
                            if (i16 > 0) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            cs9Var5.e = i2 + i15;
                            i16 = i18;
                        }
                    }
                }
            }
            for (cs9 cs9Var6 : cs9VarArr) {
                i7 += cs9Var6.e;
            }
            int F = vs8.F(i9);
            if (F != 1) {
                if (F != 2) {
                    i4 = 0;
                } else {
                    i4 = (i - i7) / 2;
                }
            } else {
                i4 = i - i7;
            }
            for (cs9 cs9Var7 : cs9VarArr) {
                cs9Var7.d = i4;
                i4 += cs9Var7.e + M;
            }
        }
    }

    public final void m0(cs9 cs9Var) {
        cs9 cs9Var2 = this.f0;
        if (cs9Var2 != cs9Var) {
            if (cs9Var2 != null) {
                cs9Var2.m(false);
            }
            this.f0 = cs9Var;
            if (cs9Var != null) {
                cs9Var.m(true);
            }
        }
    }

    public final void n0() {
        ft9 ft9Var = this.a;
        int i = ft9Var.C;
        int i2 = ft9Var.S;
        Rect rect = this.b;
        int max = Math.max(0, ((((i + i2) + ft9Var.T) - (i2 << 1)) - rect.left) - rect.right);
        if (this.e0 != max) {
            l0(max);
        }
    }

    @Override
    public final void r(Canvas canvas) {
        cs9[] cs9VarArr;
        n0();
        for (cs9 cs9Var : this.c0) {
            canvas.save();
            canvas.translate(cs9Var.d, Math.round((J() - cs9Var.c()) / 2.0f));
            cs9Var.a(canvas);
            canvas.restore();
        }
    }
}
