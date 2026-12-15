package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
public final class do5 implements a2a {
    public final int a;
    public final ho5 b;
    public int c = -1;

    public do5(ho5 ho5Var, int i) {
        this.b = ho5Var;
        this.a = i;
    }

    @Override
    public final int a() {
        return 0;
    }

    @Override
    public final void b() {
        int i = this.c;
        ho5 ho5Var = this.b;
        if (i != -2) {
            if (i == -1) {
                ho5Var.F();
                return;
            } else if (i != -3) {
                ho5Var.F();
                ho5Var.M[i].C();
                return;
            } else {
                return;
            }
        }
        ho5Var.b();
        throw new IOException(jo4.x("Unable to bind a sample queue to TrackGroup with MIME type ", ho5Var.Z.a(this.a).d[0].t, "."));
    }

    public final void c() {
        boolean z;
        if (this.c == -1) {
            z = true;
        } else {
            z = false;
        }
        o7f.f(z);
        ho5 ho5Var = this.b;
        ho5Var.b();
        ho5Var.b0.getClass();
        int[] iArr = ho5Var.b0;
        int i = this.a;
        int i2 = iArr[i];
        if (i2 == -1) {
            if (ho5Var.a0.contains(ho5Var.Z.a(i))) {
                i2 = -3;
            }
            i2 = -2;
        } else {
            boolean[] zArr = ho5Var.e0;
            if (!zArr[i2]) {
                zArr[i2] = true;
            }
            i2 = -2;
        }
        this.c = i2;
    }

    public final boolean d() {
        int i = this.c;
        if (i != -1 && i != -3 && i != -2) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean j() {
        if (this.c != -3) {
            if (d()) {
                int i = this.c;
                ho5 ho5Var = this.b;
                if (ho5Var.D() || !ho5Var.M[i].A(ho5Var.k0)) {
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
        if (d()) {
            int i = this.c;
            ho5 ho5Var = this.b;
            if (!ho5Var.D()) {
                go5 go5Var = ho5Var.M[i];
                int x = go5Var.x(j, ho5Var.k0);
                ArrayList arrayList = ho5Var.E;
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
                hn5 hn5Var = (hn5) obj;
                if (hn5Var != null && !hn5Var.h()) {
                    x = Math.min(x, hn5Var.g(i) - go5Var.v());
                }
                go5Var.L(x);
                return x;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final int t(rq4 rq4Var, nc3 nc3Var, int i) {
        is4 is4Var;
        if (this.c == -3) {
            nc3Var.addFlag(4);
            return -4;
        }
        if (d()) {
            int i2 = this.c;
            ho5 ho5Var = this.b;
            ArrayList arrayList = ho5Var.E;
            if (!ho5Var.D()) {
                int i3 = 0;
                if (!arrayList.isEmpty()) {
                    int i4 = 0;
                    loop0: while (i4 < arrayList.size() - 1) {
                        int i5 = ((hn5) arrayList.get(i4)).w;
                        int length = ho5Var.M.length;
                        for (int i6 = 0; i6 < length; i6++) {
                            if (ho5Var.e0[i6] && ho5Var.M[i6].E() == i5) {
                                break loop0;
                            }
                        }
                        i4++;
                    }
                    smc.Y(0, i4, arrayList);
                    hn5 hn5Var = (hn5) arrayList.get(0);
                    is4 is4Var2 = hn5Var.d;
                    if (!is4Var2.equals(ho5Var.X)) {
                        ho5Var.w.i(ho5Var.b, is4Var2, hn5Var.e, hn5Var.f, hn5Var.h);
                    }
                    ho5Var.X = is4Var2;
                }
                if (arrayList.isEmpty() || ((hn5) arrayList.get(0)).h()) {
                    int F = ho5Var.M[i2].F(rq4Var, nc3Var, i, ho5Var.k0);
                    if (F == -5) {
                        is4 is4Var3 = (is4) rq4Var.c;
                        is4Var3.getClass();
                        if (i2 == ho5Var.S) {
                            int b = j1f.b(ho5Var.M[i2].E());
                            while (i3 < arrayList.size() && ((hn5) arrayList.get(i3)).w != b) {
                                i3++;
                            }
                            if (i3 < arrayList.size()) {
                                is4Var = ((hn5) arrayList.get(i3)).d;
                            } else {
                                is4Var = ho5Var.W;
                                is4Var.getClass();
                            }
                            is4Var3 = is4Var3.d(is4Var);
                        }
                        rq4Var.c = is4Var3;
                    }
                    return F;
                }
            }
        }
        return -3;
    }
}
