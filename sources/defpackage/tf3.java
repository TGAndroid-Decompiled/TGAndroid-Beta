package defpackage;

import java.nio.ByteBuffer;
import sun.misc.Unsafe;
public abstract class tf3 {
    public static final hu5 a = new hu5("CLOSED");

    public static void a(ld ldVar, ld ldVar2) {
        boolean j0;
        int[] iArr = {0};
        do {
            j0 = ldVar.j0(iArr[0]);
            iArr[0] = iArr[0] + 1;
            int p0 = ldVar.p0(iArr, 2);
            if (p0 != 0) {
                if (p0 != 1) {
                    if (p0 == 2) {
                        uq[] uqVarArr = new uq[2];
                        uf3.d(ldVar, iArr, uqVarArr);
                        c(ldVar, iArr, ldVar2, uqVarArr[0], uqVarArr[1]);
                    } else {
                        throw new Exception(String.format("[%s] Bad compression type '11' at the bit index '%d'.", tf3.class.getSimpleName(), Integer.valueOf(iArr[0])));
                    }
                } else {
                    c(ldVar, iArr, ldVar2, tm4.e, om4.e);
                }
            } else {
                int i = ((iArr[0] + 7) & (-8)) / 8;
                int g0 = (ldVar.g0(i) & 255) + ((ldVar.g0(i + 1) & 255) << 8);
                int i2 = i + 4;
                ldVar2.getClass();
                byte[] array = ((ByteBuffer) ldVar.c).array();
                int capacity = ((ByteBuffer) ldVar2.c).capacity();
                int i3 = ldVar2.b + g0;
                if (capacity < i3) {
                    ldVar2.d0(i3 + 1024);
                }
                ((ByteBuffer) ldVar2.c).put(array, i2, g0);
                ldVar2.b += g0;
                iArr[0] = (i2 + g0) << 3;
            }
            if (ldVar.b <= iArr[0] / 8) {
                j0 = true;
                continue;
            }
        } while (!j0);
    }

    public static final Object b(r4a r4aVar, long j, zu4 zu4Var) {
        while (true) {
            r4a r4aVar2 = r4aVar;
            while (true) {
                if (r4aVar2.d >= j && !r4aVar2.d()) {
                    return r4aVar2;
                }
                Object objectVolatile = qx.a.getObjectVolatile(r4aVar2, it2.a);
                hu5 hu5Var = a;
                if (objectVolatile == hu5Var) {
                    return hu5Var;
                }
                r4aVar = (r4a) ((it2) objectVolatile);
                if (r4aVar == null) {
                    r4a r4aVar3 = (r4a) zu4Var.invoke(Long.valueOf(r4aVar2.d + 1), r4aVar2);
                    while (true) {
                        Unsafe unsafe = qx.a;
                        long j2 = it2.a;
                        if (unsafe.compareAndSwapObject(r4aVar2, j2, (Object) null, r4aVar3)) {
                            if (r4aVar2.d()) {
                                r4aVar2.e();
                            }
                            r4aVar2 = r4aVar3;
                        } else if (unsafe.getObjectVolatile(r4aVar2, j2) != null) {
                            break;
                        }
                    }
                }
            }
        }
    }

    public static void c(ld ldVar, int[] iArr, ld ldVar2, uq uqVar, uq uqVar2) {
        while (true) {
            int p = uqVar.p(ldVar, iArr);
            if (p == 256) {
                return;
            }
            if (p >= 0 && p <= 255) {
                ldVar2.n0(p);
            } else {
                int e = uf3.e(ldVar, iArr, p);
                int c = uf3.c(ldVar, iArr, uqVar2);
                int i = ldVar2.b;
                byte[] bArr = new byte[e];
                int i2 = i - c;
                int i3 = 0;
                int i4 = i2;
                while (i3 < e) {
                    if (i <= i4) {
                        i4 = i2;
                    }
                    bArr[i3] = ldVar2.g0(i4);
                    i3++;
                    i4++;
                }
                ldVar2.o0(bArr);
            }
        }
    }
}
