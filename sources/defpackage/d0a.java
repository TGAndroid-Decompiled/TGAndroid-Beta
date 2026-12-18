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
public final class d0a extends yz9 {
    public static Paint h0;
    public final boolean c0;
    public final ArrayList d0;
    public final int[] e0;
    public final int f0;
    public sz9 g0;

    public d0a(d1a d1aVar, Rect rect, int i, TL_iv.pageBlockCollage pageblockcollage, boolean z) {
        super(d1aVar, rect, i);
        float f;
        int i2;
        float f2;
        int round;
        float f3;
        int round2;
        int i3;
        sz9 sz9Var;
        this.d0 = new ArrayList();
        this.c0 = z;
        int i4 = 0;
        for (int i5 = 0; i5 < pageblockcollage.items.size(); i5++) {
            TL_iv.PageBlock pageBlock = pageblockcollage.items.get(i5);
            if (pageBlock instanceof TL_iv.pageBlockPhoto) {
                sz9Var = new sz9(d1aVar, (TL_iv.pageBlockPhoto) pageBlock);
            } else if (pageBlock instanceof TL_iv.pageBlockVideo) {
                sz9Var = new sz9(d1aVar, (TL_iv.pageBlockVideo) pageBlock);
            } else {
                sz9Var = null;
            }
            if (sz9Var != null) {
                this.d0.add(sz9Var);
            }
        }
        int i6 = this.c;
        ArrayList arrayList = this.d0;
        this.e0 = new int[arrayList.size()];
        if (arrayList.isEmpty()) {
            this.f0 = 0;
            return;
        }
        int i7 = 1;
        if (arrayList.size() == 1) {
            sz9 sz9Var2 = (sz9) arrayList.get(0);
            float f4 = sz9Var2.I;
            f4 = f4 <= 0.0f ? 1.0f : f4;
            int i8 = (int) (i6 / f4);
            Point point = cm.q;
            int max = (int) (Math.max(point.x, point.y) * 0.55f);
            if (i8 > max) {
                i6 = (int) (max * f4);
                i8 = max;
            }
            sz9Var2.l(0, 0, i6, i8);
            this.e0[0] = 15;
            this.f0 = i8;
            return;
        }
        float[] fArr = new float[arrayList.size()];
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            fArr[i9] = ((sz9) arrayList.get(i9)).I;
        }
        mg7[] e = d1a.e(fArr);
        int i10 = 0;
        for (mg7 mg7Var : e) {
            i10 = Math.max(i10, (int) mg7Var.d);
        }
        int i11 = i10 + 1;
        float[] fArr2 = new float[i11];
        for (mg7 mg7Var2 : e) {
            byte b = mg7Var2.c;
            if (b == mg7Var2.d) {
                fArr2[b] = Math.max(fArr2[b], mg7Var2.f);
            }
        }
        int length = e.length;
        int i12 = 0;
        while (i12 < length) {
            mg7 mg7Var3 = e[i12];
            int i13 = mg7Var3.c;
            byte b2 = mg7Var3.d;
            if (i13 != b2) {
                int i14 = (b2 - i13) + i7;
                float[] fArr3 = mg7Var3.m;
                if (fArr3 != null && fArr3.length == i14) {
                    int i15 = 0;
                    while (i15 < i14) {
                        int i16 = mg7Var3.c + i15;
                        fArr2[i16] = Math.max(fArr2[i16], mg7Var3.m[i15]);
                        i15++;
                        i7 = i7;
                    }
                } else {
                    i3 = i7;
                    float f5 = mg7Var3.f / i14;
                    while (i13 <= mg7Var3.d) {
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
        Point point2 = cm.q;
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
        int M = cm.M(f);
        int i18 = 0;
        while (i18 < e.length) {
            mg7 mg7Var4 = e[i18];
            int i19 = iArr[mg7Var4.c];
            int i20 = iArr[mg7Var4.d + 1] - i19;
            float f7 = 1000.0f;
            if (mg7Var4.j > 0) {
                round = Math.round((i2 * i6) / 1000.0f);
                f2 = 1000.0f;
            } else {
                int i21 = i4;
                int i22 = i21;
                while (i21 < e.length) {
                    if (i21 == i18) {
                        f3 = f7;
                    } else {
                        mg7 mg7Var5 = e[i21];
                        f3 = f7;
                        byte b3 = mg7Var5.c;
                        byte b4 = mg7Var4.c;
                        if (b3 <= b4 && mg7Var5.d >= b4 && mg7Var5.a < mg7Var4.a) {
                            i22 += mg7Var5.e;
                        }
                    }
                    i21++;
                    f7 = f3;
                }
                f2 = f7;
                round = Math.round((i22 * i6) / f2);
            }
            if ((mg7Var4.l & 2) != 0) {
                round2 = i6 - round;
            } else {
                round2 = Math.round((mg7Var4.e * i6) / f2) - M;
            }
            if ((mg7Var4.l & 8) == 0) {
                i20 -= M;
            }
            ((sz9) arrayList.get(i18)).l(round, i19, Math.max(0, round2), Math.max(0, i20));
            this.e0[i18] = mg7Var4.l;
            i18++;
            i4 = 0;
        }
        this.f0 = iArr[i11];
    }

    @Override
    public final void B(int i, Rect rect) {
        if (i >= 0) {
            ArrayList arrayList = this.d0;
            if (i < arrayList.size()) {
                sz9 sz9Var = (sz9) arrayList.get(i);
                Rect rect2 = this.b;
                int i2 = rect2.left + sz9Var.J;
                int i3 = ((int) this.S) + rect2.top + sz9Var.K;
                rect.set(i2, i3, sz9Var.L + i2, sz9Var.M + i3);
            }
        }
    }

    @Override
    public final int C() {
        return this.d0.size();
    }

    @Override
    public final CharSequence E(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.d0;
            if (i < arrayList.size()) {
                return ((sz9) arrayList.get(i)).f();
            }
            return null;
        }
        return null;
    }

    @Override
    public final int J() {
        return this.f0;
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
        ArrayList arrayList = this.d0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sz9 sz9Var = (sz9) obj;
            View view = this.b0;
            sz9Var.W = view;
            ImageReceiver imageReceiver = sz9Var.c;
            imageReceiver.o0(view);
            imageReceiver.H();
            ImageReceiver imageReceiver2 = sz9Var.d;
            imageReceiver2.o0(view);
            imageReceiver2.H();
            sz9Var.d(view);
            sz9Var.m(view, false);
        }
    }

    @Override
    public final boolean V(int i, View view) {
        if (i >= 0) {
            ArrayList arrayList = this.d0;
            if (i < arrayList.size()) {
                return ((sz9) arrayList.get(i)).j(view);
            }
            return false;
        }
        return false;
    }

    @Override
    public final void W() {
        ArrayList arrayList = this.d0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sz9 sz9Var = (sz9) obj;
            sz9Var.c.J();
            sz9Var.d.J();
            sz9Var.e = null;
            bw3.q(sz9Var.a.a).v(sz9Var);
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
        d0a d0aVar = this;
        boolean z5 = true;
        if (h0 == null) {
            Paint paint = new Paint(1);
            h0 = paint;
            paint.setColor(251658240);
        }
        boolean R = d0aVar.R();
        int M2 = cm.M(2.0f);
        d1a d1aVar = d0aVar.a;
        if (!R && !d1aVar.C()) {
            i = d1aVar.S - M2;
        } else {
            i = 0;
        }
        if (!R && !d1aVar.C()) {
            i2 = d1aVar.T - M2;
        } else {
            i2 = 0;
        }
        int i11 = d0aVar.c;
        if (i11 > 0 && (i > 0 || i2 > 0)) {
            f = ((i11 + i) + i2) / i11;
        } else {
            f = 1.0f;
        }
        int i12 = 0;
        while (true) {
            ArrayList arrayList = d0aVar.d0;
            if (i12 < arrayList.size()) {
                sz9 sz9Var = (sz9) arrayList.get(i12);
                int i13 = sz9Var.J;
                ImageReceiver imageReceiver = sz9Var.c;
                int round = Math.round(i13 * f) - i;
                int round2 = Math.round(sz9Var.L * f);
                int[] iArr = d0aVar.e0;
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
                if (R) {
                    int M3 = cm.M(8.0f);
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
                    imageReceiver.q0(i7, i8, i9, i10);
                    f2 = 1.0f;
                } else {
                    int i14 = hwa.U0;
                    f2 = 1.0f;
                    if (i14 > 2) {
                        M = cm.M(i14 - 2);
                    } else {
                        M = cm.M(i14);
                    }
                    int min = Math.min(cm.M(3.0f), M);
                    if (d1aVar.C()) {
                        imageReceiver.p0(cm.M(12.0f));
                    } else {
                        boolean z6 = d0aVar.c0;
                        if (z && z3) {
                            if (z6 && !d1aVar.A() && (d1aVar.D() || !d1aVar.F())) {
                                i4 = M;
                            } else {
                                i4 = min;
                            }
                        } else {
                            i4 = 0;
                        }
                        if (z && z4) {
                            if (!z6 || d1aVar.A() || (d1aVar.D() && d1aVar.F())) {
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
                        imageReceiver.q0(i4, M, i5, (z2 && z3) ? 0 : 0);
                    }
                }
                float f3 = round;
                imageReceiver.h0(f3, sz9Var.K, round2, sz9Var.M);
                if (!imageReceiver.A() || imageReceiver.l1 != f2) {
                    canvas.drawRect(f3, sz9Var.K, round + round2, i6 + sz9Var.M, h0);
                }
                sz9Var.c(canvas);
                i12++;
                z5 = true;
                d0aVar = this;
            } else {
                return;
            }
        }
    }

    @Override
    public final boolean Z(MotionEvent motionEvent) {
        ArrayList arrayList = this.d0;
        int actionMasked = motionEvent.getActionMasked();
        Rect rect = this.b;
        motionEvent.offsetLocation(-rect.left, -rect.top);
        try {
            if (actionMasked == 0) {
                this.g0 = null;
                for (int i = 0; i < arrayList.size(); i++) {
                    sz9 sz9Var = (sz9) arrayList.get(i);
                    if (sz9Var.g(motionEvent.getX(), motionEvent.getY()) && sz9Var.k(this.b0, motionEvent)) {
                        this.g0 = sz9Var;
                        return true;
                    }
                }
            } else {
                sz9 sz9Var2 = this.g0;
                if (sz9Var2 != null) {
                    boolean k = sz9Var2.k(this.b0, motionEvent);
                    if (actionMasked == 1 || actionMasked == 3) {
                        this.g0 = null;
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
