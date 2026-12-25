package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
public final class q0a extends o0a {
    public final p0a[] c0;
    public final int d0;
    public int e0;
    public p0a f0;
    public p0a g0;
    public final rn2 h0;

    public q0a(s1a s1aVar, Rect rect, int i, TL_iv.pageBlockButtonRow pageblockbuttonrow) {
        super(s1aVar, rect, i);
        this.e0 = -1;
        this.h0 = new rn2(new r29(this, (byte) 9));
        this.c0 = new p0a[pageblockbuttonrow.buttons.size()];
        int size = pageblockbuttonrow.buttons.size();
        for (int i2 = 0; i2 < size; i2++) {
            p0a[] p0aVarArr = this.c0;
            TL_keyboard.PageButton pageButton = pageblockbuttonrow.buttons.get(i2);
            p0aVarArr[i2] = new p0a(s1aVar, i, s1aVar.l(pageButton.text, s1a.Q(16, 13)), pageButton, pageButton.type, pageButton.style, i0c.c(pageButton, TL_keyboard.TL_inlineButtonTypeDisabled.class), false, false, false, false, null, new ov9(this, (byte) 5));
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
        p0a[] p0aVarArr = this.c0;
        if (p0aVarArr.length == 0) {
            c = cn.M(this.a.M + 18);
        } else {
            c = p0aVarArr[0].c();
        }
        Rect rect = this.b;
        return cn.M(4.333f) + rect.top + c + rect.bottom;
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
        p0a[] p0aVarArr;
        for (p0a p0aVar : this.c0) {
            p0aVar.a.k(this.b0);
        }
    }

    @Override
    public final void W() {
        p0a[] p0aVarArr;
        for (p0a p0aVar : this.c0) {
            p0aVar.a.h(this.b0);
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

    public final p0a j0(float f, float f2) {
        int c;
        int i;
        n0();
        p0a[] p0aVarArr = this.c0;
        if (p0aVarArr.length == 0) {
            c = cn.M(this.a.M + 18);
        } else {
            c = p0aVarArr[0].c();
        }
        float J = (J() - c) / 2.0f;
        if (f2 >= J && f2 <= J + c) {
            for (p0a p0aVar : p0aVarArr) {
                if (f >= p0aVar.d && f <= i + p0aVar.e) {
                    return p0aVar;
                }
            }
            return null;
        }
        return null;
    }

    public final int k0() {
        p0a[] p0aVarArr = this.c0;
        int length = p0aVarArr.length;
        if (length == 0) {
            return 0;
        }
        int M = (length - 1) * cn.M(7.0f);
        for (p0a p0aVar : p0aVarArr) {
            M += p0aVar.h();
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
        p0a[] p0aVarArr = this.c0;
        int length = p0aVarArr.length;
        if (length != 0) {
            int M = cn.M(7.0f);
            int i7 = (length - 1) * M;
            int max = Math.max(0, i - i7);
            int i8 = 0;
            for (p0a p0aVar : p0aVarArr) {
                int h = p0aVar.h();
                p0aVar.e = h;
                i8 += h;
            }
            int i9 = this.d0;
            if (i8 > max) {
                int i10 = 0;
                for (p0a p0aVar2 : p0aVarArr) {
                    i10 += p0aVar2.e - p0aVar2.e();
                }
                if (i10 <= 0) {
                    for (p0a p0aVar3 : p0aVarArr) {
                        p0aVar3.e = p0aVar3.e();
                    }
                } else {
                    int min = Math.min(i8 - max, i10);
                    int i11 = 0;
                    int i12 = 0;
                    while (i11 < p0aVarArr.length) {
                        p0a p0aVar4 = p0aVarArr[i11];
                        int e = p0aVar4.e - p0aVar4.e();
                        if (i11 == p0aVarArr.length - 1) {
                            i6 = min - i12;
                            i5 = i11;
                        } else {
                            i5 = i11;
                            i6 = (int) ((min * e) / i10);
                        }
                        int min2 = Math.min(i6, e);
                        p0aVar4.e -= min2;
                        i12 += min2;
                        i11 = i5 + 1;
                    }
                }
            } else if (i9 == 4) {
                boolean[] zArr = new boolean[p0aVarArr.length];
                int length2 = p0aVarArr.length;
                for (boolean z2 = true; z2 && length2 > 0; z2 = z) {
                    int i13 = max / length2;
                    z = false;
                    for (int i14 = 0; i14 < p0aVarArr.length; i14++) {
                        if (!zArr[i14] && (i3 = p0aVarArr[i14].e) > i13) {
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
                    for (int i17 = 0; i17 < p0aVarArr.length; i17++) {
                        if (!zArr[i17]) {
                            p0a p0aVar5 = p0aVarArr[i17];
                            int i18 = i16 - 1;
                            if (i16 > 0) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            p0aVar5.e = i2 + i15;
                            i16 = i18;
                        }
                    }
                }
            }
            for (p0a p0aVar6 : p0aVarArr) {
                i7 += p0aVar6.e;
            }
            int F = k09.F(i9);
            if (F != 1) {
                if (F != 2) {
                    i4 = 0;
                } else {
                    i4 = (i - i7) / 2;
                }
            } else {
                i4 = i - i7;
            }
            for (p0a p0aVar7 : p0aVarArr) {
                p0aVar7.d = i4;
                i4 += p0aVar7.e + M;
            }
        }
    }

    public final void m0(p0a p0aVar) {
        p0a p0aVar2 = this.f0;
        if (p0aVar2 != p0aVar) {
            if (p0aVar2 != null) {
                p0aVar2.m(false);
            }
            this.f0 = p0aVar;
            if (p0aVar != null) {
                p0aVar.m(true);
            }
        }
    }

    public final void n0() {
        s1a s1aVar = this.a;
        int i = s1aVar.C;
        int i2 = s1aVar.S;
        Rect rect = this.b;
        int max = Math.max(0, ((((i + i2) + s1aVar.T) - (i2 << 1)) - rect.left) - rect.right);
        if (this.e0 != max) {
            l0(max);
        }
    }

    @Override
    public final void r(Canvas canvas) {
        p0a[] p0aVarArr;
        n0();
        for (p0a p0aVar : this.c0) {
            canvas.save();
            canvas.translate(p0aVar.d, Math.round((J() - p0aVar.c()) / 2.0f));
            p0aVar.a(canvas);
            canvas.restore();
        }
    }
}
