package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.Arrays;
public abstract class ufe {
    public static final void b(ufe ufeVar, byte[] bArr, int i) {
        try {
            xed xedVar = new xed(i, bArr);
            ufeVar.a(xedVar);
            ByteBuffer byteBuffer = (ByteBuffer) xedVar.b;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            int remaining = byteBuffer.remaining();
            throw new IllegalStateException("Did not write as much data as expected, " + remaining + " bytes remaining.");
        } catch (IOException e) {
            rkc.f("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(xed xedVar);

    public final int c() {
        int i;
        int[] iArr;
        int i2;
        int i3;
        boe boeVar = (boe) this;
        String str = boeVar.x;
        String str2 = boeVar.r;
        String str3 = boeVar.n;
        String str4 = boeVar.h;
        byte[] bArr = boeVar.e;
        long j = boeVar.a;
        int i4 = 0;
        if (j != 0) {
            i = xed.u(j) + xed.v(1);
        } else {
            i = 0;
        }
        goe[] goeVarArr = boeVar.d;
        if (goeVarArr != null && goeVarArr.length > 0) {
            int i5 = 0;
            while (true) {
                goe[] goeVarArr2 = boeVar.d;
                if (i5 >= goeVarArr2.length) {
                    break;
                }
                goe goeVar = goeVarArr2[i5];
                i5++;
            }
        }
        byte[] bArr2 = ysd.b;
        if (!Arrays.equals(bArr, bArr2)) {
            i += xed.w(bArr.length) + bArr.length + xed.v(4);
        }
        if (!Arrays.equals(boeVar.f, bArr2)) {
            byte[] bArr3 = boeVar.f;
            i += xed.w(bArr3.length) + bArr3.length + xed.v(6);
        }
        if (str4 != null && !str4.equals("")) {
            i += xed.q(8, str4);
        }
        int i6 = boeVar.c;
        if (i6 != 0) {
            int v = xed.v(11);
            if (i6 >= 0) {
                i3 = xed.w(i6);
            } else {
                i3 = 10;
            }
            i += i3 + v;
        }
        if (str3 != null && !str3.equals("")) {
            i += xed.q(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            i += xed.q(14, str2);
        }
        long j2 = boeVar.s;
        if (j2 != 180000) {
            i += xed.u((j2 << 1) ^ (j2 >> 63)) + xed.v(15);
        }
        long j3 = boeVar.b;
        if (j3 != 0) {
            i += xed.u(j3) + xed.v(17);
        }
        if (!Arrays.equals(boeVar.w, bArr2)) {
            byte[] bArr4 = boeVar.w;
            i += xed.w(bArr4.length) + bArr4.length + xed.v(18);
        }
        int[] iArr2 = boeVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i7 = 0;
            while (true) {
                iArr = boeVar.y;
                if (i4 >= iArr.length) {
                    break;
                }
                int i8 = iArr[i4];
                if (i8 >= 0) {
                    i2 = xed.w(i8);
                } else {
                    i2 = 10;
                }
                i7 += i2;
                i4++;
            }
            i = i + i7 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            i += xed.q(24, str);
        }
        if (boeVar.E) {
            return xed.v(25) + 1 + i;
        }
        return i;
    }

    public final ufe d() {
        ufe ufeVar = (ufe) super.clone();
        Object obj = sge.a;
        return ufeVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            odf.a(null, this, new StringBuffer(), stringBuffer);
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
