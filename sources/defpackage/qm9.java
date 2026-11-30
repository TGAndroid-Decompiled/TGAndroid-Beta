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
public final class qm9 extends lm9 {
    public static Paint c0;
    public final boolean X;
    public final ArrayList Y;
    public final int[] Z;
    public final int a0;
    public fm9 b0;

    public qm9(pn9 pn9Var, Rect rect, int i, TL_iv.pageBlockCollage pageblockcollage, boolean z) {
        super(pn9Var, rect, i);
        float f;
        int i2;
        float f2;
        int round;
        float f3;
        int round2;
        int i3;
        fm9 fm9Var;
        this.Y = new ArrayList();
        this.X = z;
        int i4 = 0;
        for (int i5 = 0; i5 < pageblockcollage.items.size(); i5++) {
            TL_iv.PageBlock pageBlock = pageblockcollage.items.get(i5);
            if (pageBlock instanceof TL_iv.pageBlockPhoto) {
                fm9Var = new fm9(pn9Var, (TL_iv.pageBlockPhoto) pageBlock);
            } else if (pageBlock instanceof TL_iv.pageBlockVideo) {
                fm9Var = new fm9(pn9Var, (TL_iv.pageBlockVideo) pageBlock);
            } else {
                fm9Var = null;
            }
            if (fm9Var != null) {
                this.Y.add(fm9Var);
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
            fm9 fm9Var2 = (fm9) arrayList.get(0);
            float f4 = fm9Var2.F;
            f4 = f4 <= 0.0f ? 1.0f : f4;
            int i8 = (int) (i6 / f4);
            Point point = gl.q;
            int max = (int) (Math.max(point.x, point.y) * 0.55f);
            if (i8 > max) {
                i6 = (int) (max * f4);
                i8 = max;
            }
            fm9Var2.m(0, 0, i6, i8);
            this.Z[0] = 15;
            this.a0 = i8;
            return;
        }
        float[] fArr = new float[arrayList.size()];
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            fArr[i9] = ((fm9) arrayList.get(i9)).F;
        }
        q57[] e = pn9.e(fArr);
        int i10 = 0;
        for (q57 q57Var : e) {
            i10 = Math.max(i10, (int) q57Var.d);
        }
        int i11 = i10 + 1;
        float[] fArr2 = new float[i11];
        for (q57 q57Var2 : e) {
            byte b = q57Var2.c;
            if (b == q57Var2.d) {
                fArr2[b] = Math.max(fArr2[b], q57Var2.f);
            }
        }
        int length = e.length;
        int i12 = 0;
        while (i12 < length) {
            q57 q57Var3 = e[i12];
            int i13 = q57Var3.c;
            byte b2 = q57Var3.d;
            if (i13 != b2) {
                int i14 = (b2 - i13) + i7;
                float[] fArr3 = q57Var3.m;
                if (fArr3 != null && fArr3.length == i14) {
                    int i15 = 0;
                    while (i15 < i14) {
                        int i16 = q57Var3.c + i15;
                        fArr2[i16] = Math.max(fArr2[i16], q57Var3.m[i15]);
                        i15++;
                        i7 = i7;
                    }
                } else {
                    i3 = i7;
                    float f5 = q57Var3.f / i14;
                    while (i13 <= q57Var3.d) {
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
        Point point2 = gl.q;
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
        int M = gl.M(f);
        int i18 = 0;
        while (i18 < e.length) {
            q57 q57Var4 = e[i18];
            int i19 = iArr[q57Var4.c];
            int i20 = iArr[q57Var4.d + 1] - i19;
            float f7 = 1000.0f;
            if (q57Var4.j > 0) {
                round = Math.round((i2 * i6) / 1000.0f);
                f2 = 1000.0f;
            } else {
                int i21 = i4;
                int i22 = i21;
                while (i21 < e.length) {
                    if (i21 == i18) {
                        f3 = f7;
                    } else {
                        q57 q57Var5 = e[i21];
                        f3 = f7;
                        byte b3 = q57Var5.c;
                        byte b4 = q57Var4.c;
                        if (b3 <= b4 && q57Var5.d >= b4 && q57Var5.a < q57Var4.a) {
                            i22 += q57Var5.e;
                        }
                    }
                    i21++;
                    f7 = f3;
                }
                f2 = f7;
                round = Math.round((i22 * i6) / f2);
            }
            if ((q57Var4.l & 2) != 0) {
                round2 = i6 - round;
            } else {
                round2 = Math.round((q57Var4.e * i6) / f2) - M;
            }
            if ((q57Var4.l & 8) == 0) {
                i20 -= M;
            }
            ((fm9) arrayList.get(i18)).m(round, i19, Math.max(0, round2), Math.max(0, i20));
            this.Z[i18] = q57Var4.l;
            i18++;
            i4 = 0;
        }
        this.a0 = iArr[i11];
    }

    @Override
    public final int A() {
        return this.Y.size();
    }

    @Override
    public final CharSequence D(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.Y;
            if (i < arrayList.size()) {
                return ((fm9) arrayList.get(i)).f();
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
            fm9 fm9Var = (fm9) obj;
            View view = this.W;
            fm9Var.T = view;
            ImageReceiver imageReceiver = fm9Var.c;
            imageReceiver.p0(view);
            imageReceiver.I();
            ImageReceiver imageReceiver2 = fm9Var.d;
            imageReceiver2.p0(view);
            imageReceiver2.I();
            fm9Var.d(view);
            fm9Var.n(view, false);
        }
    }

    @Override
    public final boolean T(int i, View view) {
        if (i >= 0) {
            ArrayList arrayList = this.Y;
            if (i < arrayList.size()) {
                return ((fm9) arrayList.get(i)).j(view);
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
            fm9 fm9Var = (fm9) obj;
            fm9Var.c.K();
            fm9Var.d.K();
            fm9Var.e = null;
            vq3.q(fm9Var.a.a).v(fm9Var);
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
        int M;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        qm9 qm9Var = this;
        boolean z5 = true;
        if (c0 == null) {
            Paint paint = new Paint(1);
            c0 = paint;
            paint.setColor(251658240);
        }
        boolean Q = qm9Var.Q();
        int M2 = gl.M(2.0f);
        pn9 pn9Var = qm9Var.a;
        if (!Q && !pn9Var.C()) {
            i = pn9Var.S - M2;
        } else {
            i = 0;
        }
        if (!Q && !pn9Var.C()) {
            i2 = pn9Var.T - M2;
        } else {
            i2 = 0;
        }
        int i11 = qm9Var.c;
        if (i11 > 0 && (i > 0 || i2 > 0)) {
            f = ((i11 + i) + i2) / i11;
        } else {
            f = 1.0f;
        }
        int i12 = 0;
        while (true) {
            ArrayList arrayList = qm9Var.Y;
            if (i12 < arrayList.size()) {
                fm9 fm9Var = (fm9) arrayList.get(i12);
                int i13 = fm9Var.G;
                ImageReceiver imageReceiver = fm9Var.c;
                int round = Math.round(i13 * f) - i;
                int round2 = Math.round(fm9Var.I * f);
                int[] iArr = qm9Var.Z;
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
                    int M3 = gl.M(8.0f);
                    if (z && z3) {
                        i7 = M3;
                    } else {
                        i7 = 0;
                    }
                    if (z && z4) {
                        i8 = M3;
                    } else {
                        i8 = 0;
                    }
                    if (z2 && z4) {
                        i9 = M3;
                    } else {
                        i9 = 0;
                    }
                    if (z2 && z3) {
                        i10 = M3;
                    } else {
                        i10 = 0;
                    }
                    imageReceiver.r0(i7, i8, i9, i10);
                    f2 = 1.0f;
                } else {
                    int i14 = kha.U0;
                    f2 = 1.0f;
                    if (i14 > 2) {
                        M = gl.M(i14 - 2);
                    } else {
                        M = gl.M(i14);
                    }
                    int min = Math.min(gl.M(3.0f), M);
                    if (pn9Var.C()) {
                        imageReceiver.q0(gl.M(12.0f));
                    } else {
                        boolean z6 = qm9Var.X;
                        if (z && z3) {
                            if (z6 && !pn9Var.A() && (pn9Var.D() || !pn9Var.F())) {
                                i4 = M;
                            } else {
                                i4 = min;
                            }
                        } else {
                            i4 = 0;
                        }
                        if (z && z4) {
                            if (!z6 || pn9Var.A() || (pn9Var.D() && pn9Var.F())) {
                                M = min;
                            }
                        } else {
                            M = 0;
                        }
                        if (z2 && z4) {
                            i5 = min;
                        } else {
                            i5 = 0;
                        }
                        imageReceiver.r0(i4, M, i5, (z2 && z3) ? 0 : 0);
                    }
                }
                float f3 = round;
                imageReceiver.i0(f3, fm9Var.H, round2, fm9Var.J);
                if (!imageReceiver.B() || imageReceiver.i1 != f2) {
                    canvas.drawRect(f3, fm9Var.H, round + round2, i6 + fm9Var.J, c0);
                }
                fm9Var.c(canvas);
                i12++;
                z5 = true;
                qm9Var = this;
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
                    fm9 fm9Var = (fm9) arrayList.get(i);
                    if (fm9Var.g(motionEvent.getX(), motionEvent.getY()) && fm9Var.k(this.W, motionEvent)) {
                        this.b0 = fm9Var;
                        return true;
                    }
                }
            } else {
                fm9 fm9Var2 = this.b0;
                if (fm9Var2 != null) {
                    boolean k = fm9Var2.k(this.W, motionEvent);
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
                fm9 fm9Var = (fm9) arrayList.get(i);
                Rect rect2 = this.b;
                int i2 = rect2.left + fm9Var.G;
                int i3 = ((int) this.N) + rect2.top + fm9Var.H;
                rect.set(i2, i3, fm9Var.I + i2, fm9Var.J + i3);
            }
        }
    }
}
