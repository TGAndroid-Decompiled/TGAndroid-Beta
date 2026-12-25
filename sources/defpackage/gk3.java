package defpackage;

import java.nio.ByteBuffer;
import sun.misc.Unsafe;
public abstract class gk3 {
    public static final a36 a = new a36("CLOSED", (byte) 2);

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
                        hk3.d(reVar, iArr, jsVarArr);
                        c(reVar, iArr, reVar2, jsVarArr[0], jsVarArr[1]);
                    } else {
                        throw new Exception(String.format("[%s] Bad compression type '11' at the bit index '%d'.", gk3.class.getSimpleName(), Integer.valueOf(iArr[0])));
                    }
                } else {
                    c(reVar, iArr, reVar2, vs4.e, qs4.e);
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

    public static final Object b(rga rgaVar, long j, o15 o15Var) {
        while (true) {
            rga rgaVar2 = rgaVar;
            while (true) {
                if (rgaVar2.d >= j && !rgaVar2.d()) {
                    return rgaVar2;
                }
                Object objectVolatile = ez.a.getObjectVolatile(rgaVar2, kw2.a);
                a36 a36Var = a;
                if (objectVolatile == a36Var) {
                    return a36Var;
                }
                rgaVar = (rga) ((kw2) objectVolatile);
                if (rgaVar == null) {
                    rga rgaVar3 = (rga) o15Var.invoke(Long.valueOf(rgaVar2.d + 1), rgaVar2);
                    while (true) {
                        Unsafe unsafe = ez.a;
                        long j2 = kw2.a;
                        if (unsafe.compareAndSwapObject(rgaVar2, j2, (Object) null, rgaVar3)) {
                            if (rgaVar2.d()) {
                                rgaVar2.e();
                            }
                            rgaVar2 = rgaVar3;
                        } else if (unsafe.getObjectVolatile(rgaVar2, j2) != null) {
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
                int e = hk3.e(reVar, iArr, q);
                int c = hk3.c(reVar, iArr, jsVar2);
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
