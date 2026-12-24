package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
public final class oo5 implements t3a {
    public final int a;
    public final so5 b;
    public int c = -1;

    public oo5(so5 so5Var, int i) {
        this.b = so5Var;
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
        vaf.f(z);
        so5 so5Var = this.b;
        so5Var.f();
        so5Var.b0.getClass();
        int[] iArr = so5Var.b0;
        int i = this.a;
        int i2 = iArr[i];
        if (i2 == -1) {
            if (so5Var.a0.contains(so5Var.Z.a(i))) {
                i2 = -3;
            }
            i2 = -2;
        } else {
            boolean[] zArr = so5Var.e0;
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
    public final void f() {
        int i = this.c;
        so5 so5Var = this.b;
        if (i != -2) {
            if (i == -1) {
                so5Var.D();
                return;
            } else if (i != -3) {
                so5Var.D();
                so5Var.M[i].C();
                return;
            } else {
                return;
            }
        }
        so5Var.f();
        throw new IOException(ho4.x("Unable to bind a sample queue to TrackGroup with MIME type ", so5Var.Z.a(this.a).d[0].t, "."));
    }

    @Override
    public final boolean j() {
        if (this.c != -3) {
            if (c()) {
                int i = this.c;
                so5 so5Var = this.b;
                if (so5Var.B() || !so5Var.M[i].A(so5Var.k0)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final int o(long j) {
        Object next;
        Object obj;
        if (c()) {
            int i = this.c;
            so5 so5Var = this.b;
            if (!so5Var.B()) {
                ro5 ro5Var = so5Var.M[i];
                int x = ro5Var.x(j, so5Var.k0);
                ArrayList arrayList = so5Var.E;
                if (arrayList != null) {
                    if (!arrayList.isEmpty()) {
                        obj = o40.h(1, arrayList);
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
                sn5 sn5Var = (sn5) obj;
                if (sn5Var != null && !sn5Var.h()) {
                    x = Math.min(x, sn5Var.g(i) - ro5Var.v());
                }
                ro5Var.L(x);
                return x;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final int r(fn4 fn4Var, ic3 ic3Var, int i) {
        is4 is4Var;
        if (this.c == -3) {
            ic3Var.addFlag(4);
            return -4;
        }
        if (c()) {
            int i2 = this.c;
            so5 so5Var = this.b;
            ArrayList arrayList = so5Var.E;
            if (!so5Var.B()) {
                int i3 = 0;
                if (!arrayList.isEmpty()) {
                    int i4 = 0;
                    loop0: while (i4 < arrayList.size() - 1) {
                        int i5 = ((sn5) arrayList.get(i4)).w;
                        int length = so5Var.M.length;
                        for (int i6 = 0; i6 < length; i6++) {
                            if (so5Var.e0[i6] && so5Var.M[i6].E() == i5) {
                                break loop0;
                            }
                        }
                        i4++;
                    }
                    spc.Y(0, i4, arrayList);
                    sn5 sn5Var = (sn5) arrayList.get(0);
                    is4 is4Var2 = sn5Var.d;
                    if (!is4Var2.equals(so5Var.X)) {
                        so5Var.w.i(so5Var.b, is4Var2, sn5Var.e, sn5Var.f, sn5Var.h);
                    }
                    so5Var.X = is4Var2;
                }
                if (arrayList.isEmpty() || ((sn5) arrayList.get(0)).h()) {
                    int F = so5Var.M[i2].F(fn4Var, ic3Var, i, so5Var.k0);
                    if (F == -5) {
                        is4 is4Var3 = (is4) fn4Var.c;
                        is4Var3.getClass();
                        if (i2 == so5Var.S) {
                            int b = p4f.b(so5Var.M[i2].E());
                            while (i3 < arrayList.size() && ((sn5) arrayList.get(i3)).w != b) {
                                i3++;
                            }
                            if (i3 < arrayList.size()) {
                                is4Var = ((sn5) arrayList.get(i3)).d;
                            } else {
                                is4Var = so5Var.W;
                                is4Var.getClass();
                            }
                            is4Var3 = is4Var3.d(is4Var);
                        }
                        fn4Var.c = is4Var3;
                    }
                    return F;
                }
            }
        }
        return -3;
    }
}
