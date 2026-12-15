package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
public abstract class eke {
    public static final void b(eke ekeVar, byte[] bArr, int i) {
        try {
            ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
            ?? obj = new Object();
            obj.a = wrap;
            wrap.order(ByteOrder.LITTLE_ENDIAN);
            ekeVar.a(obj);
            ByteBuffer byteBuffer = (ByteBuffer) obj.a;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            int remaining = byteBuffer.remaining();
            throw new IllegalStateException("Did not write as much data as expected, " + remaining + " bytes remaining.");
        } catch (IOException e) {
            pfc.h("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(o1e o1eVar);

    public final int c() {
        int i;
        int[] iArr;
        int i2;
        int i3;
        lse lseVar = (lse) this;
        String str = lseVar.x;
        String str2 = lseVar.r;
        String str3 = lseVar.n;
        String str4 = lseVar.h;
        byte[] bArr = lseVar.e;
        long j = lseVar.a;
        int i4 = 0;
        if (j != 0) {
            i = o1e.l(j) + o1e.m(1);
        } else {
            i = 0;
        }
        qse[] qseVarArr = lseVar.d;
        if (qseVarArr != null && qseVarArr.length > 0) {
            int i5 = 0;
            while (true) {
                qse[] qseVarArr2 = lseVar.d;
                if (i5 >= qseVarArr2.length) {
                    break;
                }
                qse qseVar = qseVarArr2[i5];
                i5++;
            }
        }
        byte[] bArr2 = hxd.b;
        if (!Arrays.equals(bArr, bArr2)) {
            i += o1e.n(bArr.length) + bArr.length + o1e.m(4);
        }
        if (!Arrays.equals(lseVar.f, bArr2)) {
            byte[] bArr3 = lseVar.f;
            i += o1e.n(bArr3.length) + bArr3.length + o1e.m(6);
        }
        if (str4 != null && !str4.equals("")) {
            i += o1e.h(8, str4);
        }
        int i6 = lseVar.c;
        if (i6 != 0) {
            int m = o1e.m(11);
            if (i6 >= 0) {
                i3 = o1e.n(i6);
            } else {
                i3 = 10;
            }
            i += i3 + m;
        }
        if (str3 != null && !str3.equals("")) {
            i += o1e.h(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            i += o1e.h(14, str2);
        }
        long j2 = lseVar.s;
        if (j2 != 180000) {
            i += o1e.l((j2 << 1) ^ (j2 >> 63)) + o1e.m(15);
        }
        long j3 = lseVar.b;
        if (j3 != 0) {
            i += o1e.l(j3) + o1e.m(17);
        }
        if (!Arrays.equals(lseVar.w, bArr2)) {
            byte[] bArr4 = lseVar.w;
            i += o1e.n(bArr4.length) + bArr4.length + o1e.m(18);
        }
        int[] iArr2 = lseVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i7 = 0;
            while (true) {
                iArr = lseVar.y;
                if (i4 >= iArr.length) {
                    break;
                }
                int i8 = iArr[i4];
                if (i8 >= 0) {
                    i2 = o1e.n(i8);
                } else {
                    i2 = 10;
                }
                i7 += i2;
                i4++;
            }
            i = i + i7 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            i += o1e.h(24, str);
        }
        if (lseVar.E) {
            return o1e.m(25) + 1 + i;
        }
        return i;
    }

    public final eke d() {
        eke ekeVar = (eke) super.clone();
        Object obj = cle.a;
        return ekeVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            dif.a(null, this, new StringBuffer(), stringBuffer);
            return stringBuffer.toString();
        } catch (IllegalAccessException e) {
            valueOf = String.valueOf(e.getMessage());
            if (valueOf.length() == 0) {
                return new String("Error printing proto: ");
            }
            return "Error printing proto: ".concat(valueOf);
        } catch (InvocationTargetException e2) {
            valueOf = String.valueOf(e2.getMessage());
            if (valueOf.length() == 0) {
                return new String("Error printing proto: ");
            }
            return "Error printing proto: ".concat(valueOf);
        }
    }
}
