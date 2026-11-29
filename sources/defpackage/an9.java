package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_iv;
public final class an9 extends vm9 {
    public static Paint c0;
    public final boolean X;
    public final ArrayList Y;
    public final int[] Z;
    public final int a0;
    public pm9 b0;

    public an9(zn9 zn9Var, Rect rect, int i, TL_iv.pageBlockCollage pageblockcollage, boolean z) {
        super(zn9Var, rect, i);
        float f;
        int i2;
        float f2;
        int round;
        float f3;
        int round2;
        int i3;
        pm9 pm9Var;
        this.Y = new ArrayList();
        this.X = z;
        int i4 = 0;
        for (int i5 = 0; i5 < pageblockcollage.items.size(); i5++) {
            TL_iv.PageBlock pageBlock = pageblockcollage.items.get(i5);
            if (pageBlock instanceof TL_iv.pageBlockPhoto) {
                pm9Var = new pm9(zn9Var, (TL_iv.pageBlockPhoto) pageBlock);
            } else if (pageBlock instanceof TL_iv.pageBlockVideo) {
                pm9Var = new pm9(zn9Var, (TL_iv.pageBlockVideo) pageBlock);
            } else {
                pm9Var = null;
            }
            if (pm9Var != null) {
                this.Y.add(pm9Var);
            }
        }
        int i6 = this.c;
        ArrayList arrayList = this.Y;
        this.Z = new int[arrayList.size()];
        if (arrayList.isEmpty()) {
            this.a0 = 0;
            return;
        }
        int i7 = 1;
        if (arrayList.size() == 1) {
            pm9 pm9Var2 = (pm9) arrayList.get(0);
            float f4 = pm9Var2.F;
            f4 = f4 <= 0.0f ? 1.0f : f4;
            int i8 = (int) (i6 / f4);
            Point point = hm.q;
            int max = (int) (Math.max(point.x, point.y) * 0.55f);
            if (i8 > max) {
                i6 = (int) (max * f4);
                i8 = max;
            }
            pm9Var2.m(0, 0, i6, i8);
            this.Z[0] = 15;
            this.a0 = i8;
            return;
        }
        float[] fArr = new float[arrayList.size()];
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            fArr[i9] = ((pm9) arrayList.get(i9)).F;
        }
        k67[] e = zn9.e(fArr);
        int i10 = 0;
        for (k67 k67Var : e) {
            i10 = Math.max(i10, (int) k67Var.d);
        }
        int i11 = i10 + 1;
        float[] fArr2 = new float[i11];
        for (k67 k67Var2 : e) {
            byte b = k67Var2.c;
            if (b == k67Var2.d) {
                fArr2[b] = Math.max(fArr2[b], k67Var2.f);
            }
        }
        int length = e.length;
        int i12 = 0;
        while (i12 < length) {
            k67 k67Var3 = e[i12];
            int i13 = k67Var3.c;
            byte b2 = k67Var3.d;
            if (i13 != b2) {
                int i14 = (b2 - i13) + i7;
                float[] fArr3 = k67Var3.m;
                if (fArr3 != null && fArr3.length == i14) {
                    int i15 = 0;
                    while (i15 < i14) {
                        int i16 = k67Var3.c + i15;
                        fArr2[i16] = Math.max(fArr2[i16], k67Var3.m[i15]);
                        i15++;
                        i7 = i7;
                    }
                } else {
                    i3 = i7;
                    float f5 = k67Var3.f / i14;
                    while (i13 <= k67Var3.d) {
                        fArr2[i13] = Math.max(fArr2[i13], f5);
                        i13++;
                    }
                    i12++;
                    i7 = i3;
                }
            }
            i3 = i7;
            i12++;
            i7 = i3;
        }
        Point point2 = hm.q;
        float max2 = Math.max(point2.x, point2.y) * 0.5f;
        int[] iArr = new int[i10 + 2];
        float f6 = 0.0f;
        for (int i17 = 0; i17 <= i10; i17++) {
            iArr[i17] = Math.round(f6 * max2);
            f6 += fArr2[i17];
        }
        iArr[i11] = Math.round(f6 * max2);
        if (this.a.C()) {
            f = 3.0f;
        } else {
            f = 2.0f;
        }
        int L = hm.L(f);
        int i18 = 0;
        while (i18 < e.length) {
            k67 k67Var4 = e[i18];
            int i19 = iArr[k67Var4.c];
            int i20 = iArr[k67Var4.d + 1] - i19;
            float f7 = 1000.0f;
            if (k67Var4.j > 0) {
                round = Math.round((i2 * i6) / 1000.0f);
                f2 = 1000.0f;
            } else {
                int i21 = i4;
                int i22 = i21;
                while (i21 < e.length) {
                    if (i21 == i18) {
                        f3 = f7;
                    } else {
                        k67 k67Var5 = e[i21];
                        f3 = f7;
                        byte b3 = k67Var5.c;
                        byte b4 = k67Var4.c;
                        if (b3 <= b4 && k67Var5.d >= b4 && k67Var5.a < k67Var4.a) {
                            i22 += k67Var5.e;
                        }
                    }
                    i21++;
                    f7 = f3;
                }
                f2 = f7;
                round = Math.round((i22 * i6) / f2);
            }
            if ((k67Var4.l & 2) != 0) {
                round2 = i6 - round;
            } else {
                round2 = Math.round((k67Var4.e * i6) / f2) - L;
            }
            if ((k67Var4.l & 8) == 0) {
                i20 -= L;
            }
            ((pm9) arrayList.get(i18)).m(round, i19, Math.max(0, round2), Math.max(0, i20));
            this.Z[i18] = k67Var4.l;
            i18++;
            i4 = 0;
        }
        this.a0 = iArr[i11];
    }

    @Override
    public final int B() {
        return this.Y.size();
    }

    @Override
    public final CharSequence D(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.Y;
            if (i < arrayList.size()) {
                return ((pm9) arrayList.get(i)).f();
            }
            return null;
        }
        return null;
    }

    @Override
    public final int H() {
        return this.a0;
    }

    @Override
    public final int I() {
        return J();
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return rect.left + this.c + rect.right;
    }

    @Override
    public final void S() {
        ArrayList arrayList = this.Y;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            pm9 pm9Var = (pm9) obj;
            View view = this.W;
            pm9Var.T = view;
            ImageReceiver imageReceiver = pm9Var.c;
            imageReceiver.p0(view);
            imageReceiver.I();
            ImageReceiver imageReceiver2 = pm9Var.d;
            imageReceiver2.p0(view);
            imageReceiver2.I();
            pm9Var.d(view);
            pm9Var.n(view, false);
        }
    }

    @Override
    public final boolean T(int i, View view) {
        if (i >= 0) {
            ArrayList arrayList = this.Y;
            if (i < arrayList.size()) {
                return ((pm9) arrayList.get(i)).j(view);
            }
            return false;
        }
        return false;
    }

    @Override
    public final void U() {
        ArrayList arrayList = this.Y;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            pm9 pm9Var = (pm9) obj;
            pm9Var.c.K();
            pm9Var.d.K();
            pm9Var.e = null;
            sr3.q(pm9Var.a.a).v(pm9Var);
        }
    }

    @Override
    public final void V(Canvas canvas) {
        int i;
        int i2;
        float f;
        int i3;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        float f2;
        int L;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        an9 an9Var = this;
        boolean z5 = true;
        if (c0 == null) {
            Paint paint = new Paint(1);
            c0 = paint;
            paint.setColor(251658240);
        }
        boolean Q = an9Var.Q();
        int L2 = hm.L(2.0f);
        zn9 zn9Var = an9Var.a;
        if (!Q && !zn9Var.C()) {
            i = zn9Var.S - L2;
        } else {
            i = 0;
        }
        if (!Q && !zn9Var.C()) {
            i2 = zn9Var.T - L2;
        } else {
            i2 = 0;
        }
        int i11 = an9Var.c;
        if (i11 > 0 && (i > 0 || i2 > 0)) {
            f = ((i11 + i) + i2) / i11;
        } else {
            f = 1.0f;
        }
        int i12 = 0;
        while (true) {
            ArrayList arrayList = an9Var.Y;
            if (i12 < arrayList.size()) {
                pm9 pm9Var = (pm9) arrayList.get(i12);
                int i13 = pm9Var.G;
                ImageReceiver imageReceiver = pm9Var.c;
                int round = Math.round(i13 * f) - i;
                int round2 = Math.round(pm9Var.I * f);
                int[] iArr = an9Var.Z;
                if (iArr != null && i12 < iArr.length) {
                    i3 = iArr[i12];
                } else {
                    i3 = 0;
                }
                if ((i3 & 4) != 0) {
                    z = z5;
                } else {
                    z = false;
                }
                if ((i3 & 8) != 0) {
                    z2 = z5;
                } else {
                    z2 = false;
                }
                if ((i3 & 1) != 0) {
                    z3 = z5;
                } else {
                    z3 = false;
                }
                if ((i3 & 2) != 0) {
                    z4 = z5;
                } else {
                    z4 = false;
                }
                if (Q) {
                    int L3 = hm.L(8.0f);
                    if (z && z3) {
                        i7 = L3;
                    } else {
                        i7 = 0;
                    }
                    if (z && z4) {
                        i8 = L3;
                    } else {
                        i8 = 0;
                    }
                    if (z2 && z4) {
                        i9 = L3;
                    } else {
                        i9 = 0;
                    }
                    if (z2 && z3) {
                        i10 = L3;
                    } else {
                        i10 = 0;
                    }
                    imageReceiver.r0(i7, i8, i9, i10);
                    f2 = 1.0f;
                } else {
                    int i14 = rha.U0;
                    f2 = 1.0f;
                    if (i14 > 2) {
                        L = hm.L(i14 - 2);
                    } else {
                        L = hm.L(i14);
                    }
                    int min = Math.min(hm.L(3.0f), L);
                    if (zn9Var.C()) {
                        imageReceiver.q0(hm.L(12.0f));
                    } else {
                        boolean z6 = an9Var.X;
                        if (z && z3) {
                            if (z6 && !zn9Var.A() && (zn9Var.D() || !zn9Var.F())) {
                                i4 = L;
                            } else {
                                i4 = min;
                            }
                        } else {
                            i4 = 0;
                        }
                        if (z && z4) {
                            if (!z6 || zn9Var.A() || (zn9Var.D() && zn9Var.F())) {
                                L = min;
                            }
                        } else {
                            L = 0;
                        }
                        if (z2 && z4) {
                            i5 = min;
                        } else {
                            i5 = 0;
                        }
                        imageReceiver.r0(i4, L, i5, (z2 && z3) ? 0 : 0);
                    }
                }
                float f3 = round;
                imageReceiver.i0(f3, pm9Var.H, round2, pm9Var.J);
                if (!imageReceiver.B() || imageReceiver.i1 != f2) {
                    canvas.drawRect(f3, pm9Var.H, round + round2, i6 + pm9Var.J, c0);
                }
                pm9Var.c(canvas);
                i12++;
                z5 = true;
                an9Var = this;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean X(MotionEvent motionEvent) {
        ArrayList arrayList = this.Y;
        int actionMasked = motionEvent.getActionMasked();
        Rect rect = this.b;
        motionEvent.offsetLocation(-rect.left, -rect.top);
        try {
            if (actionMasked == 0) {
                this.b0 = null;
                for (int i = 0; i < arrayList.size(); i++) {
                    pm9 pm9Var = (pm9) arrayList.get(i);
                    if (pm9Var.g(motionEvent.getX(), motionEvent.getY()) && pm9Var.k(this.W, motionEvent)) {
                        this.b0 = pm9Var;
                        return true;
                    }
                }
            } else {
                pm9 pm9Var2 = this.b0;
                if (pm9Var2 != null) {
                    boolean k = pm9Var2.k(this.W, motionEvent);
                    if (actionMasked == 1 || actionMasked == 3) {
                        this.b0 = null;
                    }
                    return k;
                }
            }
            return false;
        } finally {
            motionEvent.offsetLocation(rect.left, rect.top);
        }
    }

    @Override
    public final void z(int i, Rect rect) {
        if (i >= 0) {
            ArrayList arrayList = this.Y;
            if (i < arrayList.size()) {
                pm9 pm9Var = (pm9) arrayList.get(i);
                Rect rect2 = this.b;
                int i2 = rect2.left + pm9Var.G;
                int i3 = ((int) this.N) + rect2.top + pm9Var.H;
                rect.set(i2, i3, pm9Var.I + i2, pm9Var.J + i3);
            }
        }
    }
}
