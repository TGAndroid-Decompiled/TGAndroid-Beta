package defpackage;

import java.nio.ByteBuffer;
import sun.misc.Unsafe;
public abstract class ik3 {
    public static final e36 a = new e36("CLOSED", (byte) 2);

    public static void a(re reVar, re reVar2) {
        boolean o0;
        int[] iArr = {0};
        do {
            o0 = reVar.o0(iArr[0]);
            iArr[0] = iArr[0] + 1;
            int u0 = reVar.u0(iArr, 2);
            if (u0 != 0) {
                if (u0 != 1) {
                    if (u0 == 2) {
                        js[] jsVarArr = new js[2];
                        jk3.d(reVar, iArr, jsVarArr);
                        c(reVar, iArr, reVar2, jsVarArr[0], jsVarArr[1]);
                    } else {
                        throw new Exception(String.format("[%s] Bad compression type '11' at the bit index '%d'.", ik3.class.getSimpleName(), Integer.valueOf(iArr[0])));
                    }
                } else {
                    c(reVar, iArr, reVar2, xs4.e, ss4.e);
                }
            } else {
                int i = ((iArr[0] + 7) & (-8)) / 8;
                int l0 = (reVar.l0(i) & 255) + ((reVar.l0(i + 1) & 255) << 8);
                int i2 = i + 4;
                reVar2.getClass();
                byte[] array = ((ByteBuffer) reVar.c).array();
                int capacity = ((ByteBuffer) reVar2.c).capacity();
                int i3 = reVar2.b + l0;
                if (capacity < i3) {
                    reVar2.i0(i3 + 1024);
                }
                ((ByteBuffer) reVar2.c).put(array, i2, l0);
                reVar2.b += l0;
                iArr[0] = (i2 + l0) << 3;
            }
            if (reVar.b <= iArr[0] / 8) {
                o0 = true;
                continue;
            }
        } while (!o0);
    }

    public static final Object b(rha rhaVar, long j, q15 q15Var) {
        while (true) {
            rha rhaVar2 = rhaVar;
            while (true) {
                if (rhaVar2.d >= j && !rhaVar2.d()) {
                    return rhaVar2;
                }
                Object objectVolatile = ez.a.getObjectVolatile(rhaVar2, mw2.a);
                e36 e36Var = a;
                if (objectVolatile == e36Var) {
                    return e36Var;
                }
                rhaVar = (rha) ((mw2) objectVolatile);
                if (rhaVar == null) {
                    rha rhaVar3 = (rha) q15Var.invoke(Long.valueOf(rhaVar2.d + 1), rhaVar2);
                    while (true) {
                        Unsafe unsafe = ez.a;
                        long j2 = mw2.a;
                        if (unsafe.compareAndSwapObject(rhaVar2, j2, (Object) null, rhaVar3)) {
                            if (rhaVar2.d()) {
                                rhaVar2.e();
                            }
                            rhaVar2 = rhaVar3;
                        } else if (unsafe.getObjectVolatile(rhaVar2, j2) != null) {
                            break;
                        }
                    }
                }
            }
        }
    }

    public static void c(re reVar, int[] iArr, re reVar2, js jsVar, js jsVar2) {
        while (true) {
            int q = jsVar.q(reVar, iArr);
            if (q == 256) {
                return;
            }
            if (q >= 0 && q <= 255) {
                reVar2.s0(q);
            } else {
                int e = jk3.e(reVar, iArr, q);
                int c = jk3.c(reVar, iArr, jsVar2);
                int i = reVar2.b;
                byte[] bArr = new byte[e];
                int i2 = i - c;
                int i3 = 0;
                int i4 = i2;
                while (i3 < e) {
                    if (i <= i4) {
                        i4 = i2;
                    }
                    bArr[i3] = reVar2.l0(i4);
                    i3++;
                    i4++;
                }
                reVar2.t0(bArr);
            }
        }
    }
}
