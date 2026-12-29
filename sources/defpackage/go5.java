package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
public final class go5 implements y2a {
    public final int a;
    public final ko5 b;
    public int c = -1;

    public go5(ko5 ko5Var, int i) {
        this.b = ko5Var;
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
        wyh.f(z);
        ko5 ko5Var = this.b;
        ko5Var.d();
        ko5Var.e0.getClass();
        int[] iArr = ko5Var.e0;
        int i = this.a;
        int i2 = iArr[i];
        if (i2 == -1) {
            if (ko5Var.d0.contains(ko5Var.c0.a(i))) {
                i2 = -3;
            }
            i2 = -2;
        } else {
            boolean[] zArr = ko5Var.h0;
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
    public final boolean d() {
        if (this.c != -3) {
            if (c()) {
                int i = this.c;
                ko5 ko5Var = this.b;
                if (ko5Var.A() || !ko5Var.P[i].A(ko5Var.n0)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public final void e() {
        int i = this.c;
        ko5 ko5Var = this.b;
        if (i != -2) {
            if (i == -1) {
                ko5Var.C();
                return;
            } else if (i != -3) {
                ko5Var.C();
                ko5Var.P[i].C();
                return;
            } else {
                return;
            }
        }
        ko5Var.d();
        throw new IOException(zt6.o("Unable to bind a sample queue to TrackGroup with MIME type ", ko5Var.c0.a(this.a).d[0].t, "."));
    }

    @Override
    public final int o(long j) {
        Object next;
        Object obj;
        if (c()) {
            int i = this.c;
            ko5 ko5Var = this.b;
            if (!ko5Var.A()) {
                jo5 jo5Var = ko5Var.P[i];
                int x = jo5Var.x(j, ko5Var.n0);
                ArrayList arrayList = ko5Var.H;
                if (arrayList != null) {
                    if (!arrayList.isEmpty()) {
                        obj = h50.g(1, arrayList);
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
                kn5 kn5Var = (kn5) obj;
                if (kn5Var != null && !kn5Var.h()) {
                    x = Math.min(x, kn5Var.g(i) - jo5Var.v());
                }
                jo5Var.L(x);
                return x;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final int p(ey3 ey3Var, xb3 xb3Var, int i) {
        et4 et4Var;
        if (this.c == -3) {
            xb3Var.addFlag(4);
            return -4;
        }
        if (c()) {
            int i2 = this.c;
            ko5 ko5Var = this.b;
            ArrayList arrayList = ko5Var.H;
            if (!ko5Var.A()) {
                int i3 = 0;
                if (!arrayList.isEmpty()) {
                    int i4 = 0;
                    loop0: while (i4 < arrayList.size() - 1) {
                        int i5 = ((kn5) arrayList.get(i4)).w;
                        int length = ko5Var.P.length;
                        for (int i6 = 0; i6 < length; i6++) {
                            if (ko5Var.h0[i6] && ko5Var.P[i6].E() == i5) {
                                break loop0;
                            }
                        }
                        i4++;
                    }
                    lbf.d0(0, i4, arrayList);
                    kn5 kn5Var = (kn5) arrayList.get(0);
                    et4 et4Var2 = kn5Var.d;
                    if (!et4Var2.equals(ko5Var.a0)) {
                        ko5Var.w.i(ko5Var.b, et4Var2, kn5Var.e, kn5Var.f, kn5Var.h);
                    }
                    ko5Var.a0 = et4Var2;
                }
                if (arrayList.isEmpty() || ((kn5) arrayList.get(0)).h()) {
                    int F = ko5Var.P[i2].F(ey3Var, xb3Var, i, ko5Var.n0);
                    if (F == -5) {
                        et4 et4Var3 = (et4) ey3Var.c;
                        et4Var3.getClass();
                        if (i2 == ko5Var.V) {
                            int b = xsh.b(ko5Var.P[i2].E());
                            while (i3 < arrayList.size() && ((kn5) arrayList.get(i3)).w != b) {
                                i3++;
                            }
                            if (i3 < arrayList.size()) {
                                et4Var = ((kn5) arrayList.get(i3)).d;
                            } else {
                                et4Var = ko5Var.Z;
                                et4Var.getClass();
                            }
                            et4Var3 = et4Var3.e(et4Var);
                        }
                        ey3Var.c = et4Var3;
                    }
                    return F;
                }
            }
        }
        return -3;
    }
}
