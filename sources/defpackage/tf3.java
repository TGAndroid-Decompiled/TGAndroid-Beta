package defpackage;

import java.nio.ByteBuffer;
import sun.misc.Unsafe;
public abstract class tf3 {
    public static final ct8 a = new ct8("CLOSED", (byte) 19);

    public static void a(md mdVar, md mdVar2) {
        boolean j0;
        int[] iArr = {0};
        do {
            j0 = mdVar.j0(iArr[0]);
            iArr[0] = iArr[0] + 1;
            int q0 = mdVar.q0(iArr, 2);
            if (q0 != 0) {
                if (q0 != 1) {
                    if (q0 == 2) {
                        vq[] vqVarArr = new vq[2];
                        uf3.d(mdVar, iArr, vqVarArr);
                        c(mdVar, iArr, mdVar2, vqVarArr[0], vqVarArr[1]);
                    } else {
                        throw new Exception(String.format("[%s] Bad compression type '11' at the bit index '%d'.", tf3.class.getSimpleName(), Integer.valueOf(iArr[0])));
                    }
                } else {
                    c(mdVar, iArr, mdVar2, dn4.e, ym4.e);
                }
            } else {
                int i = ((iArr[0] + 7) & (-8)) / 8;
                int g0 = (mdVar.g0(i) & 255) + ((mdVar.g0(i + 1) & 255) << 8);
                int i2 = i + 4;
                mdVar2.getClass();
                byte[] array = ((ByteBuffer) mdVar.c).array();
                int capacity = ((ByteBuffer) mdVar2.c).capacity();
                int i3 = mdVar2.b + g0;
                if (capacity < i3) {
                    mdVar2.d0(i3 + 1024);
                }
                ((ByteBuffer) mdVar2.c).put(array, i2, g0);
                mdVar2.b += g0;
                iArr[0] = (i2 + g0) << 3;
            }
            if (mdVar.b <= iArr[0] / 8) {
                j0 = true;
                continue;
            }
        } while (!j0);
    }

    public static final Object b(a6a a6aVar, long j, jv4 jv4Var) {
        while (true) {
            a6a a6aVar2 = a6aVar;
            while (true) {
                if (a6aVar2.d >= j && !a6aVar2.d()) {
                    return a6aVar2;
                }
                Object objectVolatile = rx.a.getObjectVolatile(a6aVar2, jt2.a);
                ct8 ct8Var = a;
                if (objectVolatile == ct8Var) {
                    return ct8Var;
                }
                a6aVar = (a6a) ((jt2) objectVolatile);
                if (a6aVar == null) {
                    a6a a6aVar3 = (a6a) jv4Var.invoke(Long.valueOf(a6aVar2.d + 1), a6aVar2);
                    while (true) {
                        Unsafe unsafe = rx.a;
                        long j2 = jt2.a;
                        if (unsafe.compareAndSwapObject(a6aVar2, j2, (Object) null, a6aVar3)) {
                            if (a6aVar2.d()) {
                                a6aVar2.e();
                            }
                            a6aVar2 = a6aVar3;
                        } else if (unsafe.getObjectVolatile(a6aVar2, j2) != null) {
                            break;
                        }
                    }
                }
            }
        }
    }

    public static void c(md mdVar, int[] iArr, md mdVar2, vq vqVar, vq vqVar2) {
        while (true) {
            int p = vqVar.p(mdVar, iArr);
            if (p == 256) {
                return;
            }
            if (p >= 0 && p <= 255) {
                mdVar2.o0(p);
            } else {
                int e = uf3.e(mdVar, iArr, p);
                int c = uf3.c(mdVar, iArr, vqVar2);
                int i = mdVar2.b;
                byte[] bArr = new byte[e];
                int i2 = i - c;
                int i3 = 0;
                int i4 = i2;
                while (i3 < e) {
                    if (i <= i4) {
                        i4 = i2;
                    }
                    bArr[i3] = mdVar2.g0(i4);
                    i3++;
                    i4++;
                }
                mdVar2.p0(bArr);
            }
        }
    }
}
