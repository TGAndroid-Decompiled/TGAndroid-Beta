package defpackage;

import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
public abstract class fh3 {
    public static final Object[] a = new Object[0];

    public static void a(ne neVar, ne neVar2) {
        boolean J;
        int[] iArr = {0};
        do {
            J = neVar.J(iArr[0]);
            iArr[0] = iArr[0] + 1;
            int Q = neVar.Q(iArr, 2);
            if (Q != 0) {
                if (Q != 1) {
                    if (Q == 2) {
                        ur[] urVarArr = new ur[2];
                        gh3.d(neVar, iArr, urVarArr);
                        b(neVar, iArr, neVar2, urVarArr[0], urVarArr[1]);
                    } else {
                        throw new Exception(String.format("[%s] Bad compression type '11' at the bit index '%d'.", fh3.class.getSimpleName(), Integer.valueOf(iArr[0])));
                    }
                } else {
                    b(neVar, iArr, neVar2, uo4.e, po4.e);
                }
            } else {
                int i = ((iArr[0] + 7) & (-8)) / 8;
                int E = (neVar.E(i) & 255) + ((neVar.E(i + 1) & 255) << 8);
                int i2 = i + 4;
                neVar2.getClass();
                byte[] array = ((ByteBuffer) neVar.c).array();
                int capacity = ((ByteBuffer) neVar2.c).capacity();
                int i3 = neVar2.b + E;
                if (capacity < i3) {
                    neVar2.u(i3 + 1024);
                }
                ((ByteBuffer) neVar2.c).put(array, i2, E);
                neVar2.b += E;
                iArr[0] = (i2 + E) << 3;
            }
            if (neVar.b <= iArr[0] / 8) {
                J = true;
                continue;
            }
        } while (!J);
    }

    public static void b(ne neVar, int[] iArr, ne neVar2, ur urVar, ur urVar2) {
        while (true) {
            int q = urVar.q(neVar, iArr);
            if (q == 256) {
                return;
            }
            if (q >= 0 && q <= 255) {
                neVar2.O(q);
            } else {
                int e = gh3.e(neVar, iArr, q);
                int c = gh3.c(neVar, iArr, urVar2);
                int i = neVar2.b;
                byte[] bArr = new byte[e];
                int i2 = i - c;
                int i3 = 0;
                int i4 = i2;
                while (i3 < e) {
                    if (i <= i4) {
                        i4 = i2;
                    }
                    bArr[i3] = neVar2.E(i4);
                    i3++;
                    i4++;
                }
                neVar2.P(bArr);
            }
        }
    }

    public static final Object[] c(Collection collection) {
        int size = collection.size();
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                Object[] objArr = new Object[size];
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    objArr[i] = it.next();
                    if (i2 >= objArr.length) {
                        if (!it.hasNext()) {
                            return objArr;
                        }
                        int i3 = ((i2 * 3) + 1) >>> 1;
                        if (i3 <= i2) {
                            i3 = 2147483645;
                            if (i2 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArr = Arrays.copyOf(objArr, i3);
                    } else if (!it.hasNext()) {
                        return Arrays.copyOf(objArr, i2);
                    }
                    i = i2;
                }
            }
        }
        return a;
    }

    public static final Object[] d(Collection collection, Object[] objArr) {
        Object[] objArr2;
        int size = collection.size();
        int i = 0;
        if (size == 0) {
            if (objArr.length > 0) {
                objArr[0] = null;
                return objArr;
            }
        } else {
            Iterator it = collection.iterator();
            if (!it.hasNext()) {
                if (objArr.length > 0) {
                    objArr[0] = null;
                }
            } else {
                if (size <= objArr.length) {
                    objArr2 = objArr;
                } else {
                    Object newInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
                    newInstance.getClass();
                    objArr2 = (Object[]) newInstance;
                }
                while (true) {
                    int i2 = i + 1;
                    objArr2[i] = it.next();
                    if (i2 >= objArr2.length) {
                        if (!it.hasNext()) {
                            return objArr2;
                        }
                        int i3 = ((i2 * 3) + 1) >>> 1;
                        if (i3 <= i2) {
                            i3 = 2147483645;
                            if (i2 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArr2 = Arrays.copyOf(objArr2, i3);
                    } else if (!it.hasNext()) {
                        if (objArr2 == objArr) {
                            objArr[i2] = null;
                            return objArr;
                        }
                        return Arrays.copyOf(objArr2, i2);
                    }
                    i = i2;
                }
            }
        }
        return objArr;
    }
}
