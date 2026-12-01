package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class bua extends u4f {
    public final m28 a = new m28();
    public final ne1 b = new ne1();
    public xxb c;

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
        xxb xxbVar = this.c;
        if (xxbVar == null || ij7Var.r != xxbVar.e()) {
            xxb xxbVar2 = new xxb(ij7Var.e);
            this.c = xxbVar2;
            xxbVar2.a(ij7Var.e - ij7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        m28 m28Var = this.a;
        m28Var.L(limit, array);
        ne1 ne1Var = this.b;
        ne1Var.j(limit, array);
        ne1Var.n(39);
        long f = (ne1Var.f(1) << 32) | ne1Var.f(32);
        ne1Var.n(20);
        int f2 = ne1Var.f(12);
        int f3 = ne1Var.f(8);
        m28Var.O(14);
        if (f3 != 0) {
            if (f3 != 255) {
                if (f3 != 4) {
                    if (f3 != 5) {
                        if (f3 != 6) {
                            obj = null;
                        } else {
                            xxb xxbVar3 = this.c;
                            long d = os8.d(f, m28Var);
                            obj = new os8(d, xxbVar3.b(d), (byte) 1);
                        }
                    } else {
                        xxb xxbVar4 = this.c;
                        m28Var.C();
                        if ((m28Var.A() & 128) != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        List list = Collections.EMPTY_LIST;
                        if (!z4) {
                            int A = m28Var.A();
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
                                j2 = os8.d(f, m28Var);
                            } else {
                                j2 = -9223372036854775807L;
                            }
                            if (!z5) {
                                int A2 = m28Var.A();
                                ArrayList arrayList = new ArrayList(A2);
                                for (int i = 0; i < A2; i++) {
                                    m28Var.A();
                                    if (!z7) {
                                        j3 = os8.d(f, m28Var);
                                    } else {
                                        j3 = -9223372036854775807L;
                                    }
                                    xxbVar4.b(j3);
                                    arrayList.add(new Object());
                                }
                                list = arrayList;
                            }
                            if (z6) {
                                m28Var.A();
                                m28Var.C();
                            }
                            m28Var.H();
                            m28Var.A();
                            m28Var.A();
                            j = j2;
                        } else {
                            j = -9223372036854775807L;
                        }
                        obj = new cua(j, xxbVar4.b(j), list);
                    }
                } else {
                    int A3 = m28Var.A();
                    ArrayList arrayList2 = new ArrayList(A3);
                    for (int i2 = 0; i2 < A3; i2++) {
                        m28Var.C();
                        if ((m28Var.A() & 128) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ArrayList arrayList3 = new ArrayList();
                        if (!z) {
                            int A4 = m28Var.A();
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
                                m28Var.C();
                            } else {
                                int A5 = m28Var.A();
                                ArrayList arrayList4 = new ArrayList(A5);
                                for (int i3 = 0; i3 < A5; i3++) {
                                    m28Var.A();
                                    m28Var.C();
                                    arrayList4.add(new q9f((byte) 26));
                                }
                                arrayList3 = arrayList4;
                            }
                            if (z3) {
                                m28Var.A();
                                m28Var.C();
                            }
                            m28Var.H();
                            m28Var.A();
                            m28Var.A();
                        }
                        arrayList2.add(new ac9(arrayList3));
                    }
                    obj = new eua(arrayList2);
                }
            } else {
                long C = m28Var.C();
                int i4 = f2 - 4;
                m28Var.k(0, i4, new byte[i4]);
                obj = new os8(C, f, (byte) 0);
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
