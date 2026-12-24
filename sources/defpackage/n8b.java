package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class n8b extends pnf {
    public final ye8 a = new ye8();
    public final dh1 b = new dh1();
    public udc c;

    @Override
    public final qt7 b(st7 st7Var, ByteBuffer byteBuffer) {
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
        udc udcVar = this.c;
        if (udcVar == null || st7Var.r != udcVar.e()) {
            udc udcVar2 = new udc(st7Var.e);
            this.c = udcVar2;
            udcVar2.a(st7Var.e - st7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        ye8 ye8Var = this.a;
        ye8Var.L(limit, array);
        dh1 dh1Var = this.b;
        dh1Var.j(limit, array);
        dh1Var.n(39);
        long f = (dh1Var.f(1) << 32) | dh1Var.f(32);
        dh1Var.n(20);
        int f2 = dh1Var.f(12);
        int f3 = dh1Var.f(8);
        ye8Var.O(14);
        if (f3 != 0) {
            if (f3 != 255) {
                if (f3 != 4) {
                    if (f3 != 5) {
                        if (f3 != 6) {
                            obj = null;
                        } else {
                            udc udcVar3 = this.c;
                            long d = a59.d(f, ye8Var);
                            obj = new a59(d, udcVar3.b(d), (byte) 1);
                        }
                    } else {
                        udc udcVar4 = this.c;
                        ye8Var.C();
                        if ((ye8Var.A() & 128) != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        List list = Collections.EMPTY_LIST;
                        if (!z4) {
                            int A = ye8Var.A();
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
                                j2 = a59.d(f, ye8Var);
                            } else {
                                j2 = -9223372036854775807L;
                            }
                            if (!z5) {
                                int A2 = ye8Var.A();
                                ArrayList arrayList = new ArrayList(A2);
                                for (int i = 0; i < A2; i++) {
                                    ye8Var.A();
                                    if (!z7) {
                                        j3 = a59.d(f, ye8Var);
                                    } else {
                                        j3 = -9223372036854775807L;
                                    }
                                    udcVar4.b(j3);
                                    arrayList.add(new Object());
                                }
                                list = arrayList;
                            }
                            if (z6) {
                                ye8Var.A();
                                ye8Var.C();
                            }
                            ye8Var.H();
                            ye8Var.A();
                            ye8Var.A();
                            j = j2;
                        } else {
                            j = -9223372036854775807L;
                        }
                        obj = new o8b(j, udcVar4.b(j), list);
                    }
                } else {
                    int A3 = ye8Var.A();
                    ArrayList arrayList2 = new ArrayList(A3);
                    for (int i2 = 0; i2 < A3; i2++) {
                        ye8Var.C();
                        if ((ye8Var.A() & 128) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ArrayList arrayList3 = new ArrayList();
                        if (!z) {
                            int A4 = ye8Var.A();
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
                                ye8Var.C();
                            } else {
                                int A5 = ye8Var.A();
                                ArrayList arrayList4 = new ArrayList(A5);
                                for (int i3 = 0; i3 < A5; i3++) {
                                    ye8Var.A();
                                    ye8Var.C();
                                    arrayList4.add(new Object());
                                }
                                arrayList3 = arrayList4;
                            }
                            if (z3) {
                                ye8Var.A();
                                ye8Var.C();
                            }
                            ye8Var.H();
                            ye8Var.A();
                            ye8Var.A();
                        }
                        arrayList2.add(new r39(arrayList3));
                    }
                    obj = new q8b(arrayList2);
                }
            } else {
                long C = ye8Var.C();
                int i4 = f2 - 4;
                ye8Var.k(0, i4, new byte[i4]);
                obj = new a59(C, f, (byte) 0);
            }
        } else {
            obj = new Object();
        }
        if (obj == null) {
            return new qt7(new ot7[0]);
        }
        return new qt7(obj);
    }
}
