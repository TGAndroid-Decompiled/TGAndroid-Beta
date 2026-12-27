package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class k1a extends i1a {
    public final j1a[] c0;
    public final int d0;
    public int e0;
    public j1a f0;
    public j1a g0;
    public final ln2 h0;

    public k1a(m2a m2aVar, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(m2aVar, rect, i);
        this.e0 = -1;
        this.h0 = new ln2(new zl8(this, (byte) 15));
        this.c0 = new j1a[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            j1a[] j1aVarArr = this.c0;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            j1aVarArr[i2] = new j1a(m2aVar, i, m2aVar.l(pageButton.text, m2a.Q(16, 13)), pageButton, pageButton.type, pageButton.style, erc.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new ay9(this, (byte) 3));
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
        j1a[] j1aVarArr = this.c0;
        if (j1aVarArr.length == 0) {
            c = an.M(this.a.M + 18);
        } else {
            c = j1aVarArr[0].c();
        }
        Rect rect = this.b;
        return an.M(4.333f) + rect.top + c + rect.bottom;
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
        j1a[] j1aVarArr;
        for (j1a j1aVar : this.c0) {
            j1aVar.a.k(this.b0);
        }
    }

    @Override
    public final void W() {
        j1a[] j1aVarArr;
        for (j1a j1aVar : this.c0) {
            j1aVar.a.h(this.b0);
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

    public final j1a j0(float f, float f2) {
        int c;
        int i;
        n0();
        j1a[] j1aVarArr = this.c0;
        if (j1aVarArr.length == 0) {
            c = an.M(this.a.M + 18);
        } else {
            c = j1aVarArr[0].c();
        }
        float J = (J() - c) / 2.0f;
        if (f2 >= J && f2 <= J + c) {
            for (j1a j1aVar : j1aVarArr) {
                if (f >= j1aVar.d && f <= i + j1aVar.e) {
                    return j1aVar;
                }
            }
            return null;
        }
        return null;
    }

    public final int k0() {
        j1a[] j1aVarArr = this.c0;
        int length = j1aVarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * an.M(7.0f);
        for (j1a j1aVar : j1aVarArr) {
            M += j1aVar.h();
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
        j1a[] j1aVarArr = this.c0;
        int length = j1aVarArr.length;
        if (length != 0) {
            int M = an.M(7.0f);
            int i7 = (length - 1) * M;
            int max = Math.max(0, i - i7);
            int i8 = 0;
            for (j1a j1aVar : j1aVarArr) {
                int h = j1aVar.h();
                j1aVar.e = h;
                i8 += h;
            }
            int i9 = this.d0;
            if (i8 > max) {
                int i10 = 0;
                for (j1a j1aVar2 : j1aVarArr) {
                    i10 += j1aVar2.e - j1aVar2.e();
                }
                if (i10 <= 0) {
                    for (j1a j1aVar3 : j1aVarArr) {
                        j1aVar3.e = j1aVar3.e();
                    }
                } else {
                    int min = Math.min(i8 - max, i10);
                    int i11 = 0;
                    int i12 = 0;
                    while (i11 < j1aVarArr.length) {
                        j1a j1aVar4 = j1aVarArr[i11];
                        int e = j1aVar4.e - j1aVar4.e();
                        if (i11 == j1aVarArr.length - 1) {
                            i6 = min - i12;
                            i5 = i11;
                        } else {
                            i5 = i11;
                            i6 = (int) ((min * e) / i10);
                        }
                        int min2 = Math.min(i6, e);
                        j1aVar4.e -= min2;
                        i12 += min2;
                        i11 = i5 + 1;
                    }
                }
            } else if (i9 == 4) {
                boolean[] zArr = new boolean[j1aVarArr.length];
                int length2 = j1aVarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i13 = max / length2;
                    z = false;
                    for (int i14 = 0; i14 < j1aVarArr.length; i14++) {
                        if (!zArr[i14] && (i3 = j1aVarArr[i14].e) > i13) {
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
                    for (int i17 = 0; i17 < j1aVarArr.length; i17++) {
                        if (!zArr[i17]) {
                            j1a j1aVar5 = j1aVarArr[i17];
                            int i18 = i16 - 1;
                            if (i16 > 0) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            j1aVar5.e = i2 + i15;
                            i16 = i18;
                        }
                    }
                }
            }
            for (j1a j1aVar6 : j1aVarArr) {
                i7 += j1aVar6.e;
            }
            int F = g19.F(i9);
            if (F != 1) {
                if (F != 2) {
                    i4 = 0;
                } else {
                    i4 = (i - i7) / 2;
                }
            } else {
                i4 = i - i7;
            }
            for (j1a j1aVar7 : j1aVarArr) {
                j1aVar7.d = i4;
                i4 += j1aVar7.e + M;
            }
        }
    }

    public final void m0(j1a j1aVar) {
        j1a j1aVar2 = this.f0;
        if (j1aVar2 != j1aVar) {
            if (j1aVar2 != null) {
                j1aVar2.m(false);
            }
            this.f0 = j1aVar;
            if (j1aVar != null) {
                j1aVar.m(true);
            }
        }
    }

    public final void n0() {
        m2a m2aVar = this.a;
        int i = m2aVar.C;
        int i2 = m2aVar.S;
        Rect rect = this.b;
        int max = Math.max(0, ((((i + i2) + m2aVar.T) - (i2 << 1)) - rect.left) - rect.right);
        if (this.e0 != max) {
            l0(max);
        }
    }

    @Override
    public final void r(Canvas canvas) {
        j1a[] j1aVarArr;
        n0();
        for (j1a j1aVar : this.c0) {
            canvas.save();
            canvas.translate(j1aVar.d, Math.round((J() - j1aVar.c()) / 2.0f));
            j1aVar.a(canvas);
            canvas.restore();
        }
    }
}
