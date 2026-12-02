package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
public final class ml5 implements ky9 {
    public final int a;
    public final ql5 b;
    public int c = -1;

    public ml5(ql5 ql5Var, int i) {
        this.b = ql5Var;
        this.a = i;
    }

    @Override
    public final int a() {
        return 0;
    }

    public final void b() {
        boolean z;
        if (this.c == -1) {
            z = true;
        } else {
            z = false;
        }
        w2f.f(z);
        ql5 ql5Var = this.b;
        ql5Var.g();
        ql5Var.b0.getClass();
        int[] iArr = ql5Var.b0;
        int i = this.a;
        int i2 = iArr[i];
        if (i2 == -1) {
            if (ql5Var.a0.contains(ql5Var.Z.a(i))) {
                i2 = -3;
            }
            i2 = -2;
        } else {
            boolean[] zArr = ql5Var.e0;
            if (!zArr[i2]) {
                zArr[i2] = true;
            }
            i2 = -2;
        }
        this.c = i2;
    }

    public final boolean c() {
        int i = this.c;
        if (i != -1 && i != -3 && i != -2) {
            return true;
        }
        return false;
    }

    @Override
    public final void g() {
        int i = this.c;
        ql5 ql5Var = this.b;
        if (i != -2) {
            if (i == -1) {
                ql5Var.C();
                return;
            } else if (i != -3) {
                ql5Var.C();
                ql5Var.M[i].C();
                return;
            } else {
                return;
            }
        }
        ql5Var.g();
        throw new IOException(jg4.y("Unable to bind a sample queue to TrackGroup with MIME type ", ql5Var.Z.a(this.a).d[0].t, "."));
    }

    @Override
    public final boolean i() {
        if (this.c != -3) {
            if (c()) {
                int i = this.c;
                ql5 ql5Var = this.b;
                if (ql5Var.z() || !ql5Var.M[i].A(ql5Var.k0)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final int m(long j) {
        Object next;
        Object obj;
        if (c()) {
            int i = this.c;
            ql5 ql5Var = this.b;
            if (!ql5Var.z()) {
                pl5 pl5Var = ql5Var.M[i];
                int x = pl5Var.x(j, ql5Var.k0);
                ArrayList arrayList = ql5Var.E;
                if (arrayList != null) {
                    if (!arrayList.isEmpty()) {
                        obj = z00.g(1, arrayList);
                    }
                    obj = null;
                } else {
                    Iterator it = arrayList.iterator();
                    if (it.hasNext()) {
                        do {
                            next = it.next();
                        } while (it.hasNext());
                        obj = next;
                    }
                    obj = null;
                }
                qk5 qk5Var = (qk5) obj;
                if (qk5Var != null && !qk5Var.h()) {
                    x = Math.min(x, qk5Var.g(i) - pl5Var.v());
                }
                pl5Var.L(x);
                return x;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final int p(em4 em4Var, rb3 rb3Var, int i) {
        dr4 dr4Var;
        if (this.c == -3) {
            rb3Var.addFlag(4);
            return -4;
        }
        if (c()) {
            int i2 = this.c;
            ql5 ql5Var = this.b;
            ArrayList arrayList = ql5Var.E;
            if (!ql5Var.z()) {
                int i3 = 0;
                if (!arrayList.isEmpty()) {
                    int i4 = 0;
                    loop0: while (i4 < arrayList.size() - 1) {
                        int i5 = ((qk5) arrayList.get(i4)).w;
                        int length = ql5Var.M.length;
                        for (int i6 = 0; i6 < length; i6++) {
                            if (ql5Var.e0[i6] && ql5Var.M[i6].E() == i5) {
                                break loop0;
                            }
                        }
                        i4++;
                    }
                    hic.Y(0, i4, arrayList);
                    qk5 qk5Var = (qk5) arrayList.get(0);
                    dr4 dr4Var2 = qk5Var.d;
                    if (!dr4Var2.equals(ql5Var.X)) {
                        ql5Var.w.i(ql5Var.b, dr4Var2, qk5Var.e, qk5Var.f, qk5Var.h);
                    }
                    ql5Var.X = dr4Var2;
                }
                if (arrayList.isEmpty() || ((qk5) arrayList.get(0)).h()) {
                    int F = ql5Var.M[i2].F(em4Var, rb3Var, i, ql5Var.k0);
                    if (F == -5) {
                        dr4 dr4Var3 = (dr4) em4Var.c;
                        dr4Var3.getClass();
                        if (i2 == ql5Var.S) {
                            int b = uwe.b(ql5Var.M[i2].E());
                            while (i3 < arrayList.size() && ((qk5) arrayList.get(i3)).w != b) {
                                i3++;
                            }
                            if (i3 < arrayList.size()) {
                                dr4Var = ((qk5) arrayList.get(i3)).d;
                            } else {
                                dr4Var = ql5Var.W;
                                dr4Var.getClass();
                            }
                            dr4Var3 = dr4Var3.d(dr4Var);
                        }
                        em4Var.c = dr4Var3;
                    }
                    return F;
                }
            }
        }
        return -3;
    }
}
