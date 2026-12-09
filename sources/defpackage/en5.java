package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
public final class en5 implements x0a {
    public final int a;
    public final in5 b;
    public int c = -1;

    public en5(in5 in5Var, int i) {
        this.b = in5Var;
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
        p5f.f(z);
        in5 in5Var = this.b;
        in5Var.f();
        in5Var.b0.getClass();
        int[] iArr = in5Var.b0;
        int i = this.a;
        int i2 = iArr[i];
        if (i2 == -1) {
            if (in5Var.a0.contains(in5Var.Z.a(i))) {
                i2 = -3;
            }
            i2 = -2;
        } else {
            boolean[] zArr = in5Var.e0;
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
        in5 in5Var = this.b;
        if (i != -2) {
            if (i == -1) {
                in5Var.C();
                return;
            } else if (i != -3) {
                in5Var.C();
                in5Var.M[i].C();
                return;
            } else {
                return;
            }
        }
        in5Var.f();
        throw new IOException(bh4.y("Unable to bind a sample queue to TrackGroup with MIME type ", in5Var.Z.a(this.a).d[0].t, "."));
    }

    @Override
    public final boolean j() {
        if (this.c != -3) {
            if (c()) {
                int i = this.c;
                in5 in5Var = this.b;
                if (in5Var.z() || !in5Var.M[i].A(in5Var.k0)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final int n(long j) {
        Object next;
        Object obj;
        if (c()) {
            int i = this.c;
            in5 in5Var = this.b;
            if (!in5Var.z()) {
                hn5 hn5Var = in5Var.M[i];
                int x = hn5Var.x(j, in5Var.k0);
                ArrayList arrayList = in5Var.E;
                if (arrayList != null) {
                    if (!arrayList.isEmpty()) {
                        obj = k10.g(1, arrayList);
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
                im5 im5Var = (im5) obj;
                if (im5Var != null && !im5Var.h()) {
                    x = Math.min(x, im5Var.g(i) - hn5Var.v());
                }
                hn5Var.L(x);
                return x;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final int o(dq4 dq4Var, bc3 bc3Var, int i) {
        ur4 ur4Var;
        if (this.c == -3) {
            bc3Var.addFlag(4);
            return -4;
        }
        if (c()) {
            int i2 = this.c;
            in5 in5Var = this.b;
            ArrayList arrayList = in5Var.E;
            if (!in5Var.z()) {
                int i3 = 0;
                if (!arrayList.isEmpty()) {
                    int i4 = 0;
                    loop0: while (i4 < arrayList.size() - 1) {
                        int i5 = ((im5) arrayList.get(i4)).w;
                        int length = in5Var.M.length;
                        for (int i6 = 0; i6 < length; i6++) {
                            if (in5Var.e0[i6] && in5Var.M[i6].E() == i5) {
                                break loop0;
                            }
                        }
                        i4++;
                    }
                    wkc.Y(0, i4, arrayList);
                    im5 im5Var = (im5) arrayList.get(0);
                    ur4 ur4Var2 = im5Var.d;
                    if (!ur4Var2.equals(in5Var.X)) {
                        in5Var.w.i(in5Var.b, ur4Var2, im5Var.e, im5Var.f, im5Var.h);
                    }
                    in5Var.X = ur4Var2;
                }
                if (arrayList.isEmpty() || ((im5) arrayList.get(0)).h()) {
                    int F = in5Var.M[i2].F(dq4Var, bc3Var, i, in5Var.k0);
                    if (F == -5) {
                        ur4 ur4Var3 = (ur4) dq4Var.c;
                        ur4Var3.getClass();
                        if (i2 == in5Var.S) {
                            int b = jze.b(in5Var.M[i2].E());
                            while (i3 < arrayList.size() && ((im5) arrayList.get(i3)).w != b) {
                                i3++;
                            }
                            if (i3 < arrayList.size()) {
                                ur4Var = ((im5) arrayList.get(i3)).d;
                            } else {
                                ur4Var = in5Var.W;
                                ur4Var.getClass();
                            }
                            ur4Var3 = ur4Var3.d(ur4Var);
                        }
                        dq4Var.c = ur4Var3;
                    }
                    return F;
                }
            }
        }
        return -3;
    }
}
