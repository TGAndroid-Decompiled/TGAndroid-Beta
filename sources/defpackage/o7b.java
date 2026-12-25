package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class o7b extends hmf {
    public final yd8 a = new yd8();
    public final bh1 b = new bh1();
    public kcc c;

    @Override
    public final ct7 b(et7 et7Var, ByteBuffer byteBuffer) {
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
        kcc kccVar = this.c;
        if (kccVar == null || et7Var.r != kccVar.e()) {
            kcc kccVar2 = new kcc(et7Var.e);
            this.c = kccVar2;
            kccVar2.a(et7Var.e - et7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        yd8 yd8Var = this.a;
        yd8Var.L(limit, array);
        bh1 bh1Var = this.b;
        bh1Var.j(limit, array);
        bh1Var.n(39);
        long f = (bh1Var.f(1) << 32) | bh1Var.f(32);
        bh1Var.n(20);
        int f2 = bh1Var.f(12);
        int f3 = bh1Var.f(8);
        yd8Var.O(14);
        if (f3 != 0) {
            if (f3 != 255) {
                if (f3 != 4) {
                    if (f3 != 5) {
                        if (f3 != 6) {
                            obj = null;
                        } else {
                            kcc kccVar3 = this.c;
                            long d = b49.d(f, yd8Var);
                            obj = new b49(d, kccVar3.b(d), (byte) 1);
                        }
                    } else {
                        kcc kccVar4 = this.c;
                        yd8Var.C();
                        if ((yd8Var.A() & 128) != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        List list = Collections.EMPTY_LIST;
                        if (!z4) {
                            int A = yd8Var.A();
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
                                j2 = b49.d(f, yd8Var);
                            } else {
                                j2 = -9223372036854775807L;
                            }
                            if (!z5) {
                                int A2 = yd8Var.A();
                                ArrayList arrayList = new ArrayList(A2);
                                for (int i = 0; i < A2; i++) {
                                    yd8Var.A();
                                    if (!z7) {
                                        j3 = b49.d(f, yd8Var);
                                    } else {
                                        j3 = -9223372036854775807L;
                                    }
                                    kccVar4.b(j3);
                                    arrayList.add(new Object());
                                }
                                list = arrayList;
                            }
                            if (z6) {
                                yd8Var.A();
                                yd8Var.C();
                            }
                            yd8Var.H();
                            yd8Var.A();
                            yd8Var.A();
                            j = j2;
                        } else {
                            j = -9223372036854775807L;
                        }
                        obj = new p7b(j, kccVar4.b(j), list);
                    }
                } else {
                    int A3 = yd8Var.A();
                    ArrayList arrayList2 = new ArrayList(A3);
                    for (int i2 = 0; i2 < A3; i2++) {
                        yd8Var.C();
                        if ((yd8Var.A() & 128) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ArrayList arrayList3 = new ArrayList();
                        if (!z) {
                            int A4 = yd8Var.A();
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
                                yd8Var.C();
                            } else {
                                int A5 = yd8Var.A();
                                ArrayList arrayList4 = new ArrayList(A5);
                                for (int i3 = 0; i3 < A5; i3++) {
                                    yd8Var.A();
                                    yd8Var.C();
                                    arrayList4.add(new Object());
                                }
                                arrayList3 = arrayList4;
                            }
                            if (z3) {
                                yd8Var.A();
                                yd8Var.C();
                            }
                            yd8Var.H();
                            yd8Var.A();
                            yd8Var.A();
                        }
                        arrayList2.add(new r29(arrayList3));
                    }
                    obj = new r7b(arrayList2);
                }
            } else {
                long C = yd8Var.C();
                int i4 = f2 - 4;
                yd8Var.k(0, i4, new byte[i4]);
                obj = new b49(C, f, (byte) 0);
            }
        } else {
            obj = new Object();
        }
        if (obj == null) {
            return new ct7(new at7[0]);
        }
        return new ct7(obj);
    }
}
