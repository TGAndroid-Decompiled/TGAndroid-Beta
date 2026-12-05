package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
public final class ul5 implements rz9 {
    public final int a;
    public final yl5 b;
    public int c = -1;

    public ul5(yl5 yl5Var, int i) {
        this.b = yl5Var;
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
        q4f.f(z);
        yl5 yl5Var = this.b;
        yl5Var.g();
        yl5Var.b0.getClass();
        int[] iArr = yl5Var.b0;
        int i = this.a;
        int i2 = iArr[i];
        if (i2 == -1) {
            if (yl5Var.a0.contains(yl5Var.Z.a(i))) {
                i2 = -3;
            }
            i2 = -2;
        } else {
            boolean[] zArr = yl5Var.e0;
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
        yl5 yl5Var = this.b;
        if (i != -2) {
            if (i == -1) {
                yl5Var.C();
                return;
            } else if (i != -3) {
                yl5Var.C();
                yl5Var.M[i].C();
                return;
            } else {
                return;
            }
        }
        yl5Var.g();
        throw new IOException(wx6.o("Unable to bind a sample queue to TrackGroup with MIME type ", yl5Var.Z.a(this.a).d[0].t, "."));
    }

    @Override
    public final boolean i() {
        if (this.c != -3) {
            if (c()) {
                int i = this.c;
                yl5 yl5Var = this.b;
                if (yl5Var.z() || !yl5Var.M[i].A(yl5Var.k0)) {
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
            yl5 yl5Var = this.b;
            if (!yl5Var.z()) {
                xl5 xl5Var = yl5Var.M[i];
                int x = xl5Var.x(j, yl5Var.k0);
                ArrayList arrayList = yl5Var.E;
                if (arrayList != null) {
                    if (!arrayList.isEmpty()) {
                        obj = a10.g(1, arrayList);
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
                yk5 yk5Var = (yk5) obj;
                if (yk5Var != null && !yk5Var.h()) {
                    x = Math.min(x, yk5Var.g(i) - xl5Var.v());
                }
                xl5Var.L(x);
                return x;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final int p(nm4 nm4Var, rb3 rb3Var, int i) {
        mr4 mr4Var;
        if (this.c == -3) {
            rb3Var.addFlag(4);
            return -4;
        }
        if (c()) {
            int i2 = this.c;
            yl5 yl5Var = this.b;
            ArrayList arrayList = yl5Var.E;
            if (!yl5Var.z()) {
                int i3 = 0;
                if (!arrayList.isEmpty()) {
                    int i4 = 0;
                    loop0: while (i4 < arrayList.size() - 1) {
                        int i5 = ((yk5) arrayList.get(i4)).w;
                        int length = yl5Var.M.length;
                        for (int i6 = 0; i6 < length; i6++) {
                            if (yl5Var.e0[i6] && yl5Var.M[i6].E() == i5) {
                                break loop0;
                            }
                        }
                        i4++;
                    }
                    wjc.Y(0, i4, arrayList);
                    yk5 yk5Var = (yk5) arrayList.get(0);
                    mr4 mr4Var2 = yk5Var.d;
                    if (!mr4Var2.equals(yl5Var.X)) {
                        yl5Var.w.i(yl5Var.b, mr4Var2, yk5Var.e, yk5Var.f, yk5Var.h);
                    }
                    yl5Var.X = mr4Var2;
                }
                if (arrayList.isEmpty() || ((yk5) arrayList.get(0)).h()) {
                    int F = yl5Var.M[i2].F(nm4Var, rb3Var, i, yl5Var.k0);
                    if (F == -5) {
                        mr4 mr4Var3 = (mr4) nm4Var.c;
                        mr4Var3.getClass();
                        if (i2 == yl5Var.S) {
                            int b = kye.b(yl5Var.M[i2].E());
                            while (i3 < arrayList.size() && ((yk5) arrayList.get(i3)).w != b) {
                                i3++;
                            }
                            if (i3 < arrayList.size()) {
                                mr4Var = ((yk5) arrayList.get(i3)).d;
                            } else {
                                mr4Var = yl5Var.W;
                                mr4Var.getClass();
                            }
                            mr4Var3 = mr4Var3.d(mr4Var);
                        }
                        nm4Var.c = mr4Var3;
                    }
                    return F;
                }
            }
        }
        return -3;
    }
}
