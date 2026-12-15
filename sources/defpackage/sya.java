package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class sya extends iaf {
    public final s68 a = new s68();
    public final nf1 b = new nf1();
    public c3c c;

    @Override
    public final km7 b(mm7 mm7Var, ByteBuffer byteBuffer) {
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
        c3c c3cVar = this.c;
        if (c3cVar == null || mm7Var.r != c3cVar.e()) {
            c3c c3cVar2 = new c3c(mm7Var.e);
            this.c = c3cVar2;
            c3cVar2.a(mm7Var.e - mm7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        s68 s68Var = this.a;
        s68Var.L(limit, array);
        nf1 nf1Var = this.b;
        nf1Var.j(limit, array);
        nf1Var.n(39);
        long f = (nf1Var.f(1) << 32) | nf1Var.f(32);
        nf1Var.n(20);
        int f2 = nf1Var.f(12);
        int f3 = nf1Var.f(8);
        s68Var.O(14);
        if (f3 != 0) {
            if (f3 != 255) {
                if (f3 != 4) {
                    if (f3 != 5) {
                        if (f3 != 6) {
                            obj = null;
                        } else {
                            c3c c3cVar3 = this.c;
                            long d = rw8.d(f, s68Var);
                            obj = new rw8(d, c3cVar3.b(d), (byte) 1);
                        }
                    } else {
                        c3c c3cVar4 = this.c;
                        s68Var.C();
                        if ((s68Var.A() & 128) != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        List list = Collections.EMPTY_LIST;
                        if (!z4) {
                            int A = s68Var.A();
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
                                j2 = rw8.d(f, s68Var);
                            } else {
                                j2 = -9223372036854775807L;
                            }
                            if (!z5) {
                                int A2 = s68Var.A();
                                ArrayList arrayList = new ArrayList(A2);
                                for (int i = 0; i < A2; i++) {
                                    s68Var.A();
                                    if (!z7) {
                                        j3 = rw8.d(f, s68Var);
                                    } else {
                                        j3 = -9223372036854775807L;
                                    }
                                    c3cVar4.b(j3);
                                    arrayList.add(new Object());
                                }
                                list = arrayList;
                            }
                            if (z6) {
                                s68Var.A();
                                s68Var.C();
                            }
                            s68Var.H();
                            s68Var.A();
                            s68Var.A();
                            j = j2;
                        } else {
                            j = -9223372036854775807L;
                        }
                        obj = new tya(j, c3cVar4.b(j), list);
                    }
                } else {
                    int A3 = s68Var.A();
                    ArrayList arrayList2 = new ArrayList(A3);
                    for (int i2 = 0; i2 < A3; i2++) {
                        s68Var.C();
                        if ((s68Var.A() & 128) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ArrayList arrayList3 = new ArrayList();
                        if (!z) {
                            int A4 = s68Var.A();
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
                                s68Var.C();
                            } else {
                                int A5 = s68Var.A();
                                ArrayList arrayList4 = new ArrayList(A5);
                                for (int i3 = 0; i3 < A5; i3++) {
                                    s68Var.A();
                                    s68Var.C();
                                    arrayList4.add(new yef((byte) 26));
                                }
                                arrayList3 = arrayList4;
                            }
                            if (z3) {
                                s68Var.A();
                                s68Var.C();
                            }
                            s68Var.H();
                            s68Var.A();
                            s68Var.A();
                        }
                        arrayList2.add(new zz8(arrayList3));
                    }
                    obj = new vya(arrayList2);
                }
            } else {
                long C = s68Var.C();
                int i4 = f2 - 4;
                s68Var.k(0, i4, new byte[i4]);
                obj = new rw8(C, f, (byte) 0);
            }
        } else {
            obj = new Object();
        }
        if (obj == null) {
            return new km7(new im7[0]);
        }
        return new km7(obj);
    }
}
