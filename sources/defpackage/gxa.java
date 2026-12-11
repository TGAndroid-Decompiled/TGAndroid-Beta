package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class gxa extends c8f {
    public final o58 a = new o58();
    public final jf1 b = new jf1();
    public d1c c;

    @Override
    public final kl7 b(ml7 ml7Var, ByteBuffer byteBuffer) {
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
        d1c d1cVar = this.c;
        if (d1cVar == null || ml7Var.r != d1cVar.e()) {
            d1c d1cVar2 = new d1c(ml7Var.e);
            this.c = d1cVar2;
            d1cVar2.a(ml7Var.e - ml7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        o58 o58Var = this.a;
        o58Var.L(limit, array);
        jf1 jf1Var = this.b;
        jf1Var.j(limit, array);
        jf1Var.n(39);
        long f = (jf1Var.f(1) << 32) | jf1Var.f(32);
        jf1Var.n(20);
        int f2 = jf1Var.f(12);
        int f3 = jf1Var.f(8);
        o58Var.O(14);
        if (f3 != 0) {
            if (f3 != 255) {
                if (f3 != 4) {
                    if (f3 != 5) {
                        if (f3 != 6) {
                            obj = null;
                        } else {
                            d1c d1cVar3 = this.c;
                            long d = pv8.d(f, o58Var);
                            obj = new pv8(d, d1cVar3.b(d), (byte) 1);
                        }
                    } else {
                        d1c d1cVar4 = this.c;
                        o58Var.C();
                        if ((o58Var.A() & 128) != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        List list = Collections.EMPTY_LIST;
                        if (!z4) {
                            int A = o58Var.A();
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
                                j2 = pv8.d(f, o58Var);
                            } else {
                                j2 = -9223372036854775807L;
                            }
                            if (!z5) {
                                int A2 = o58Var.A();
                                ArrayList arrayList = new ArrayList(A2);
                                for (int i = 0; i < A2; i++) {
                                    o58Var.A();
                                    if (!z7) {
                                        j3 = pv8.d(f, o58Var);
                                    } else {
                                        j3 = -9223372036854775807L;
                                    }
                                    d1cVar4.b(j3);
                                    arrayList.add(new Object());
                                }
                                list = arrayList;
                            }
                            if (z6) {
                                o58Var.A();
                                o58Var.C();
                            }
                            o58Var.H();
                            o58Var.A();
                            o58Var.A();
                            j = j2;
                        } else {
                            j = -9223372036854775807L;
                        }
                        obj = new hxa(j, d1cVar4.b(j), list);
                    }
                } else {
                    int A3 = o58Var.A();
                    ArrayList arrayList2 = new ArrayList(A3);
                    for (int i2 = 0; i2 < A3; i2++) {
                        o58Var.C();
                        if ((o58Var.A() & 128) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ArrayList arrayList3 = new ArrayList();
                        if (!z) {
                            int A4 = o58Var.A();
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
                                o58Var.C();
                            } else {
                                int A5 = o58Var.A();
                                ArrayList arrayList4 = new ArrayList(A5);
                                for (int i3 = 0; i3 < A5; i3++) {
                                    o58Var.A();
                                    o58Var.C();
                                    arrayList4.add(new wcf((byte) 26));
                                }
                                arrayList3 = arrayList4;
                            }
                            if (z3) {
                                o58Var.A();
                                o58Var.C();
                            }
                            o58Var.H();
                            o58Var.A();
                            o58Var.A();
                        }
                        arrayList2.add(new tf8(arrayList3));
                    }
                    obj = new jxa(arrayList2);
                }
            } else {
                long C = o58Var.C();
                int i4 = f2 - 4;
                o58Var.k(0, i4, new byte[i4]);
                obj = new pv8(C, f, (byte) 0);
            }
        } else {
            obj = new Object();
        }
        if (obj == null) {
            return new kl7(new il7[0]);
        }
        return new kl7(obj);
    }
}
