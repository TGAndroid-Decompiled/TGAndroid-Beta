package defpackage;

import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
public abstract class of3 {
    public static final Object[] a = new Object[0];

    public static void a(pe peVar, pe peVar2) {
        boolean H;
        int[] iArr = {0};
        do {
            H = peVar.H(iArr[0]);
            iArr[0] = iArr[0] + 1;
            int U = peVar.U(iArr, 2);
            if (U != 0) {
                if (U != 1) {
                    if (U == 2) {
                        wr[] wrVarArr = new wr[2];
                        pf3.d(peVar, iArr, wrVarArr);
                        b(peVar, iArr, peVar2, wrVarArr[0], wrVarArr[1]);
                    } else {
                        throw new Exception(String.format("[%s] Bad compression type '11' at the bit index '%d'.", of3.class.getSimpleName(), Integer.valueOf(iArr[0])));
                    }
                } else {
                    b(peVar, iArr, peVar2, hm4.e, cm4.e);
                }
            } else {
                int i = ((iArr[0] + 7) & (-8)) / 8;
                int B = (peVar.B(i) & 255) + ((peVar.B(i + 1) & 255) << 8);
                int i2 = i + 4;
                peVar2.getClass();
                byte[] array = ((ByteBuffer) peVar.c).array();
                int capacity = ((ByteBuffer) peVar2.c).capacity();
                int i3 = peVar2.b + B;
                if (capacity < i3) {
                    peVar2.u(i3 + 1024);
                }
                ((ByteBuffer) peVar2.c).put(array, i2, B);
                peVar2.b += B;
                iArr[0] = (i2 + B) << 3;
            }
            if (peVar.b <= iArr[0] / 8) {
                H = true;
                continue;
            }
        } while (!H);
    }

    public static void b(pe peVar, int[] iArr, pe peVar2, wr wrVar, wr wrVar2) {
        while (true) {
            int q = wrVar.q(peVar, iArr);
            if (q == 256) {
                return;
            }
            if (q >= 0 && q <= 255) {
                peVar2.R(q);
            } else {
                int e = pf3.e(peVar, iArr, q);
                int c = pf3.c(peVar, iArr, wrVar2);
                int i = peVar2.b;
                byte[] bArr = new byte[e];
                int i2 = i - c;
                int i3 = 0;
                int i4 = i2;
                while (i3 < e) {
                    if (i <= i4) {
                        i4 = i2;
                    }
                    bArr[i3] = peVar2.B(i4);
                    i3++;
                    i4++;
                }
                peVar2.S(bArr);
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
