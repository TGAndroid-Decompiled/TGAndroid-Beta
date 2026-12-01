package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class cua extends v4f {
    public final n28 a = new n28();
    public final ne1 b = new ne1();
    public zxb c;

    @Override
    public final gj7 b(ij7 ij7Var, ByteBuffer byteBuffer) {
        Object obj;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        long j;
        boolean z5;
        boolean z6;
        boolean z7;
        long j2;
        long j3;
        zxb zxbVar = this.c;
        if (zxbVar == null || ij7Var.r != zxbVar.e()) {
            zxb zxbVar2 = new zxb(ij7Var.e);
            this.c = zxbVar2;
            zxbVar2.a(ij7Var.e - ij7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        n28 n28Var = this.a;
        n28Var.L(limit, array);
        ne1 ne1Var = this.b;
        ne1Var.j(limit, array);
        ne1Var.n(39);
        long f = (ne1Var.f(1) << 32) | ne1Var.f(32);
        ne1Var.n(20);
        int f2 = ne1Var.f(12);
        int f3 = ne1Var.f(8);
        n28Var.O(14);
        if (f3 != 0) {
            if (f3 != 255) {
                if (f3 != 4) {
                    if (f3 != 5) {
                        if (f3 != 6) {
                            obj = null;
                        } else {
                            zxb zxbVar3 = this.c;
                            long d = ps8.d(f, n28Var);
                            obj = new ps8(d, zxbVar3.b(d), (byte) 1);
                        }
                    } else {
                        zxb zxbVar4 = this.c;
                        n28Var.C();
                        if ((n28Var.A() & 128) != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        List list = Collections.EMPTY_LIST;
                        if (!z4) {
                            int A = n28Var.A();
                            if ((A & 64) != 0) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if ((A & 32) != 0) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if ((A & 16) != 0) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (z5 && !z7) {
                                j2 = ps8.d(f, n28Var);
                            } else {
                                j2 = -9223372036854775807L;
                            }
                            if (!z5) {
                                int A2 = n28Var.A();
                                ArrayList arrayList = new ArrayList(A2);
                                for (int i = 0; i < A2; i++) {
                                    n28Var.A();
                                    if (!z7) {
                                        j3 = ps8.d(f, n28Var);
                                    } else {
                                        j3 = -9223372036854775807L;
                                    }
                                    zxbVar4.b(j3);
                                    arrayList.add(new Object());
                                }
                                list = arrayList;
                            }
                            if (z6) {
                                n28Var.A();
                                n28Var.C();
                            }
                            n28Var.H();
                            n28Var.A();
                            n28Var.A();
                            j = j2;
                        } else {
                            j = -9223372036854775807L;
                        }
                        obj = new dua(j, zxbVar4.b(j), list);
                    }
                } else {
                    int A3 = n28Var.A();
                    ArrayList arrayList2 = new ArrayList(A3);
                    for (int i2 = 0; i2 < A3; i2++) {
                        n28Var.C();
                        if ((n28Var.A() & 128) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ArrayList arrayList3 = new ArrayList();
                        if (!z) {
                            int A4 = n28Var.A();
                            if ((A4 & 64) != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if ((A4 & 32) != 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (z2) {
                                n28Var.C();
                            } else {
                                int A5 = n28Var.A();
                                ArrayList arrayList4 = new ArrayList(A5);
                                for (int i3 = 0; i3 < A5; i3++) {
                                    n28Var.A();
                                    n28Var.C();
                                    arrayList4.add(new r9f((byte) 26));
                                }
                                arrayList3 = arrayList4;
                            }
                            if (z3) {
                                n28Var.A();
                                n28Var.C();
                            }
                            n28Var.H();
                            n28Var.A();
                            n28Var.A();
                        }
                        arrayList2.add(new bc9(arrayList3));
                    }
                    obj = new fua(arrayList2);
                }
            } else {
                long C = n28Var.C();
                int i4 = f2 - 4;
                n28Var.k(0, i4, new byte[i4]);
                obj = new ps8(C, f, (byte) 0);
            }
        } else {
            obj = new Object();
        }
        if (obj == null) {
            return new gj7(new ej7[0]);
        }
        return new gj7(obj);
    }
}
