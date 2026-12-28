package defpackage;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public final class exa extends pxh {
    public final z68 a = new z68();
    public final of1 b = new of1();
    public aoe c;

    @Override
    public final jm7 b(lm7 lm7Var, ByteBuffer byteBuffer) {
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
        aoe aoeVar = this.c;
        if (aoeVar == null || lm7Var.r != aoeVar.e()) {
            aoe aoeVar2 = new aoe(lm7Var.e);
            this.c = aoeVar2;
            aoeVar2.a(lm7Var.e - lm7Var.r);
        }
        byte[] array = byteBuffer.array();
        int limit = byteBuffer.limit();
        z68 z68Var = this.a;
        z68Var.L(limit, array);
        of1 of1Var = this.b;
        of1Var.j(limit, array);
        of1Var.n(39);
        long f = (of1Var.f(1) << 32) | of1Var.f(32);
        of1Var.n(20);
        int f2 = of1Var.f(12);
        int f3 = of1Var.f(8);
        z68Var.O(14);
        if (f3 != 0) {
            if (f3 != 255) {
                if (f3 != 4) {
                    if (f3 != 5) {
                        if (f3 != 6) {
                            obj = null;
                        } else {
                            aoe aoeVar3 = this.c;
                            long d = hw8.d(f, z68Var);
                            obj = new hw8(d, aoeVar3.b(d), (byte) 1);
                        }
                    } else {
                        aoe aoeVar4 = this.c;
                        z68Var.C();
                        if ((z68Var.A() & 128) != 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        List list = Collections.EMPTY_LIST;
                        if (!z4) {
                            int A = z68Var.A();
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
                                j2 = hw8.d(f, z68Var);
                            } else {
                                j2 = -9223372036854775807L;
                            }
                            if (!z5) {
                                int A2 = z68Var.A();
                                ArrayList arrayList = new ArrayList(A2);
                                for (int i = 0; i < A2; i++) {
                                    z68Var.A();
                                    if (!z7) {
                                        j3 = hw8.d(f, z68Var);
                                    } else {
                                        j3 = -9223372036854775807L;
                                    }
                                    aoeVar4.b(j3);
                                    arrayList.add(new k4i((byte) 27));
                                }
                                list = arrayList;
                            }
                            if (z6) {
                                z68Var.A();
                                z68Var.C();
                            }
                            z68Var.H();
                            z68Var.A();
                            z68Var.A();
                            j = j2;
                        } else {
                            j = -9223372036854775807L;
                        }
                        obj = new fxa(j, aoeVar4.b(j), list);
                    }
                } else {
                    int A3 = z68Var.A();
                    ArrayList arrayList2 = new ArrayList(A3);
                    for (int i2 = 0; i2 < A3; i2++) {
                        z68Var.C();
                        if ((z68Var.A() & 128) != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ArrayList arrayList3 = new ArrayList();
                        if (!z) {
                            int A4 = z68Var.A();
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
                                z68Var.C();
                            } else {
                                int A5 = z68Var.A();
                                ArrayList arrayList4 = new ArrayList(A5);
                                for (int i3 = 0; i3 < A5; i3++) {
                                    z68Var.A();
                                    z68Var.C();
                                    arrayList4.add(new q7i((byte) 27));
                                }
                                arrayList3 = arrayList4;
                            }
                            if (z3) {
                                z68Var.A();
                                z68Var.C();
                            }
                            z68Var.H();
                            z68Var.A();
                            z68Var.A();
                        }
                        arrayList2.add(new f98(arrayList3));
                    }
                    obj = new hxa(arrayList2);
                }
            } else {
                long C = z68Var.C();
                int i4 = f2 - 4;
                z68Var.k(0, i4, new byte[i4]);
                obj = new hw8(C, f, (byte) 0);
            }
        } else {
            obj = new Object();
        }
        if (obj == null) {
            return new jm7(new hm7[0]);
        }
        return new jm7(obj);
    }
}
