package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
public abstract class sje {
    public static final void b(sje sjeVar, byte[] bArr, int i) {
        try {
            ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
            ?? obj = new Object();
            obj.a = wrap;
            wrap.order(ByteOrder.LITTLE_ENDIAN);
            sjeVar.a(obj);
            ByteBuffer byteBuffer = (ByteBuffer) obj.a;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            int remaining = byteBuffer.remaining();
            throw new IllegalStateException("Did not write as much data as expected, " + remaining + " bytes remaining.");
        } catch (IOException e) {
            gfc.h("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(c1e c1eVar);

    public final int c() {
        int i;
        int[] iArr;
        int i2;
        int i3;
        zre zreVar = (zre) this;
        String str = zreVar.x;
        String str2 = zreVar.r;
        String str3 = zreVar.n;
        String str4 = zreVar.h;
        byte[] bArr = zreVar.e;
        long j = zreVar.a;
        int i4 = 0;
        if (j != 0) {
            i = c1e.l(j) + c1e.m(1);
        } else {
            i = 0;
        }
        ese[] eseVarArr = zreVar.d;
        if (eseVarArr != null && eseVarArr.length > 0) {
            int i5 = 0;
            while (true) {
                ese[] eseVarArr2 = zreVar.d;
                if (i5 >= eseVarArr2.length) {
                    break;
                }
                ese eseVar = eseVarArr2[i5];
                i5++;
            }
        }
        byte[] bArr2 = vwd.b;
        if (!Arrays.equals(bArr, bArr2)) {
            i += c1e.n(bArr.length) + bArr.length + c1e.m(4);
        }
        if (!Arrays.equals(zreVar.f, bArr2)) {
            byte[] bArr3 = zreVar.f;
            i += c1e.n(bArr3.length) + bArr3.length + c1e.m(6);
        }
        if (str4 != null && !str4.equals("")) {
            i += c1e.h(8, str4);
        }
        int i6 = zreVar.c;
        if (i6 != 0) {
            int m = c1e.m(11);
            if (i6 >= 0) {
                i3 = c1e.n(i6);
            } else {
                i3 = 10;
            }
            i += i3 + m;
        }
        if (str3 != null && !str3.equals("")) {
            i += c1e.h(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            i += c1e.h(14, str2);
        }
        long j2 = zreVar.s;
        if (j2 != 180000) {
            i += c1e.l((j2 << 1) ^ (j2 >> 63)) + c1e.m(15);
        }
        long j3 = zreVar.b;
        if (j3 != 0) {
            i += c1e.l(j3) + c1e.m(17);
        }
        if (!Arrays.equals(zreVar.w, bArr2)) {
            byte[] bArr4 = zreVar.w;
            i += c1e.n(bArr4.length) + bArr4.length + c1e.m(18);
        }
        int[] iArr2 = zreVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i7 = 0;
            while (true) {
                iArr = zreVar.y;
                if (i4 >= iArr.length) {
                    break;
                }
                int i8 = iArr[i4];
                if (i8 >= 0) {
                    i2 = c1e.n(i8);
                } else {
                    i2 = 10;
                }
                i7 += i2;
                i4++;
            }
            i = i + i7 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            i += c1e.h(24, str);
        }
        if (zreVar.E) {
            return c1e.m(25) + 1 + i;
        }
        return i;
    }

    public final sje d() {
        sje sjeVar = (sje) super.clone();
        Object obj = qke.a;
        return sjeVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            rhf.a(null, this, new StringBuffer(), stringBuffer);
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
