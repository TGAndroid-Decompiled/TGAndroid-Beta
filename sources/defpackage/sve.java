package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.Arrays;
public abstract class sve {
    public static final void b(sve sveVar, byte[] bArr, int i) {
        try {
            kkd kkdVar = new kkd(i, bArr);
            sveVar.a(kkdVar);
            ByteBuffer byteBuffer = (ByteBuffer) kkdVar.b;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            int remaining = byteBuffer.remaining();
            throw new IllegalStateException("Did not write as much data as expected, " + remaining + " bytes remaining.");
        } catch (IOException e) {
            qac.h("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(kkd kkdVar);

    public final int c() {
        int i;
        int[] iArr;
        int i2;
        int i3;
        y3f y3fVar = (y3f) this;
        String str = y3fVar.x;
        String str2 = y3fVar.r;
        String str3 = y3fVar.n;
        String str4 = y3fVar.h;
        byte[] bArr = y3fVar.e;
        long j = y3fVar.a;
        int i4 = 0;
        if (j != 0) {
            i = kkd.s(j) + kkd.t(1);
        } else {
            i = 0;
        }
        d4f[] d4fVarArr = y3fVar.d;
        if (d4fVarArr != null && d4fVarArr.length > 0) {
            int i5 = 0;
            while (true) {
                d4f[] d4fVarArr2 = y3fVar.d;
                if (i5 >= d4fVarArr2.length) {
                    break;
                }
                d4f d4fVar = d4fVarArr2[i5];
                i5++;
            }
        }
        byte[] bArr2 = obe.b;
        if (!Arrays.equals(bArr, bArr2)) {
            i += kkd.u(bArr.length) + bArr.length + kkd.t(4);
        }
        if (!Arrays.equals(y3fVar.f, bArr2)) {
            byte[] bArr3 = y3fVar.f;
            i += kkd.u(bArr3.length) + bArr3.length + kkd.t(6);
        }
        if (str4 != null && !str4.equals("")) {
            i += kkd.n(8, str4);
        }
        int i6 = y3fVar.c;
        if (i6 != 0) {
            int t = kkd.t(11);
            if (i6 >= 0) {
                i3 = kkd.u(i6);
            } else {
                i3 = 10;
            }
            i += i3 + t;
        }
        if (str3 != null && !str3.equals("")) {
            i += kkd.n(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            i += kkd.n(14, str2);
        }
        long j2 = y3fVar.s;
        if (j2 != 180000) {
            i += kkd.s((j2 << 1) ^ (j2 >> 63)) + kkd.t(15);
        }
        long j3 = y3fVar.b;
        if (j3 != 0) {
            i += kkd.s(j3) + kkd.t(17);
        }
        if (!Arrays.equals(y3fVar.w, bArr2)) {
            byte[] bArr4 = y3fVar.w;
            i += kkd.u(bArr4.length) + bArr4.length + kkd.t(18);
        }
        int[] iArr2 = y3fVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i7 = 0;
            while (true) {
                iArr = y3fVar.y;
                if (i4 >= iArr.length) {
                    break;
                }
                int i8 = iArr[i4];
                if (i8 >= 0) {
                    i2 = kkd.u(i8);
                } else {
                    i2 = 10;
                }
                i7 += i2;
                i4++;
            }
            i = i + i7 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            i += kkd.n(24, str);
        }
        if (y3fVar.H) {
            return kkd.t(25) + 1 + i;
        }
        return i;
    }

    public final sve d() {
        sve sveVar = (sve) super.clone();
        Object obj = qwe.a;
        return sveVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            ouf.a(null, this, new StringBuffer(), stringBuffer);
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
