package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class t0b extends qdf {
    public final m88 a = new m88();
    public final jf1 b = new jf1();
    public w5c c;

    @Override
    public final pn7 b(rn7 rn7Var, ByteBuffer byteBuffer) {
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
        w5c w5cVar = this.c;
        if (w5cVar == null || rn7Var.r != w5cVar.e()) {
            w5c w5cVar2 = new w5c(rn7Var.e);
            this.c = w5cVar2;
            w5cVar2.a(rn7Var.e - rn7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        m88 m88Var = this.a;
        m88Var.L(limit, array);
        jf1 jf1Var = this.b;
        jf1Var.j(limit, array);
        jf1Var.n(39);
        long f = (jf1Var.f(1) << 32) | jf1Var.f(32);
        jf1Var.n(20);
        int f2 = jf1Var.f(12);
        int f3 = jf1Var.f(8);
        m88Var.O(14);
        if (f3 != 0) {
            if (f3 != 255) {
                if (f3 != 4) {
                    if (f3 != 5) {
                        if (f3 != 6) {
                            obj = null;
                        } else {
                            w5c w5cVar3 = this.c;
                            long d = jy8.d(f, m88Var);
                            obj = new jy8(d, w5cVar3.b(d), (byte) 1);
                        }
                    } else {
                        w5c w5cVar4 = this.c;
                        m88Var.C();
                        if ((m88Var.A() & 128) != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        List list = Collections.EMPTY_LIST;
                        if (!z4) {
                            int A = m88Var.A();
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
                                j2 = jy8.d(f, m88Var);
                            } else {
                                j2 = -9223372036854775807L;
                            }
                            if (!z5) {
                                int A2 = m88Var.A();
                                ArrayList arrayList = new ArrayList(A2);
                                for (int i = 0; i < A2; i++) {
                                    m88Var.A();
                                    if (!z7) {
                                        j3 = jy8.d(f, m88Var);
                                    } else {
                                        j3 = -9223372036854775807L;
                                    }
                                    w5cVar4.b(j3);
                                    arrayList.add(new Object());
                                }
                                list = arrayList;
                            }
                            if (z6) {
                                m88Var.A();
                                m88Var.C();
                            }
                            m88Var.H();
                            m88Var.A();
                            m88Var.A();
                            j = j2;
                        } else {
                            j = -9223372036854775807L;
                        }
                        obj = new u0b(j, w5cVar4.b(j), list);
                    }
                } else {
                    int A3 = m88Var.A();
                    ArrayList arrayList2 = new ArrayList(A3);
                    for (int i2 = 0; i2 < A3; i2++) {
                        m88Var.C();
                        if ((m88Var.A() & 128) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ArrayList arrayList3 = new ArrayList();
                        if (!z) {
                            int A4 = m88Var.A();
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
                                m88Var.C();
                            } else {
                                int A5 = m88Var.A();
                                ArrayList arrayList4 = new ArrayList(A5);
                                for (int i3 = 0; i3 < A5; i3++) {
                                    m88Var.A();
                                    m88Var.C();
                                    arrayList4.add(new kif((byte) 26));
                                }
                                arrayList3 = arrayList4;
                            }
                            if (z3) {
                                m88Var.A();
                                m88Var.C();
                            }
                            m88Var.H();
                            m88Var.A();
                            m88Var.A();
                        }
                        arrayList2.add(new of1(arrayList3));
                    }
                    obj = new w0b(arrayList2);
                }
            } else {
                long C = m88Var.C();
                int i4 = f2 - 4;
                m88Var.k(0, i4, new byte[i4]);
                obj = new jy8(C, f, (byte) 0);
            }
        } else {
            obj = new Object();
        }
        if (obj == null) {
            return new pn7(new nn7[0]);
        }
        return new pn7(obj);
    }
}
