package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.Arrays;
public abstract class bxe {
    public static final void b(bxe bxeVar, byte[] bArr, int i) {
        try {
            tld tldVar = new tld(i, bArr);
            bxeVar.a(tldVar);
            ByteBuffer byteBuffer = (ByteBuffer) tldVar.b;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            int remaining = byteBuffer.remaining();
            throw new IllegalStateException("Did not write as much data as expected, " + remaining + " bytes remaining.");
        } catch (IOException e) {
            w5c.i("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(tld tldVar);

    public final int c() {
        int i;
        int[] iArr;
        int i2;
        int i3;
        h5f h5fVar = (h5f) this;
        String str = h5fVar.x;
        String str2 = h5fVar.r;
        String str3 = h5fVar.n;
        String str4 = h5fVar.h;
        byte[] bArr = h5fVar.e;
        long j = h5fVar.a;
        int i4 = 0;
        if (j != 0) {
            i = tld.s(j) + tld.t(1);
        } else {
            i = 0;
        }
        m5f[] m5fVarArr = h5fVar.d;
        if (m5fVarArr != null && m5fVarArr.length > 0) {
            int i5 = 0;
            while (true) {
                m5f[] m5fVarArr2 = h5fVar.d;
                if (i5 >= m5fVarArr2.length) {
                    break;
                }
                m5f m5fVar = m5fVarArr2[i5];
                i5++;
            }
        }
        byte[] bArr2 = qce.b;
        if (!Arrays.equals(bArr, bArr2)) {
            i += tld.u(bArr.length) + bArr.length + tld.t(4);
        }
        if (!Arrays.equals(h5fVar.f, bArr2)) {
            byte[] bArr3 = h5fVar.f;
            i += tld.u(bArr3.length) + bArr3.length + tld.t(6);
        }
        if (str4 != null && !str4.equals("")) {
            i += tld.n(8, str4);
        }
        int i6 = h5fVar.c;
        if (i6 != 0) {
            int t = tld.t(11);
            if (i6 >= 0) {
                i3 = tld.u(i6);
            } else {
                i3 = 10;
            }
            i += i3 + t;
        }
        if (str3 != null && !str3.equals("")) {
            i += tld.n(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            i += tld.n(14, str2);
        }
        long j2 = h5fVar.s;
        if (j2 != 180000) {
            i += tld.s((j2 << 1) ^ (j2 >> 63)) + tld.t(15);
        }
        long j3 = h5fVar.b;
        if (j3 != 0) {
            i += tld.s(j3) + tld.t(17);
        }
        if (!Arrays.equals(h5fVar.w, bArr2)) {
            byte[] bArr4 = h5fVar.w;
            i += tld.u(bArr4.length) + bArr4.length + tld.t(18);
        }
        int[] iArr2 = h5fVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i7 = 0;
            while (true) {
                iArr = h5fVar.y;
                if (i4 >= iArr.length) {
                    break;
                }
                int i8 = iArr[i4];
                if (i8 >= 0) {
                    i2 = tld.u(i8);
                } else {
                    i2 = 10;
                }
                i7 += i2;
                i4++;
            }
            i = i + i7 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            i += tld.n(24, str);
        }
        if (h5fVar.H) {
            return tld.t(25) + 1 + i;
        }
        return i;
    }

    public final bxe d() {
        bxe bxeVar = (bxe) super.clone();
        Object obj = zxe.a;
        return bxeVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            vvf.a(null, this, new StringBuffer(), stringBuffer);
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
