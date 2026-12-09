package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class mxa extends l8f {
    public final z58 a = new z58();
    public final kf1 b = new kf1();
    public i1c c;

    @Override
    public final xl7 b(zl7 zl7Var, ByteBuffer byteBuffer) {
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
        i1c i1cVar = this.c;
        if (i1cVar == null || zl7Var.r != i1cVar.e()) {
            i1c i1cVar2 = new i1c(zl7Var.e);
            this.c = i1cVar2;
            i1cVar2.a(zl7Var.e - zl7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        z58 z58Var = this.a;
        z58Var.L(limit, array);
        kf1 kf1Var = this.b;
        kf1Var.j(limit, array);
        kf1Var.n(39);
        long f = (kf1Var.f(1) << 32) | kf1Var.f(32);
        kf1Var.n(20);
        int f2 = kf1Var.f(12);
        int f3 = kf1Var.f(8);
        z58Var.O(14);
        if (f3 != 0) {
            if (f3 != 255) {
                if (f3 != 4) {
                    if (f3 != 5) {
                        if (f3 != 6) {
                            obj = null;
                        } else {
                            i1c i1cVar3 = this.c;
                            long d = yv8.d(f, z58Var);
                            obj = new yv8(d, i1cVar3.b(d), (byte) 1);
                        }
                    } else {
                        i1c i1cVar4 = this.c;
                        z58Var.C();
                        if ((z58Var.A() & 128) != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        List list = Collections.EMPTY_LIST;
                        if (!z4) {
                            int A = z58Var.A();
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
                                j2 = yv8.d(f, z58Var);
                            } else {
                                j2 = -9223372036854775807L;
                            }
                            if (!z5) {
                                int A2 = z58Var.A();
                                ArrayList arrayList = new ArrayList(A2);
                                for (int i = 0; i < A2; i++) {
                                    z58Var.A();
                                    if (!z7) {
                                        j3 = yv8.d(f, z58Var);
                                    } else {
                                        j3 = -9223372036854775807L;
                                    }
                                    i1cVar4.b(j3);
                                    arrayList.add(new Object());
                                }
                                list = arrayList;
                            }
                            if (z6) {
                                z58Var.A();
                                z58Var.C();
                            }
                            z58Var.H();
                            z58Var.A();
                            z58Var.A();
                            j = j2;
                        } else {
                            j = -9223372036854775807L;
                        }
                        obj = new nxa(j, i1cVar4.b(j), list);
                    }
                } else {
                    int A3 = z58Var.A();
                    ArrayList arrayList2 = new ArrayList(A3);
                    for (int i2 = 0; i2 < A3; i2++) {
                        z58Var.C();
                        if ((z58Var.A() & 128) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ArrayList arrayList3 = new ArrayList();
                        if (!z) {
                            int A4 = z58Var.A();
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
                                z58Var.C();
                            } else {
                                int A5 = z58Var.A();
                                ArrayList arrayList4 = new ArrayList(A5);
                                for (int i3 = 0; i3 < A5; i3++) {
                                    z58Var.A();
                                    z58Var.C();
                                    arrayList4.add(new edf((byte) 26));
                                }
                                arrayList3 = arrayList4;
                            }
                            if (z3) {
                                z58Var.A();
                                z58Var.C();
                            }
                            z58Var.H();
                            z58Var.A();
                            z58Var.A();
                        }
                        arrayList2.add(new wl8(arrayList3));
                    }
                    obj = new pxa(arrayList2);
                }
            } else {
                long C = z58Var.C();
                int i4 = f2 - 4;
                z58Var.k(0, i4, new byte[i4]);
                obj = new yv8(C, f, (byte) 0);
            }
        } else {
            obj = new Object();
        }
        if (obj == null) {
            return new xl7(new vl7[0]);
        }
        return new xl7(obj);
    }
}
