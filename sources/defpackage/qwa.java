package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class qwa extends q7f {
    public final r48 a = new r48();
    public final ef1 b = new ef1();
    public o0c c;

    @Override
    public final rk7 b(tk7 tk7Var, ByteBuffer byteBuffer) {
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
        o0c o0cVar = this.c;
        if (o0cVar == null || tk7Var.r != o0cVar.e()) {
            o0c o0cVar2 = new o0c(tk7Var.e);
            this.c = o0cVar2;
            o0cVar2.a(tk7Var.e - tk7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        r48 r48Var = this.a;
        r48Var.L(limit, array);
        ef1 ef1Var = this.b;
        ef1Var.j(limit, array);
        ef1Var.n(39);
        long f = (ef1Var.f(1) << 32) | ef1Var.f(32);
        ef1Var.n(20);
        int f2 = ef1Var.f(12);
        int f3 = ef1Var.f(8);
        r48Var.O(14);
        if (f3 != 0) {
            if (f3 != 255) {
                if (f3 != 4) {
                    if (f3 != 5) {
                        if (f3 != 6) {
                            obj = null;
                        } else {
                            o0c o0cVar3 = this.c;
                            long d = tu8.d(f, r48Var);
                            obj = new tu8(d, o0cVar3.b(d), (byte) 1);
                        }
                    } else {
                        o0c o0cVar4 = this.c;
                        r48Var.C();
                        if ((r48Var.A() & 128) != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        List list = Collections.EMPTY_LIST;
                        if (!z4) {
                            int A = r48Var.A();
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
                                j2 = tu8.d(f, r48Var);
                            } else {
                                j2 = -9223372036854775807L;
                            }
                            if (!z5) {
                                int A2 = r48Var.A();
                                ArrayList arrayList = new ArrayList(A2);
                                for (int i = 0; i < A2; i++) {
                                    r48Var.A();
                                    if (!z7) {
                                        j3 = tu8.d(f, r48Var);
                                    } else {
                                        j3 = -9223372036854775807L;
                                    }
                                    o0cVar4.b(j3);
                                    arrayList.add(new Object());
                                }
                                list = arrayList;
                            }
                            if (z6) {
                                r48Var.A();
                                r48Var.C();
                            }
                            r48Var.H();
                            r48Var.A();
                            r48Var.A();
                            j = j2;
                        } else {
                            j = -9223372036854775807L;
                        }
                        obj = new rwa(j, o0cVar4.b(j), list);
                    }
                } else {
                    int A3 = r48Var.A();
                    ArrayList arrayList2 = new ArrayList(A3);
                    for (int i2 = 0; i2 < A3; i2++) {
                        r48Var.C();
                        if ((r48Var.A() & 128) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ArrayList arrayList3 = new ArrayList();
                        if (!z) {
                            int A4 = r48Var.A();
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
                                r48Var.C();
                            } else {
                                int A5 = r48Var.A();
                                ArrayList arrayList4 = new ArrayList(A5);
                                for (int i3 = 0; i3 < A5; i3++) {
                                    r48Var.A();
                                    r48Var.C();
                                    arrayList4.add(new lcf((byte) 26));
                                }
                                arrayList3 = arrayList4;
                            }
                            if (z3) {
                                r48Var.A();
                                r48Var.C();
                            }
                            r48Var.H();
                            r48Var.A();
                            r48Var.A();
                        }
                        arrayList2.add(new kf1(arrayList3));
                    }
                    obj = new twa(arrayList2);
                }
            } else {
                long C = r48Var.C();
                int i4 = f2 - 4;
                r48Var.k(0, i4, new byte[i4]);
                obj = new tu8(C, f, (byte) 0);
            }
        } else {
            obj = new Object();
        }
        if (obj == null) {
            return new rk7(new pk7[0]);
        }
        return new rk7(obj);
    }
}
