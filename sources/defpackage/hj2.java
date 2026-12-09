package defpackage;

import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.View;
import java.lang.reflect.Field;
import java.util.Iterator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class hj2 implements Choreographer.FrameCallback {
    public static final long[] r;
    public static hj2 s;
    public final Choreographer a;
    public final SparseArray b;
    public final ug9 c;
    public final ug9 d;
    public final ug9 e;
    public long f;
    public long h;
    public int n;

    static {
        int i;
        boolean z;
        int i2;
        int i3 = 60;
        long[] jArr = new long[60];
        int i4 = 0;
        while (i4 < i3) {
            int i5 = i4 + 1;
            int i6 = 2;
            int i7 = 1;
            for (int i8 = 2; i8 <= i3; i8++) {
                if (i3 % i8 == 0 && Math.abs(i8 - i5) < Math.abs(i7 - i5)) {
                    i7 = i8;
                }
            }
            int i9 = i3 / i7;
            long j = 0;
            for (int i10 = 0; i10 < i3; i10 += i9) {
                j |= 1 << i10;
            }
            int i11 = i5 - i7;
            int abs = Math.abs(i11);
            int i12 = 0;
            while (i12 < abs) {
                int i13 = (((i12 << 1) + 1) * 60) / (abs << 1);
                int i14 = 0;
                while (true) {
                    i = i3;
                    if (i14 < i3) {
                        int i15 = 0;
                        while (i15 < i6) {
                            if (i15 == 0) {
                                i2 = i14;
                            } else {
                                i2 = -i14;
                            }
                            int i16 = ((i13 + i2) + 60) % 60;
                            long j2 = 1 << i16;
                            long j3 = j & j2;
                            if (i11 > 0) {
                                if (j3 == 0 && (i9 % 2 != 0 || i16 % 2 != 0)) {
                                    j |= j2;
                                    z = true;
                                    break;
                                }
                                i15++;
                                i6 = 2;
                            } else if (j3 == 0) {
                                i15++;
                                i6 = 2;
                            } else {
                                j &= ~j2;
                                z = true;
                                break;
                            }
                        }
                        z = false;
                        if (!z) {
                            i14++;
                            i3 = i;
                            i6 = 2;
                        }
                    }
                }
                i12++;
                i3 = i;
                i6 = 2;
            }
            jArr[i4] = j;
            i4 = i5;
        }
        r = jArr;
    }

    public hj2() {
        Choreographer choreographer = Choreographer.getInstance();
        this.a = choreographer;
        this.b = new SparseArray();
        this.c = new ug9(0, false);
        this.d = new ug9(0, false);
        this.e = new ug9(0, false);
        choreographer.postFrameCallback(this);
    }

    public static void c() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        bqb.d("Choreographer60FpsContent must be used on the main thread");
    }

    public static hj2 d() {
        c();
        hj2 hj2Var = s;
        if (hj2Var == null) {
            hj2 hj2Var2 = new hj2();
            s = hj2Var2;
            return hj2Var2;
        }
        return hj2Var;
    }

    public final void a(int i, Runnable runnable) {
        c();
        if (runnable == null) {
            return;
        }
        int max = Math.max(1, Math.min(i, 60));
        g(runnable);
        e(max).c.add(runnable);
    }

    public final void b(en enVar, int i) {
        c();
        int max = Math.max(1, Math.min(i, 60));
        f(enVar);
        e(max).b.add(enVar);
    }

    @Override
    public final void doFrame(long j) {
        long j2 = this.h;
        long j3 = 0;
        if (j2 == 0) {
            this.h = j;
        } else {
            long j4 = (j - j2) + this.f;
            this.f = j4;
            this.h = j;
            if (j4 >= 16666666) {
                this.f = j4 % 16666666;
                ug9 ug9Var = this.d;
                ug9 ug9Var2 = this.c;
                ug9 ug9Var3 = this.e;
                SparseArray sparseArray = this.b;
                long j5 = 1 << this.n;
                int i = 0;
                while (i < sparseArray.size()) {
                    gj2 gj2Var = (gj2) sparseArray.valueAt(i);
                    if ((gj2Var.a & j5) != j3) {
                        ug9 ug9Var4 = gj2Var.d;
                        if (ug9Var4 != null) {
                            gj2Var.d = null;
                            Iterator it = ug9Var4.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                        }
                        Iterator it2 = gj2Var.b.iterator();
                        while (it2.hasNext()) {
                            en enVar = (en) it2.next();
                            switch (enVar.a) {
                                case 0:
                                    fn fnVar = (fn) enVar.b;
                                    int i2 = fnVar.R0 + 1;
                                    fnVar.R0 = i2;
                                    if (i2 > 10) {
                                        fnVar.S0 = true;
                                    }
                                    fnVar.i();
                                    if (!fnVar.V0) {
                                        break;
                                    } else {
                                        fnVar.U0 = true;
                                        fnVar.t();
                                        break;
                                    }
                                case 1:
                                    Field field = EditTextBoldCursor.F1;
                                    ((EditTextBoldCursor) enVar.b).invalidate();
                                    break;
                                default:
                                    ia9 ia9Var = (ia9) enVar.b;
                                    int i3 = ia9Var.L0 + 1;
                                    ia9Var.L0 = i3;
                                    if (i3 > 10) {
                                        ia9Var.M0 = true;
                                    }
                                    ia9Var.h();
                                    if (!ia9Var.P0) {
                                        break;
                                    } else {
                                        ia9Var.O0 = true;
                                        ia9Var.t();
                                        break;
                                    }
                            }
                        }
                        Iterator it3 = gj2Var.c.iterator();
                        while (it3.hasNext()) {
                            ((Runnable) it3.next()).run();
                        }
                    }
                    i++;
                    j3 = 0;
                }
                Iterator it4 = ug9Var3.iterator();
                while (it4.hasNext()) {
                    ((View) it4.next()).invalidate();
                }
                Iterator it5 = ug9Var2.iterator();
                while (it5.hasNext()) {
                    ((Drawable) it5.next()).invalidateSelf();
                }
                ug9Var3.clear();
                ug9Var2.clear();
                if (this.n % 2 == 0) {
                    Iterator it6 = ug9Var.iterator();
                    while (it6.hasNext()) {
                        ((Drawable) it6.next()).invalidateSelf();
                    }
                    ug9Var.clear();
                }
                int i4 = this.n + 1;
                this.n = i4;
                if (i4 == 60) {
                    this.n = 0;
                }
            }
        }
        this.a.postFrameCallback(this);
    }

    public final gj2 e(int i) {
        int max = Math.max(1, Math.min(i, 60));
        SparseArray sparseArray = this.b;
        gj2 gj2Var = (gj2) sparseArray.get(max);
        if (gj2Var == null) {
            gj2 gj2Var2 = new gj2(r[max - 1]);
            sparseArray.put(max, gj2Var2);
            return gj2Var2;
        }
        return gj2Var;
    }

    public final void f(en enVar) {
        c();
        if (enVar != null) {
            int i = 0;
            while (true) {
                SparseArray sparseArray = this.b;
                if (i < sparseArray.size() && !((gj2) sparseArray.valueAt(i)).b.remove(enVar)) {
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void g(Runnable runnable) {
        c();
        if (runnable != null) {
            int i = 0;
            while (true) {
                SparseArray sparseArray = this.b;
                if (i < sparseArray.size() && !((gj2) sparseArray.valueAt(i)).c.remove(runnable)) {
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void h(Runnable runnable) {
        c();
        if (runnable != null) {
            int i = 0;
            while (true) {
                SparseArray sparseArray = this.b;
                if (i < sparseArray.size()) {
                    ug9 ug9Var = ((gj2) sparseArray.valueAt(i)).d;
                    if (ug9Var == null || !ug9Var.remove(runnable)) {
                        i++;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }
}
