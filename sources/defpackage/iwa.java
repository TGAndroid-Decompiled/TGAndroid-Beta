package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class iwa extends l7f {
    public final l48 a = new l48();
    public final af1 b = new af1();
    public h0c c;

    @Override
    public final lk7 b(nk7 nk7Var, ByteBuffer byteBuffer) {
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
        h0c h0cVar = this.c;
        if (h0cVar == null || nk7Var.r != h0cVar.e()) {
            h0c h0cVar2 = new h0c(nk7Var.e);
            this.c = h0cVar2;
            h0cVar2.a(nk7Var.e - nk7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        l48 l48Var = this.a;
        l48Var.L(limit, array);
        af1 af1Var = this.b;
        af1Var.j(limit, array);
        af1Var.n(39);
        long f = (af1Var.f(1) << 32) | af1Var.f(32);
        af1Var.n(20);
        int f2 = af1Var.f(12);
        int f3 = af1Var.f(8);
        l48Var.O(14);
        if (f3 != 0) {
            if (f3 != 255) {
                if (f3 != 4) {
                    if (f3 != 5) {
                        if (f3 != 6) {
                            obj = null;
                        } else {
                            h0c h0cVar3 = this.c;
                            long d = nu8.d(f, l48Var);
                            obj = new nu8(d, h0cVar3.b(d), (byte) 1);
                        }
                    } else {
                        h0c h0cVar4 = this.c;
                        l48Var.C();
                        if ((l48Var.A() & 128) != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        List list = Collections.EMPTY_LIST;
                        if (!z4) {
                            int A = l48Var.A();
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
                                j2 = nu8.d(f, l48Var);
                            } else {
                                j2 = -9223372036854775807L;
                            }
                            if (!z5) {
                                int A2 = l48Var.A();
                                ArrayList arrayList = new ArrayList(A2);
                                for (int i = 0; i < A2; i++) {
                                    l48Var.A();
                                    if (!z7) {
                                        j3 = nu8.d(f, l48Var);
                                    } else {
                                        j3 = -9223372036854775807L;
                                    }
                                    h0cVar4.b(j3);
                                    arrayList.add(new Object());
                                }
                                list = arrayList;
                            }
                            if (z6) {
                                l48Var.A();
                                l48Var.C();
                            }
                            l48Var.H();
                            l48Var.A();
                            l48Var.A();
                            j = j2;
                        } else {
                            j = -9223372036854775807L;
                        }
                        obj = new jwa(j, h0cVar4.b(j), list);
                    }
                } else {
                    int A3 = l48Var.A();
                    ArrayList arrayList2 = new ArrayList(A3);
                    for (int i2 = 0; i2 < A3; i2++) {
                        l48Var.C();
                        if ((l48Var.A() & 128) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ArrayList arrayList3 = new ArrayList();
                        if (!z) {
                            int A4 = l48Var.A();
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
                                l48Var.C();
                            } else {
                                int A5 = l48Var.A();
                                ArrayList arrayList4 = new ArrayList(A5);
                                for (int i3 = 0; i3 < A5; i3++) {
                                    l48Var.A();
                                    l48Var.C();
                                    arrayList4.add(new fcf((byte) 26));
                                }
                                arrayList3 = arrayList4;
                            }
                            if (z3) {
                                l48Var.A();
                                l48Var.C();
                            }
                            l48Var.H();
                            l48Var.A();
                            l48Var.A();
                        }
                        arrayList2.add(new e59(arrayList3));
                    }
                    obj = new lwa(arrayList2);
                }
            } else {
                long C = l48Var.C();
                int i4 = f2 - 4;
                l48Var.k(0, i4, new byte[i4]);
                obj = new nu8(C, f, (byte) 0);
            }
        } else {
            obj = new Object();
        }
        if (obj == null) {
            return new lk7(new jk7[0]);
        }
        return new lk7(obj);
    }
}
