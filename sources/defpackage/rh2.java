package defpackage;

import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.View;
import java.lang.reflect.Field;
import java.util.Iterator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class rh2 implements Choreographer.FrameCallback {
    public static final long[] r;
    public static rh2 s;
    public final Choreographer a;
    public final SparseArray b;
    public final za9 c;
    public final za9 d;
    public final za9 e;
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

    public rh2() {
        Choreographer choreographer = Choreographer.getInstance();
        this.a = choreographer;
        this.b = new SparseArray();
        this.c = new za9(0, false);
        this.d = new za9(0, false);
        this.e = new za9(0, false);
        choreographer.postFrameCallback(this);
    }

    public static void c() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        wtb.i("Choreographer60FpsContent must be used on the main thread");
    }

    public static rh2 d() {
        c();
        rh2 rh2Var = s;
        if (rh2Var == null) {
            rh2 rh2Var2 = new rh2();
            s = rh2Var2;
            return rh2Var2;
        }
        return rh2Var;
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

    public final void b(jm jmVar, int i) {
        c();
        int max = Math.max(1, Math.min(i, 60));
        f(jmVar);
        e(max).b.add(jmVar);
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
                za9 za9Var = this.d;
                za9 za9Var2 = this.c;
                za9 za9Var3 = this.e;
                SparseArray sparseArray = this.b;
                long j5 = 1 << this.n;
                int i = 0;
                while (i < sparseArray.size()) {
                    qh2 qh2Var = (qh2) sparseArray.valueAt(i);
                    if ((qh2Var.a & j5) != j3) {
                        za9 za9Var4 = qh2Var.d;
                        if (za9Var4 != null) {
                            qh2Var.d = null;
                            Iterator it = za9Var4.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                        }
                        Iterator it2 = qh2Var.b.iterator();
                        while (it2.hasNext()) {
                            jm jmVar = (jm) it2.next();
                            switch (jmVar.a) {
                                case 0:
                                    km kmVar = (km) jmVar.b;
                                    int i2 = kmVar.R0 + 1;
                                    kmVar.R0 = i2;
                                    if (i2 > 10) {
                                        kmVar.S0 = true;
                                    }
                                    kmVar.i();
                                    if (!kmVar.V0) {
                                        break;
                                    } else {
                                        kmVar.U0 = true;
                                        kmVar.t();
                                        break;
                                    }
                                case 1:
                                    Field field = EditTextBoldCursor.F1;
                                    ((EditTextBoldCursor) jmVar.b).invalidate();
                                    break;
                                default:
                                    j49 j49Var = (j49) jmVar.b;
                                    int i3 = j49Var.L0 + 1;
                                    j49Var.L0 = i3;
                                    if (i3 > 10) {
                                        j49Var.M0 = true;
                                    }
                                    j49Var.h();
                                    if (!j49Var.P0) {
                                        break;
                                    } else {
                                        j49Var.O0 = true;
                                        j49Var.s();
                                        break;
                                    }
                            }
                        }
                        Iterator it3 = qh2Var.c.iterator();
                        while (it3.hasNext()) {
                            ((Runnable) it3.next()).run();
                        }
                    }
                    i++;
                    j3 = 0;
                }
                Iterator it4 = za9Var3.iterator();
                while (it4.hasNext()) {
                    ((View) it4.next()).invalidate();
                }
                Iterator it5 = za9Var2.iterator();
                while (it5.hasNext()) {
                    ((Drawable) it5.next()).invalidateSelf();
                }
                za9Var3.clear();
                za9Var2.clear();
                if (this.n % 2 == 0) {
                    Iterator it6 = za9Var.iterator();
                    while (it6.hasNext()) {
                        ((Drawable) it6.next()).invalidateSelf();
                    }
                    za9Var.clear();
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

    public final qh2 e(int i) {
        int max = Math.max(1, Math.min(i, 60));
        SparseArray sparseArray = this.b;
        qh2 qh2Var = (qh2) sparseArray.get(max);
        if (qh2Var == null) {
            qh2 qh2Var2 = new qh2(r[max - 1]);
            sparseArray.put(max, qh2Var2);
            return qh2Var2;
        }
        return qh2Var;
    }

    public final void f(jm jmVar) {
        c();
        if (jmVar != null) {
            int i = 0;
            while (true) {
                SparseArray sparseArray = this.b;
                if (i < sparseArray.size() && !((qh2) sparseArray.valueAt(i)).b.remove(jmVar)) {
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
                if (i < sparseArray.size() && !((qh2) sparseArray.valueAt(i)).c.remove(runnable)) {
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
                    za9 za9Var = ((qh2) sparseArray.valueAt(i)).d;
                    if (za9Var == null || !za9Var.remove(runnable)) {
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
