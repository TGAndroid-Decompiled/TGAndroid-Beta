package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class tya extends kaf {
    public final t68 a = new t68();
    public final nf1 b = new nf1();
    public e3c c;

    @Override
    public final lm7 b(nm7 nm7Var, ByteBuffer byteBuffer) {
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
        e3c e3cVar = this.c;
        if (e3cVar == null || nm7Var.r != e3cVar.e()) {
            e3c e3cVar2 = new e3c(nm7Var.e);
            this.c = e3cVar2;
            e3cVar2.a(nm7Var.e - nm7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        t68 t68Var = this.a;
        t68Var.L(limit, array);
        nf1 nf1Var = this.b;
        nf1Var.j(limit, array);
        nf1Var.n(39);
        long f = (nf1Var.f(1) << 32) | nf1Var.f(32);
        nf1Var.n(20);
        int f2 = nf1Var.f(12);
        int f3 = nf1Var.f(8);
        t68Var.O(14);
        if (f3 != 0) {
            if (f3 != 255) {
                if (f3 != 4) {
                    if (f3 != 5) {
                        if (f3 != 6) {
                            obj = null;
                        } else {
                            e3c e3cVar3 = this.c;
                            long d = sw8.d(f, t68Var);
                            obj = new sw8(d, e3cVar3.b(d), (byte) 1);
                        }
                    } else {
                        e3c e3cVar4 = this.c;
                        t68Var.C();
                        if ((t68Var.A() & 128) != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        List list = Collections.EMPTY_LIST;
                        if (!z4) {
                            int A = t68Var.A();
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
                                j2 = sw8.d(f, t68Var);
                            } else {
                                j2 = -9223372036854775807L;
                            }
                            if (!z5) {
                                int A2 = t68Var.A();
                                ArrayList arrayList = new ArrayList(A2);
                                for (int i = 0; i < A2; i++) {
                                    t68Var.A();
                                    if (!z7) {
                                        j3 = sw8.d(f, t68Var);
                                    } else {
                                        j3 = -9223372036854775807L;
                                    }
                                    e3cVar4.b(j3);
                                    arrayList.add(new Object());
                                }
                                list = arrayList;
                            }
                            if (z6) {
                                t68Var.A();
                                t68Var.C();
                            }
                            t68Var.H();
                            t68Var.A();
                            t68Var.A();
                            j = j2;
                        } else {
                            j = -9223372036854775807L;
                        }
                        obj = new uya(j, e3cVar4.b(j), list);
                    }
                } else {
                    int A3 = t68Var.A();
                    ArrayList arrayList2 = new ArrayList(A3);
                    for (int i2 = 0; i2 < A3; i2++) {
                        t68Var.C();
                        if ((t68Var.A() & 128) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ArrayList arrayList3 = new ArrayList();
                        if (!z) {
                            int A4 = t68Var.A();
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
                                t68Var.C();
                            } else {
                                int A5 = t68Var.A();
                                ArrayList arrayList4 = new ArrayList(A5);
                                for (int i3 = 0; i3 < A5; i3++) {
                                    t68Var.A();
                                    t68Var.C();
                                    arrayList4.add(new aff((byte) 26));
                                }
                                arrayList3 = arrayList4;
                            }
                            if (z3) {
                                t68Var.A();
                                t68Var.C();
                            }
                            t68Var.H();
                            t68Var.A();
                            t68Var.A();
                        }
                        arrayList2.add(new a09(arrayList3));
                    }
                    obj = new wya(arrayList2);
                }
            } else {
                long C = t68Var.C();
                int i4 = f2 - 4;
                t68Var.k(0, i4, new byte[i4]);
                obj = new sw8(C, f, (byte) 0);
            }
        } else {
            obj = new Object();
        }
        if (obj == null) {
            return new lm7(new jm7[0]);
        }
        return new lm7(obj);
    }
}
