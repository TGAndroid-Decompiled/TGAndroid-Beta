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
public final class vr9 extends qr9 {
    public static Paint e0;
    public final boolean Z;
    public final ArrayList a0;
    public final int[] b0;
    public final int c0;
    public kr9 d0;

    public vr9(us9 us9Var, Rect rect, int i, TL_iv.pageBlockCollage pageblockcollage, boolean z) {
        super(us9Var, rect, i);
        float f;
        int i2;
        float f2;
        int round;
        float f3;
        int round2;
        int i3;
        kr9 kr9Var;
        this.a0 = new ArrayList();
        this.Z = z;
        int i4 = 0;
        for (int i5 = 0; i5 < pageblockcollage.items.size(); i5++) {
            TL_iv.PageBlock pageBlock = pageblockcollage.items.get(i5);
            if (pageBlock instanceof TL_iv.pageBlockPhoto) {
                kr9Var = new kr9(us9Var, (TL_iv.pageBlockPhoto) pageBlock);
            } else if (pageBlock instanceof TL_iv.pageBlockVideo) {
                kr9Var = new kr9(us9Var, (TL_iv.pageBlockVideo) pageBlock);
            } else {
                kr9Var = null;
            }
            if (kr9Var != null) {
                this.a0.add(kr9Var);
            }
        }
        int i6 = this.c;
        ArrayList arrayList = this.a0;
        this.b0 = new int[arrayList.size()];
        if (arrayList.isEmpty()) {
            this.c0 = 0;
            return;
        }
        int i7 = 1;
        if (arrayList.size() == 1) {
            kr9 kr9Var2 = (kr9) arrayList.get(0);
            float f4 = kr9Var2.F;
            f4 = f4 <= 0.0f ? 1.0f : f4;
            int i8 = (int) (i6 / f4);
            Point point = am.q;
            int max = (int) (Math.max(point.x, point.y) * 0.55f);
            if (i8 > max) {
                i6 = (int) (max * f4);
                i8 = max;
            }
            kr9Var2.l(0, 0, i6, i8);
            this.b0[0] = 15;
            this.c0 = i8;
            return;
        }
        float[] fArr = new float[arrayList.size()];
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            fArr[i9] = ((kr9) arrayList.get(i9)).F;
        }
        u97[] e = us9.e(fArr);
        int i10 = 0;
        for (u97 u97Var : e) {
            i10 = Math.max(i10, (int) u97Var.d);
        }
        int i11 = i10 + 1;
        float[] fArr2 = new float[i11];
        for (u97 u97Var2 : e) {
            byte b = u97Var2.c;
            if (b == u97Var2.d) {
                fArr2[b] = Math.max(fArr2[b], u97Var2.f);
            }
        }
        int length = e.length;
        int i12 = 0;
        while (i12 < length) {
            u97 u97Var3 = e[i12];
            int i13 = u97Var3.c;
            byte b2 = u97Var3.d;
            if (i13 != b2) {
                int i14 = (b2 - i13) + i7;
                float[] fArr3 = u97Var3.m;
                if (fArr3 != null && fArr3.length == i14) {
                    int i15 = 0;
                    while (i15 < i14) {
                        int i16 = u97Var3.c + i15;
                        fArr2[i16] = Math.max(fArr2[i16], u97Var3.m[i15]);
                        i15++;
                        i7 = i7;
                    }
                } else {
                    i3 = i7;
                    float f5 = u97Var3.f / i14;
                    while (i13 <= u97Var3.d) {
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
        Point point2 = am.q;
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
        int M = am.M(f);
        int i18 = 0;
        while (i18 < e.length) {
            u97 u97Var4 = e[i18];
            int i19 = iArr[u97Var4.c];
            int i20 = iArr[u97Var4.d + 1] - i19;
            float f7 = 1000.0f;
            if (u97Var4.j > 0) {
                round = Math.round((i2 * i6) / 1000.0f);
                f2 = 1000.0f;
            } else {
                int i21 = i4;
                int i22 = i21;
                while (i21 < e.length) {
                    if (i21 == i18) {
                        f3 = f7;
                    } else {
                        u97 u97Var5 = e[i21];
                        f3 = f7;
                        byte b3 = u97Var5.c;
                        byte b4 = u97Var4.c;
                        if (b3 <= b4 && u97Var5.d >= b4 && u97Var5.a < u97Var4.a) {
                            i22 += u97Var5.e;
                        }
                    }
                    i21++;
                    f7 = f3;
                }
                f2 = f7;
                round = Math.round((i22 * i6) / f2);
            }
            if ((u97Var4.l & 2) != 0) {
                round2 = i6 - round;
            } else {
                round2 = Math.round((u97Var4.e * i6) / f2) - M;
            }
            if ((u97Var4.l & 8) == 0) {
                i20 -= M;
            }
            ((kr9) arrayList.get(i18)).l(round, i19, Math.max(0, round2), Math.max(0, i20));
            this.b0[i18] = u97Var4.l;
            i18++;
            i4 = 0;
        }
        this.c0 = iArr[i11];
    }

    @Override
    public final void B(int i, Rect rect) {
        if (i >= 0) {
            ArrayList arrayList = this.a0;
            if (i < arrayList.size()) {
                kr9 kr9Var = (kr9) arrayList.get(i);
                Rect rect2 = this.b;
                int i2 = rect2.left + kr9Var.G;
                int i3 = ((int) this.P) + rect2.top + kr9Var.H;
                rect.set(i2, i3, kr9Var.I + i2, kr9Var.J + i3);
            }
        }
    }

    @Override
    public final int D() {
        return this.a0.size();
    }

    @Override
    public final CharSequence F(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.a0;
            if (i < arrayList.size()) {
                return ((kr9) arrayList.get(i)).f();
            }
            return null;
        }
        return null;
    }

    @Override
    public final int J() {
        return this.c0;
    }

    @Override
    public final int K() {
        return L();
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        return rect.left + this.c + rect.right;
    }

    @Override
    public final void U() {
        ArrayList arrayList = this.a0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            kr9 kr9Var = (kr9) obj;
            View view = this.Y;
            kr9Var.T = view;
            ImageReceiver imageReceiver = kr9Var.c;
            imageReceiver.p0(view);
            imageReceiver.I();
            ImageReceiver imageReceiver2 = kr9Var.d;
            imageReceiver2.p0(view);
            imageReceiver2.I();
            kr9Var.d(view);
            kr9Var.n(view, false);
        }
    }

    @Override
    public final boolean V(int i, View view) {
        if (i >= 0) {
            ArrayList arrayList = this.a0;
            if (i < arrayList.size()) {
                return ((kr9) arrayList.get(i)).j(view);
            }
            return false;
        }
        return false;
    }

    @Override
    public final void W() {
        ArrayList arrayList = this.a0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            kr9 kr9Var = (kr9) obj;
            kr9Var.c.K();
            kr9Var.d.K();
            kr9Var.e = null;
            us3.q(kr9Var.a.a).v(kr9Var);
        }
    }

    @Override
    public final void X(Canvas canvas) {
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
        vr9 vr9Var = this;
        boolean z5 = true;
        if (e0 == null) {
            Paint paint = new Paint(1);
            e0 = paint;
            paint.setColor(251658240);
        }
        boolean S = vr9Var.S();
        int M2 = am.M(2.0f);
        us9 us9Var = vr9Var.a;
        if (!S && !us9Var.C()) {
            i = us9Var.S - M2;
        } else {
            i = 0;
        }
        if (!S && !us9Var.C()) {
            i2 = us9Var.T - M2;
        } else {
            i2 = 0;
        }
        int i11 = vr9Var.c;
        if (i11 > 0 && (i > 0 || i2 > 0)) {
            f = ((i11 + i) + i2) / i11;
        } else {
            f = 1.0f;
        }
        int i12 = 0;
        while (true) {
            ArrayList arrayList = vr9Var.a0;
            if (i12 < arrayList.size()) {
                kr9 kr9Var = (kr9) arrayList.get(i12);
                int i13 = kr9Var.G;
                ImageReceiver imageReceiver = kr9Var.c;
                int round = Math.round(i13 * f) - i;
                int round2 = Math.round(kr9Var.I * f);
                int[] iArr = vr9Var.b0;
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
                if (S) {
                    int M3 = am.M(8.0f);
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
                    int i14 = uma.T0;
                    f2 = 1.0f;
                    if (i14 > 2) {
                        M = am.M(i14 - 2);
                    } else {
                        M = am.M(i14);
                    }
                    int min = Math.min(am.M(3.0f), M);
                    if (us9Var.C()) {
                        imageReceiver.q0(am.M(12.0f));
                    } else {
                        boolean z6 = vr9Var.Z;
                        if (z && z3) {
                            if (z6 && !us9Var.A() && (us9Var.D() || !us9Var.F())) {
                                i4 = M;
                            } else {
                                i4 = min;
                            }
                        } else {
                            i4 = 0;
                        }
                        if (z && z4) {
                            if (!z6 || us9Var.A() || (us9Var.D() && us9Var.F())) {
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
                imageReceiver.i0(f3, kr9Var.H, round2, kr9Var.J);
                if (!imageReceiver.B() || imageReceiver.i1 != f2) {
                    canvas.drawRect(f3, kr9Var.H, round + round2, i6 + kr9Var.J, e0);
                }
                kr9Var.c(canvas);
                i12++;
                z5 = true;
                vr9Var = this;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        ArrayList arrayList = this.a0;
        int actionMasked = motionEvent.getActionMasked();
        Rect rect = this.b;
        motionEvent.offsetLocation(-rect.left, -rect.top);
        try {
            if (actionMasked == 0) {
                this.d0 = null;
                for (int i = 0; i < arrayList.size(); i++) {
                    kr9 kr9Var = (kr9) arrayList.get(i);
                    if (kr9Var.g(motionEvent.getX(), motionEvent.getY()) && kr9Var.k(this.Y, motionEvent)) {
                        this.d0 = kr9Var;
                        return true;
                    }
                }
            } else {
                kr9 kr9Var2 = this.d0;
                if (kr9Var2 != null) {
                    boolean k = kr9Var2.k(this.Y, motionEvent);
                    if (actionMasked == 1 || actionMasked == 3) {
                        this.d0 = null;
                    }
                    return k;
                }
            }
            return false;
        } finally {
            motionEvent.offsetLocation(rect.left, rect.top);
        }
    }
}
