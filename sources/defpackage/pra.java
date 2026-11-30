package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class pra extends w1f {
    public final b08 a = new b08();
    public final be1 b = new be1();
    public kvb c;

    @Override
    public final ch7 b(eh7 eh7Var, ByteBuffer byteBuffer) {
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
        kvb kvbVar = this.c;
        if (kvbVar == null || eh7Var.r != kvbVar.e()) {
            kvb kvbVar2 = new kvb(eh7Var.e);
            this.c = kvbVar2;
            kvbVar2.a(eh7Var.e - eh7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        b08 b08Var = this.a;
        b08Var.L(limit, array);
        be1 be1Var = this.b;
        be1Var.j(limit, array);
        be1Var.n(39);
        long f = (be1Var.f(1) << 32) | be1Var.f(32);
        be1Var.n(20);
        int f2 = be1Var.f(12);
        int f3 = be1Var.f(8);
        b08Var.O(14);
        if (f3 != 0) {
            if (f3 != 255) {
                if (f3 != 4) {
                    if (f3 != 5) {
                        if (f3 != 6) {
                            obj = null;
                        } else {
                            kvb kvbVar3 = this.c;
                            long d = cq8.d(f, b08Var);
                            obj = new cq8(d, kvbVar3.b(d), (byte) 1);
                        }
                    } else {
                        kvb kvbVar4 = this.c;
                        b08Var.C();
                        if ((b08Var.A() & 128) != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        List list = Collections.EMPTY_LIST;
                        if (!z4) {
                            int A = b08Var.A();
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
                                j2 = cq8.d(f, b08Var);
                            } else {
                                j2 = -9223372036854775807L;
                            }
                            if (!z5) {
                                int A2 = b08Var.A();
                                ArrayList arrayList = new ArrayList(A2);
                                for (int i = 0; i < A2; i++) {
                                    b08Var.A();
                                    if (!z7) {
                                        j3 = cq8.d(f, b08Var);
                                    } else {
                                        j3 = -9223372036854775807L;
                                    }
                                    kvbVar4.b(j3);
                                    arrayList.add(new Object());
                                }
                                list = arrayList;
                            }
                            if (z6) {
                                b08Var.A();
                                b08Var.C();
                            }
                            b08Var.H();
                            b08Var.A();
                            b08Var.A();
                            j = j2;
                        } else {
                            j = -9223372036854775807L;
                        }
                        obj = new qra(j, kvbVar4.b(j), list);
                    }
                } else {
                    int A3 = b08Var.A();
                    ArrayList arrayList2 = new ArrayList(A3);
                    for (int i2 = 0; i2 < A3; i2++) {
                        b08Var.C();
                        if ((b08Var.A() & 128) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ArrayList arrayList3 = new ArrayList();
                        if (!z) {
                            int A4 = b08Var.A();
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
                                b08Var.C();
                            } else {
                                int A5 = b08Var.A();
                                ArrayList arrayList4 = new ArrayList(A5);
                                for (int i3 = 0; i3 < A5; i3++) {
                                    b08Var.A();
                                    b08Var.C();
                                    arrayList4.add(new w6f((byte) 26));
                                }
                                arrayList3 = arrayList4;
                            }
                            if (z3) {
                                b08Var.A();
                                b08Var.C();
                            }
                            b08Var.H();
                            b08Var.A();
                            b08Var.A();
                        }
                        arrayList2.add(new r29(arrayList3));
                    }
                    obj = new sra(arrayList2);
                }
            } else {
                long C = b08Var.C();
                int i4 = f2 - 4;
                b08Var.k(0, i4, new byte[i4]);
                obj = new cq8(C, f, (byte) 0);
            }
        } else {
            obj = new Object();
        }
        if (obj == null) {
            return new ch7(new ah7[0]);
        }
        return new ch7(obj);
    }
}
