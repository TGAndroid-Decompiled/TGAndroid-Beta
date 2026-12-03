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
public final class sp9 extends np9 {
    public static Paint e0;
    public final boolean Z;
    public final ArrayList a0;
    public final int[] b0;
    public final int c0;
    public hp9 d0;

    public sp9(rq9 rq9Var, Rect rect, int i, TL_iv.pageBlockCollage pageblockcollage, boolean z) {
        super(rq9Var, rect, i);
        float f;
        int i2;
        float f2;
        int round;
        float f3;
        int round2;
        int i3;
        hp9 hp9Var;
        this.a0 = new ArrayList();
        this.Z = z;
        int i4 = 0;
        for (int i5 = 0; i5 < pageblockcollage.items.size(); i5++) {
            TL_iv.PageBlock pageBlock = pageblockcollage.items.get(i5);
            if (pageBlock instanceof TL_iv.pageBlockPhoto) {
                hp9Var = new hp9(rq9Var, (TL_iv.pageBlockPhoto) pageBlock);
            } else if (pageBlock instanceof TL_iv.pageBlockVideo) {
                hp9Var = new hp9(rq9Var, (TL_iv.pageBlockVideo) pageBlock);
            } else {
                hp9Var = null;
            }
            if (hp9Var != null) {
                this.a0.add(hp9Var);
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
            hp9 hp9Var2 = (hp9) arrayList.get(0);
            float f4 = hp9Var2.F;
            f4 = f4 <= 0.0f ? 1.0f : f4;
            int i8 = (int) (i6 / f4);
            Point point = pl.q;
            int max = (int) (Math.max(point.x, point.y) * 0.55f);
            if (i8 > max) {
                i6 = (int) (max * f4);
                i8 = max;
            }
            hp9Var2.l(0, 0, i6, i8);
            this.b0[0] = 15;
            this.c0 = i8;
            return;
        }
        float[] fArr = new float[arrayList.size()];
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            fArr[i9] = ((hp9) arrayList.get(i9)).F;
        }
        m87[] e = rq9.e(fArr);
        int i10 = 0;
        for (m87 m87Var : e) {
            i10 = Math.max(i10, (int) m87Var.d);
        }
        int i11 = i10 + 1;
        float[] fArr2 = new float[i11];
        for (m87 m87Var2 : e) {
            byte b = m87Var2.c;
            if (b == m87Var2.d) {
                fArr2[b] = Math.max(fArr2[b], m87Var2.f);
            }
        }
        int length = e.length;
        int i12 = 0;
        while (i12 < length) {
            m87 m87Var3 = e[i12];
            int i13 = m87Var3.c;
            byte b2 = m87Var3.d;
            if (i13 != b2) {
                int i14 = (b2 - i13) + i7;
                float[] fArr3 = m87Var3.m;
                if (fArr3 != null && fArr3.length == i14) {
                    int i15 = 0;
                    while (i15 < i14) {
                        int i16 = m87Var3.c + i15;
                        fArr2[i16] = Math.max(fArr2[i16], m87Var3.m[i15]);
                        i15++;
                        i7 = i7;
                    }
                } else {
                    i3 = i7;
                    float f5 = m87Var3.f / i14;
                    while (i13 <= m87Var3.d) {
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
        Point point2 = pl.q;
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
        int M = pl.M(f);
        int i18 = 0;
        while (i18 < e.length) {
            m87 m87Var4 = e[i18];
            int i19 = iArr[m87Var4.c];
            int i20 = iArr[m87Var4.d + 1] - i19;
            float f7 = 1000.0f;
            if (m87Var4.j > 0) {
                round = Math.round((i2 * i6) / 1000.0f);
                f2 = 1000.0f;
            } else {
                int i21 = i4;
                int i22 = i21;
                while (i21 < e.length) {
                    if (i21 == i18) {
                        f3 = f7;
                    } else {
                        m87 m87Var5 = e[i21];
                        f3 = f7;
                        byte b3 = m87Var5.c;
                        byte b4 = m87Var4.c;
                        if (b3 <= b4 && m87Var5.d >= b4 && m87Var5.a < m87Var4.a) {
                            i22 += m87Var5.e;
                        }
                    }
                    i21++;
                    f7 = f3;
                }
                f2 = f7;
                round = Math.round((i22 * i6) / f2);
            }
            if ((m87Var4.l & 2) != 0) {
                round2 = i6 - round;
            } else {
                round2 = Math.round((m87Var4.e * i6) / f2) - M;
            }
            if ((m87Var4.l & 8) == 0) {
                i20 -= M;
            }
            ((hp9) arrayList.get(i18)).l(round, i19, Math.max(0, round2), Math.max(0, i20));
            this.b0[i18] = m87Var4.l;
            i18++;
            i4 = 0;
        }
        this.c0 = iArr[i11];
    }

    @Override
    public final void C(int i, Rect rect) {
        if (i >= 0) {
            ArrayList arrayList = this.a0;
            if (i < arrayList.size()) {
                hp9 hp9Var = (hp9) arrayList.get(i);
                Rect rect2 = this.b;
                int i2 = rect2.left + hp9Var.G;
                int i3 = ((int) this.P) + rect2.top + hp9Var.H;
                rect.set(i2, i3, hp9Var.I + i2, hp9Var.J + i3);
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
                return ((hp9) arrayList.get(i)).f();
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
            hp9 hp9Var = (hp9) obj;
            View view = this.Y;
            hp9Var.T = view;
            ImageReceiver imageReceiver = hp9Var.c;
            imageReceiver.p0(view);
            imageReceiver.I();
            ImageReceiver imageReceiver2 = hp9Var.d;
            imageReceiver2.p0(view);
            imageReceiver2.I();
            hp9Var.d(view);
            hp9Var.n(view, false);
        }
    }

    @Override
    public final boolean V(int i, View view) {
        if (i >= 0) {
            ArrayList arrayList = this.a0;
            if (i < arrayList.size()) {
                return ((hp9) arrayList.get(i)).j(view);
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
            hp9 hp9Var = (hp9) obj;
            hp9Var.c.K();
            hp9Var.d.K();
            hp9Var.e = null;
            ns3.q(hp9Var.a.a).v(hp9Var);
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
        sp9 sp9Var = this;
        boolean z5 = true;
        if (e0 == null) {
            Paint paint = new Paint(1);
            e0 = paint;
            paint.setColor(251658240);
        }
        boolean S = sp9Var.S();
        int M2 = pl.M(2.0f);
        rq9 rq9Var = sp9Var.a;
        if (!S && !rq9Var.C()) {
            i = rq9Var.S - M2;
        } else {
            i = 0;
        }
        if (!S && !rq9Var.C()) {
            i2 = rq9Var.T - M2;
        } else {
            i2 = 0;
        }
        int i11 = sp9Var.c;
        if (i11 > 0 && (i > 0 || i2 > 0)) {
            f = ((i11 + i) + i2) / i11;
        } else {
            f = 1.0f;
        }
        int i12 = 0;
        while (true) {
            ArrayList arrayList = sp9Var.a0;
            if (i12 < arrayList.size()) {
                hp9 hp9Var = (hp9) arrayList.get(i12);
                int i13 = hp9Var.G;
                ImageReceiver imageReceiver = hp9Var.c;
                int round = Math.round(i13 * f) - i;
                int round2 = Math.round(hp9Var.I * f);
                int[] iArr = sp9Var.b0;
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
                    int M3 = pl.M(8.0f);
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
                    int i14 = mka.T0;
                    f2 = 1.0f;
                    if (i14 > 2) {
                        M = pl.M(i14 - 2);
                    } else {
                        M = pl.M(i14);
                    }
                    int min = Math.min(pl.M(3.0f), M);
                    if (rq9Var.C()) {
                        imageReceiver.q0(pl.M(12.0f));
                    } else {
                        boolean z6 = sp9Var.Z;
                        if (z && z3) {
                            if (z6 && !rq9Var.A() && (rq9Var.D() || !rq9Var.F())) {
                                i4 = M;
                            } else {
                                i4 = min;
                            }
                        } else {
                            i4 = 0;
                        }
                        if (z && z4) {
                            if (!z6 || rq9Var.A() || (rq9Var.D() && rq9Var.F())) {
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
                imageReceiver.i0(f3, hp9Var.H, round2, hp9Var.J);
                if (!imageReceiver.B() || imageReceiver.i1 != f2) {
                    canvas.drawRect(f3, hp9Var.H, round + round2, i6 + hp9Var.J, e0);
                }
                hp9Var.c(canvas);
                i12++;
                z5 = true;
                sp9Var = this;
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
                    hp9 hp9Var = (hp9) arrayList.get(i);
                    if (hp9Var.g(motionEvent.getX(), motionEvent.getY()) && hp9Var.k(this.Y, motionEvent)) {
                        this.d0 = hp9Var;
                        return true;
                    }
                }
            } else {
                hp9 hp9Var2 = this.d0;
                if (hp9Var2 != null) {
                    boolean k = hp9Var2.k(this.Y, motionEvent);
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
