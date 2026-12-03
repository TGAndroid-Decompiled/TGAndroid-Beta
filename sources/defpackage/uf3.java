package defpackage;

import java.nio.ByteBuffer;
import sun.misc.Unsafe;
public abstract class uf3 {
    public static final ju5 a = new ju5("CLOSED");

    public static void a(md mdVar, md mdVar2) {
        boolean j0;
        int[] iArr = {0};
        do {
            j0 = mdVar.j0(iArr[0]);
            iArr[0] = iArr[0] + 1;
            int p0 = mdVar.p0(iArr, 2);
            if (p0 != 0) {
                if (p0 != 1) {
                    if (p0 == 2) {
                        vq[] vqVarArr = new vq[2];
                        vf3.d(mdVar, iArr, vqVarArr);
                        c(mdVar, iArr, mdVar2, vqVarArr[0], vqVarArr[1]);
                    } else {
                        throw new Exception(String.format("[%s] Bad compression type '11' at the bit index '%d'.", uf3.class.getSimpleName(), Integer.valueOf(iArr[0])));
                    }
                } else {
                    c(mdVar, iArr, mdVar2, um4.e, pm4.e);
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

    public static final Object b(s4a s4aVar, long j, bv4 bv4Var) {
        while (true) {
            s4a s4aVar2 = s4aVar;
            while (true) {
                if (s4aVar2.d >= j && !s4aVar2.d()) {
                    return s4aVar2;
                }
                Object objectVolatile = rx.a.getObjectVolatile(s4aVar2, jt2.a);
                ju5 ju5Var = a;
                if (objectVolatile == ju5Var) {
                    return ju5Var;
                }
                s4aVar = (s4a) ((jt2) objectVolatile);
                if (s4aVar == null) {
                    s4a s4aVar3 = (s4a) bv4Var.invoke(Long.valueOf(s4aVar2.d + 1), s4aVar2);
                    while (true) {
                        Unsafe unsafe = rx.a;
                        long j2 = jt2.a;
                        if (unsafe.compareAndSwapObject(s4aVar2, j2, (Object) null, s4aVar3)) {
                            if (s4aVar2.d()) {
                                s4aVar2.e();
                            }
                            s4aVar2 = s4aVar3;
                        } else if (unsafe.getObjectVolatile(s4aVar2, j2) != null) {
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
                mdVar2.n0(p);
            } else {
                int e = vf3.e(mdVar, iArr, p);
                int c = vf3.c(mdVar, iArr, vqVar2);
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
                mdVar2.o0(bArr);
            }
        }
    }
}
