package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
public final class rk5 implements ux9 {
    public final int a;
    public final vk5 b;
    public int c = -1;

    public rk5(vk5 vk5Var, int i) {
        this.b = vk5Var;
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
        y1f.f(z);
        vk5 vk5Var = this.b;
        vk5Var.g();
        vk5Var.b0.getClass();
        int[] iArr = vk5Var.b0;
        int i = this.a;
        int i2 = iArr[i];
        if (i2 == -1) {
            if (vk5Var.a0.contains(vk5Var.Z.a(i))) {
                i2 = -3;
            }
            i2 = -2;
        } else {
            boolean[] zArr = vk5Var.e0;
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
        vk5 vk5Var = this.b;
        if (i != -2) {
            if (i == -1) {
                vk5Var.C();
                return;
            } else if (i != -3) {
                vk5Var.C();
                vk5Var.M[i].C();
                return;
            } else {
                return;
            }
        }
        vk5Var.g();
        throw new IOException(rw6.o("Unable to bind a sample queue to TrackGroup with MIME type ", vk5Var.Z.a(this.a).d[0].t, "."));
    }

    @Override
    public final boolean i() {
        if (this.c != -3) {
            if (c()) {
                int i = this.c;
                vk5 vk5Var = this.b;
                if (vk5Var.z() || !vk5Var.M[i].A(vk5Var.k0)) {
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
            vk5 vk5Var = this.b;
            if (!vk5Var.z()) {
                uk5 uk5Var = vk5Var.M[i];
                int x = uk5Var.x(j, vk5Var.k0);
                ArrayList arrayList = vk5Var.E;
                if (arrayList != null) {
                    if (!arrayList.isEmpty()) {
                        obj = m00.g(1, arrayList);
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
                vj5 vj5Var = (vj5) obj;
                if (vj5Var != null && !vj5Var.h()) {
                    x = Math.min(x, vj5Var.g(i) - uk5Var.v());
                }
                uk5Var.L(x);
                return x;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final int p(jl4 jl4Var, ya3 ya3Var, int i) {
        jq4 jq4Var;
        if (this.c == -3) {
            ya3Var.addFlag(4);
            return -4;
        }
        if (c()) {
            int i2 = this.c;
            vk5 vk5Var = this.b;
            ArrayList arrayList = vk5Var.E;
            if (!vk5Var.z()) {
                int i3 = 0;
                if (!arrayList.isEmpty()) {
                    int i4 = 0;
                    loop0: while (i4 < arrayList.size() - 1) {
                        int i5 = ((vj5) arrayList.get(i4)).w;
                        int length = vk5Var.M.length;
                        for (int i6 = 0; i6 < length; i6++) {
                            if (vk5Var.e0[i6] && vk5Var.M[i6].E() == i5) {
                                break loop0;
                            }
                        }
                        i4++;
                    }
                    mhc.Y(0, i4, arrayList);
                    vj5 vj5Var = (vj5) arrayList.get(0);
                    jq4 jq4Var2 = vj5Var.d;
                    if (!jq4Var2.equals(vk5Var.X)) {
                        vk5Var.w.i(vk5Var.b, jq4Var2, vj5Var.e, vj5Var.f, vj5Var.h);
                    }
                    vk5Var.X = jq4Var2;
                }
                if (arrayList.isEmpty() || ((vj5) arrayList.get(0)).h()) {
                    int F = vk5Var.M[i2].F(jl4Var, ya3Var, i, vk5Var.k0);
                    if (F == -5) {
                        jq4 jq4Var3 = (jq4) jl4Var.c;
                        jq4Var3.getClass();
                        if (i2 == vk5Var.S) {
                            int b = wve.b(vk5Var.M[i2].E());
                            while (i3 < arrayList.size() && ((vj5) arrayList.get(i3)).w != b) {
                                i3++;
                            }
                            if (i3 < arrayList.size()) {
                                jq4Var = ((vj5) arrayList.get(i3)).d;
                            } else {
                                jq4Var = vk5Var.W;
                                jq4Var.getClass();
                            }
                            jq4Var3 = jq4Var3.d(jq4Var);
                        }
                        jl4Var.c = jq4Var3;
                    }
                    return F;
                }
            }
        }
        return -3;
    }
}
