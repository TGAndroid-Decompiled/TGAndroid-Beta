package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class a0a extends yz9 {
    public final zz9[] c0;
    public final int d0;
    public int e0;
    public zz9 f0;
    public zz9 g0;
    public final qm2 h0;

    public a0a(d1a d1aVar, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(d1aVar, rect, i);
        this.e0 = -1;
        this.h0 = new qm2(new d99(this, (byte) 7));
        this.c0 = new zz9[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            zz9[] zz9VarArr = this.c0;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            zz9VarArr[i2] = new zz9(d1aVar, i, d1aVar.l(pageButton.text, d1a.Q(16, 13)), pageButton, pageButton.type, pageButton.style, nzb.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new bb9(this, (byte) 28));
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
        zz9[] zz9VarArr = this.c0;
        if (zz9VarArr.length == 0) {
            c = cm.M(this.a.M + 18);
        } else {
            c = zz9VarArr[0].c();
        }
        Rect rect = this.b;
        return cm.M(4.333f) + rect.top + c + rect.bottom;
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
        zz9[] zz9VarArr;
        for (zz9 zz9Var : this.c0) {
            zz9Var.a.k(this.b0);
        }
    }

    @Override
    public final void W() {
        zz9[] zz9VarArr;
        for (zz9 zz9Var : this.c0) {
            zz9Var.a.h(this.b0);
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

    public final zz9 j0(float f, float f2) {
        int c;
        int i;
        n0();
        zz9[] zz9VarArr = this.c0;
        if (zz9VarArr.length == 0) {
            c = cm.M(this.a.M + 18);
        } else {
            c = zz9VarArr[0].c();
        }
        float J = (J() - c) / 2.0f;
        if (f2 >= J && f2 <= J + c) {
            for (zz9 zz9Var : zz9VarArr) {
                if (f >= zz9Var.d && f <= i + zz9Var.e) {
                    return zz9Var;
                }
            }
            return null;
        }
        return null;
    }

    public final int k0() {
        zz9[] zz9VarArr = this.c0;
        int length = zz9VarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * cm.M(7.0f);
        for (zz9 zz9Var : zz9VarArr) {
            M += zz9Var.h();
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
        zz9[] zz9VarArr = this.c0;
        int length = zz9VarArr.length;
        if (length != 0) {
            int M = cm.M(7.0f);
            int i7 = (length - 1) * M;
            int max = Math.max(0, i - i7);
            int i8 = 0;
            for (zz9 zz9Var : zz9VarArr) {
                int h = zz9Var.h();
                zz9Var.e = h;
                i8 += h;
            }
            int i9 = this.d0;
            if (i8 > max) {
                int i10 = 0;
                for (zz9 zz9Var2 : zz9VarArr) {
                    i10 += zz9Var2.e - zz9Var2.e();
                }
                if (i10 <= 0) {
                    for (zz9 zz9Var3 : zz9VarArr) {
                        zz9Var3.e = zz9Var3.e();
                    }
                } else {
                    int min = Math.min(i8 - max, i10);
                    int i11 = 0;
                    int i12 = 0;
                    while (i11 < zz9VarArr.length) {
                        zz9 zz9Var4 = zz9VarArr[i11];
                        int e = zz9Var4.e - zz9Var4.e();
                        if (i11 == zz9VarArr.length - 1) {
                            i6 = min - i12;
                            i5 = i11;
                        } else {
                            i5 = i11;
                            i6 = (int) ((min * e) / i10);
                        }
                        int min2 = Math.min(i6, e);
                        zz9Var4.e -= min2;
                        i12 += min2;
                        i11 = i5 + 1;
                    }
                }
            } else if (i9 == 4) {
                boolean[] zArr = new boolean[zz9VarArr.length];
                int length2 = zz9VarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i13 = max / length2;
                    z = false;
                    for (int i14 = 0; i14 < zz9VarArr.length; i14++) {
                        if (!zArr[i14] && (i3 = zz9VarArr[i14].e) > i13) {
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
                    for (int i17 = 0; i17 < zz9VarArr.length; i17++) {
                        if (!zArr[i17]) {
                            zz9 zz9Var5 = zz9VarArr[i17];
                            int i18 = i16 - 1;
                            if (i16 > 0) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            zz9Var5.e = i2 + i15;
                            i16 = i18;
                        }
                    }
                }
            }
            for (zz9 zz9Var6 : zz9VarArr) {
                i7 += zz9Var6.e;
            }
            int F = wz8.F(i9);
            if (F != 1) {
                if (F != 2) {
                    i4 = 0;
                } else {
                    i4 = (i - i7) / 2;
                }
            } else {
                i4 = i - i7;
            }
            for (zz9 zz9Var7 : zz9VarArr) {
                zz9Var7.d = i4;
                i4 += zz9Var7.e + M;
            }
        }
    }

    public final void m0(zz9 zz9Var) {
        zz9 zz9Var2 = this.f0;
        if (zz9Var2 != zz9Var) {
            if (zz9Var2 != null) {
                zz9Var2.m(false);
            }
            this.f0 = zz9Var;
            if (zz9Var != null) {
                zz9Var.m(true);
            }
        }
    }

    public final void n0() {
        d1a d1aVar = this.a;
        int i = d1aVar.C;
        int i2 = d1aVar.S;
        Rect rect = this.b;
        int max = Math.max(0, ((((i + i2) + d1aVar.T) - (i2 << 1)) - rect.left) - rect.right);
        if (this.e0 != max) {
            l0(max);
        }
    }

    @Override
    public final void r(Canvas canvas) {
        zz9[] zz9VarArr;
        n0();
        for (zz9 zz9Var : this.c0) {
            canvas.save();
            canvas.translate(zz9Var.d, Math.round((J() - zz9Var.c()) / 2.0f));
            zz9Var.a(canvas);
            canvas.restore();
        }
    }
}
