package defpackage;

import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.View;
import java.lang.reflect.Field;
import java.util.Iterator;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class sh2 implements Choreographer.FrameCallback {
    public static final long[] r;
    public static sh2 s;
    public final Choreographer a;
    public final SparseArray b;
    public final ed9 c;
    public final ed9 d;
    public final ed9 e;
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

    public sh2() {
        Choreographer choreographer = Choreographer.getInstance();
        this.a = choreographer;
        this.b = new SparseArray();
        this.c = new ed9(0, false);
        this.d = new ed9(0, false);
        this.e = new ed9(0, false);
        choreographer.postFrameCallback(this);
    }

    public static void d() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        une.b("Choreographer60FpsContent must be used on the main thread");
    }

    public static sh2 e() {
        d();
        sh2 sh2Var = s;
        if (sh2Var == null) {
            sh2 sh2Var2 = new sh2();
            s = sh2Var2;
            return sh2Var2;
        }
        return sh2Var;
    }

    public final void a(int i, Runnable runnable) {
        d();
        if (runnable == null) {
            return;
        }
        int max = Math.max(1, Math.min(i, 60));
        h(runnable);
        f(max).c.add(runnable);
    }

    public final void b(sn snVar, int i) {
        d();
        int max = Math.max(1, Math.min(i, 60));
        g(snVar);
        f(max).b.add(snVar);
    }

    public final void c(int i, Runnable runnable) {
        d();
        if (runnable == null) {
            return;
        }
        int max = Math.max(1, Math.min(i, 60));
        i(runnable);
        rh2 f = f(max);
        ed9 ed9Var = f.d;
        if (ed9Var == null) {
            ed9Var = new ed9(0, false);
            f.d = ed9Var;
        }
        ed9Var.add(runnable);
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
                ed9 ed9Var = this.d;
                ed9 ed9Var2 = this.c;
                ed9 ed9Var3 = this.e;
                SparseArray sparseArray = this.b;
                long j5 = 1 << this.n;
                int i = 0;
                while (i < sparseArray.size()) {
                    rh2 rh2Var = (rh2) sparseArray.valueAt(i);
                    if ((rh2Var.a & j5) != j3) {
                        ed9 ed9Var4 = rh2Var.d;
                        if (ed9Var4 != null) {
                            rh2Var.d = null;
                            Iterator it = ed9Var4.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                        }
                        Iterator it2 = rh2Var.b.iterator();
                        while (it2.hasNext()) {
                            sn snVar = (sn) it2.next();
                            switch (snVar.a) {
                                case 0:
                                    tn tnVar = (tn) snVar.b;
                                    int i2 = tnVar.T0 + 1;
                                    tnVar.T0 = i2;
                                    if (i2 > 10) {
                                        tnVar.U0 = true;
                                    }
                                    tnVar.i();
                                    if (!tnVar.X0) {
                                        break;
                                    } else {
                                        tnVar.W0 = true;
                                        tnVar.t();
                                        break;
                                    }
                                case 1:
                                    Field field = EditTextBoldCursor.I1;
                                    ((EditTextBoldCursor) snVar.b).invalidate();
                                    break;
                                default:
                                    a79 a79Var = (a79) snVar.b;
                                    int i3 = a79Var.M0 + 1;
                                    a79Var.M0 = i3;
                                    if (i3 > 10) {
                                        a79Var.N0 = true;
                                    }
                                    a79Var.h();
                                    if (!a79Var.Q0) {
                                        break;
                                    } else {
                                        a79Var.P0 = true;
                                        a79Var.t();
                                        break;
                                    }
                            }
                        }
                        Iterator it3 = rh2Var.c.iterator();
                        while (it3.hasNext()) {
                            ((Runnable) it3.next()).run();
                        }
                    }
                    i++;
                    j3 = 0;
                }
                Iterator it4 = ed9Var3.iterator();
                while (it4.hasNext()) {
                    ((View) it4.next()).invalidate();
                }
                Iterator it5 = ed9Var2.iterator();
                while (it5.hasNext()) {
                    ((Drawable) it5.next()).invalidateSelf();
                }
                ed9Var3.clear();
                ed9Var2.clear();
                if (this.n % 2 == 0) {
                    Iterator it6 = ed9Var.iterator();
                    while (it6.hasNext()) {
                        ((Drawable) it6.next()).invalidateSelf();
                    }
                    ed9Var.clear();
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

    public final rh2 f(int i) {
        int max = Math.max(1, Math.min(i, 60));
        SparseArray sparseArray = this.b;
        rh2 rh2Var = (rh2) sparseArray.get(max);
        if (rh2Var == null) {
            rh2 rh2Var2 = new rh2(r[max - 1]);
            sparseArray.put(max, rh2Var2);
            return rh2Var2;
        }
        return rh2Var;
    }

    public final void g(sn snVar) {
        d();
        if (snVar != null) {
            int i = 0;
            while (true) {
                SparseArray sparseArray = this.b;
                if (i < sparseArray.size() && !((rh2) sparseArray.valueAt(i)).b.remove(snVar)) {
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void h(Runnable runnable) {
        d();
        if (runnable != null) {
            int i = 0;
            while (true) {
                SparseArray sparseArray = this.b;
                if (i < sparseArray.size() && !((rh2) sparseArray.valueAt(i)).c.remove(runnable)) {
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void i(Runnable runnable) {
        d();
        if (runnable != null) {
            int i = 0;
            while (true) {
                SparseArray sparseArray = this.b;
                if (i < sparseArray.size()) {
                    ed9 ed9Var = ((rh2) sparseArray.valueAt(i)).d;
                    if (ed9Var == null || !ed9Var.remove(runnable)) {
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
