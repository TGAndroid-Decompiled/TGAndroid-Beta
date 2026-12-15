package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class pya extends y9f {
    public final p68 a = new p68();
    public final nf1 b = new nf1();
    public u2c c;

    @Override
    public final hm7 b(jm7 jm7Var, ByteBuffer byteBuffer) {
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
        u2c u2cVar = this.c;
        if (u2cVar == null || jm7Var.r != u2cVar.e()) {
            u2c u2cVar2 = new u2c(jm7Var.e);
            this.c = u2cVar2;
            u2cVar2.a(jm7Var.e - jm7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        p68 p68Var = this.a;
        p68Var.L(limit, array);
        nf1 nf1Var = this.b;
        nf1Var.j(limit, array);
        nf1Var.n(39);
        long f = (nf1Var.f(1) << 32) | nf1Var.f(32);
        nf1Var.n(20);
        int f2 = nf1Var.f(12);
        int f3 = nf1Var.f(8);
        p68Var.O(14);
        if (f3 != 0) {
            if (f3 != 255) {
                if (f3 != 4) {
                    if (f3 != 5) {
                        if (f3 != 6) {
                            obj = null;
                        } else {
                            u2c u2cVar3 = this.c;
                            long d = ow8.d(f, p68Var);
                            obj = new ow8(d, u2cVar3.b(d), (byte) 1);
                        }
                    } else {
                        u2c u2cVar4 = this.c;
                        p68Var.C();
                        if ((p68Var.A() & 128) != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        List list = Collections.EMPTY_LIST;
                        if (!z4) {
                            int A = p68Var.A();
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
                                j2 = ow8.d(f, p68Var);
                            } else {
                                j2 = -9223372036854775807L;
                            }
                            if (!z5) {
                                int A2 = p68Var.A();
                                ArrayList arrayList = new ArrayList(A2);
                                for (int i = 0; i < A2; i++) {
                                    p68Var.A();
                                    if (!z7) {
                                        j3 = ow8.d(f, p68Var);
                                    } else {
                                        j3 = -9223372036854775807L;
                                    }
                                    u2cVar4.b(j3);
                                    arrayList.add(new Object());
                                }
                                list = arrayList;
                            }
                            if (z6) {
                                p68Var.A();
                                p68Var.C();
                            }
                            p68Var.H();
                            p68Var.A();
                            p68Var.A();
                            j = j2;
                        } else {
                            j = -9223372036854775807L;
                        }
                        obj = new qya(j, u2cVar4.b(j), list);
                    }
                } else {
                    int A3 = p68Var.A();
                    ArrayList arrayList2 = new ArrayList(A3);
                    for (int i2 = 0; i2 < A3; i2++) {
                        p68Var.C();
                        if ((p68Var.A() & 128) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ArrayList arrayList3 = new ArrayList();
                        if (!z) {
                            int A4 = p68Var.A();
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
                                p68Var.C();
                            } else {
                                int A5 = p68Var.A();
                                ArrayList arrayList4 = new ArrayList(A5);
                                for (int i3 = 0; i3 < A5; i3++) {
                                    p68Var.A();
                                    p68Var.C();
                                    arrayList4.add(new oef((byte) 26));
                                }
                                arrayList3 = arrayList4;
                            }
                            if (z3) {
                                p68Var.A();
                                p68Var.C();
                            }
                            p68Var.H();
                            p68Var.A();
                            p68Var.A();
                        }
                        arrayList2.add(new uz8(arrayList3));
                    }
                    obj = new sya(arrayList2);
                }
            } else {
                long C = p68Var.C();
                int i4 = f2 - 4;
                p68Var.k(0, i4, new byte[i4]);
                obj = new ow8(C, f, (byte) 0);
            }
        } else {
            obj = new Object();
        }
        if (obj == null) {
            return new hm7(new fm7[0]);
        }
        return new hm7(obj);
    }
}
