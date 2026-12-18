package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class r6b extends clf {
    public final jd8 a = new jd8();
    public final eg1 b = new eg1();
    public pbc c;

    @Override
    public final es7 b(gs7 gs7Var, ByteBuffer byteBuffer) {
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
        pbc pbcVar = this.c;
        if (pbcVar == null || gs7Var.r != pbcVar.e()) {
            pbc pbcVar2 = new pbc(gs7Var.e);
            this.c = pbcVar2;
            pbcVar2.a(gs7Var.e - gs7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        jd8 jd8Var = this.a;
        jd8Var.L(limit, array);
        eg1 eg1Var = this.b;
        eg1Var.j(limit, array);
        eg1Var.n(39);
        long f = (eg1Var.f(1) << 32) | eg1Var.f(32);
        eg1Var.n(20);
        int f2 = eg1Var.f(12);
        int f3 = eg1Var.f(8);
        jd8Var.O(14);
        if (f3 != 0) {
            if (f3 != 255) {
                if (f3 != 4) {
                    if (f3 != 5) {
                        if (f3 != 6) {
                            obj = null;
                        } else {
                            pbc pbcVar3 = this.c;
                            long d = n39.d(f, jd8Var);
                            obj = new n39(d, pbcVar3.b(d), (byte) 1);
                        }
                    } else {
                        pbc pbcVar4 = this.c;
                        jd8Var.C();
                        if ((jd8Var.A() & 128) != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        List list = Collections.EMPTY_LIST;
                        if (!z4) {
                            int A = jd8Var.A();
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
                                j2 = n39.d(f, jd8Var);
                            } else {
                                j2 = -9223372036854775807L;
                            }
                            if (!z5) {
                                int A2 = jd8Var.A();
                                ArrayList arrayList = new ArrayList(A2);
                                for (int i = 0; i < A2; i++) {
                                    jd8Var.A();
                                    if (!z7) {
                                        j3 = n39.d(f, jd8Var);
                                    } else {
                                        j3 = -9223372036854775807L;
                                    }
                                    pbcVar4.b(j3);
                                    arrayList.add(new Object());
                                }
                                list = arrayList;
                            }
                            if (z6) {
                                jd8Var.A();
                                jd8Var.C();
                            }
                            jd8Var.H();
                            jd8Var.A();
                            jd8Var.A();
                            j = j2;
                        } else {
                            j = -9223372036854775807L;
                        }
                        obj = new s6b(j, pbcVar4.b(j), list);
                    }
                } else {
                    int A3 = jd8Var.A();
                    ArrayList arrayList2 = new ArrayList(A3);
                    for (int i2 = 0; i2 < A3; i2++) {
                        jd8Var.C();
                        if ((jd8Var.A() & 128) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ArrayList arrayList3 = new ArrayList();
                        if (!z) {
                            int A4 = jd8Var.A();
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
                                jd8Var.C();
                            } else {
                                int A5 = jd8Var.A();
                                ArrayList arrayList4 = new ArrayList(A5);
                                for (int i3 = 0; i3 < A5; i3++) {
                                    jd8Var.A();
                                    jd8Var.C();
                                    arrayList4.add(new Object());
                                }
                                arrayList3 = arrayList4;
                            }
                            if (z3) {
                                jd8Var.A();
                                jd8Var.C();
                            }
                            jd8Var.H();
                            jd8Var.A();
                            jd8Var.A();
                        }
                        arrayList2.add(new jg1(arrayList3));
                    }
                    obj = new u6b(arrayList2);
                }
            } else {
                long C = jd8Var.C();
                int i4 = f2 - 4;
                jd8Var.k(0, i4, new byte[i4]);
                obj = new n39(C, f, (byte) 0);
            }
        } else {
            obj = new Object();
        }
        if (obj == null) {
            return new es7(new cs7[0]);
        }
        return new es7(obj);
    }
}
