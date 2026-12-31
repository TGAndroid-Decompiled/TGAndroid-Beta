package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class hsa extends k9i {
    public final h48 a = new h48();
    public final af1 b = new af1();
    public yze c;

    @Override
    public final ij7 b(kj7 kj7Var, ByteBuffer byteBuffer) {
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
        yze yzeVar = this.c;
        if (yzeVar == null || kj7Var.r != yzeVar.e()) {
            yze yzeVar2 = new yze(kj7Var.e);
            this.c = yzeVar2;
            yzeVar2.a(kj7Var.e - kj7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        h48 h48Var = this.a;
        h48Var.L(limit, array);
        af1 af1Var = this.b;
        af1Var.j(limit, array);
        af1Var.n(39);
        long f = (af1Var.f(1) << 32) | af1Var.f(32);
        af1Var.n(20);
        int f2 = af1Var.f(12);
        int f3 = af1Var.f(8);
        h48Var.O(14);
        if (f3 != 0) {
            if (f3 != 255) {
                if (f3 != 4) {
                    if (f3 != 5) {
                        if (f3 != 6) {
                            obj = null;
                        } else {
                            yze yzeVar3 = this.c;
                            long d = ys8.d(f, h48Var);
                            obj = new ys8(d, yzeVar3.b(d), (byte) 1);
                        }
                    } else {
                        yze yzeVar4 = this.c;
                        h48Var.C();
                        if ((h48Var.A() & 128) != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        List list = Collections.EMPTY_LIST;
                        if (!z4) {
                            int A = h48Var.A();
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
                                j2 = ys8.d(f, h48Var);
                            } else {
                                j2 = -9223372036854775807L;
                            }
                            if (!z5) {
                                int A2 = h48Var.A();
                                ArrayList arrayList = new ArrayList(A2);
                                for (int i = 0; i < A2; i++) {
                                    h48Var.A();
                                    if (!z7) {
                                        j3 = ys8.d(f, h48Var);
                                    } else {
                                        j3 = -9223372036854775807L;
                                    }
                                    yzeVar4.b(j3);
                                    arrayList.add(new jri((byte) 27));
                                }
                                list = arrayList;
                            }
                            if (z6) {
                                h48Var.A();
                                h48Var.C();
                            }
                            h48Var.H();
                            h48Var.A();
                            h48Var.A();
                            j = j2;
                        } else {
                            j = -9223372036854775807L;
                        }
                        obj = new isa(j, yzeVar4.b(j), list);
                    }
                } else {
                    int A3 = h48Var.A();
                    ArrayList arrayList2 = new ArrayList(A3);
                    for (int i2 = 0; i2 < A3; i2++) {
                        h48Var.C();
                        if ((h48Var.A() & 128) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ArrayList arrayList3 = new ArrayList();
                        if (!z) {
                            int A4 = h48Var.A();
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
                                h48Var.C();
                            } else {
                                int A5 = h48Var.A();
                                ArrayList arrayList4 = new ArrayList(A5);
                                for (int i3 = 0; i3 < A5; i3++) {
                                    h48Var.A();
                                    h48Var.C();
                                    arrayList4.add(new hsi((byte) 27));
                                }
                                arrayList3 = arrayList4;
                            }
                            if (z3) {
                                h48Var.A();
                                h48Var.C();
                            }
                            h48Var.H();
                            h48Var.A();
                            h48Var.A();
                        }
                        arrayList2.add(new m59(arrayList3));
                    }
                    obj = new ksa(arrayList2);
                }
            } else {
                long C = h48Var.C();
                int i4 = f2 - 4;
                h48Var.k(0, i4, new byte[i4]);
                obj = new ys8(C, f, (byte) 0);
            }
        } else {
            obj = new Object();
        }
        if (obj == null) {
            return new ij7(new gj7[0]);
        }
        return new ij7(obj);
    }
}
