package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
public abstract class uee {
    public static final void b(uee ueeVar, byte[] bArr, int i) {
        try {
            ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
            ?? obj = new Object();
            obj.a = wrap;
            wrap.order(ByteOrder.LITTLE_ENDIAN);
            ueeVar.a(obj);
            ByteBuffer byteBuffer = (ByteBuffer) obj.a;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            int remaining = byteBuffer.remaining();
            throw new IllegalStateException("Did not write as much data as expected, " + remaining + " bytes remaining.");
        } catch (IOException e) {
            kic.g("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(u3e u3eVar);

    public final int c() {
        int i;
        int[] iArr;
        int i2;
        int i3;
        bne bneVar = (bne) this;
        String str = bneVar.x;
        String str2 = bneVar.r;
        String str3 = bneVar.n;
        String str4 = bneVar.h;
        byte[] bArr = bneVar.e;
        long j = bneVar.a;
        int i4 = 0;
        if (j != 0) {
            i = u3e.k(j) + u3e.l(1);
        } else {
            i = 0;
        }
        gne[] gneVarArr = bneVar.d;
        if (gneVarArr != null && gneVarArr.length > 0) {
            int i5 = 0;
            while (true) {
                gne[] gneVarArr2 = bneVar.d;
                if (i5 >= gneVarArr2.length) {
                    break;
                }
                gne gneVar = gneVarArr2[i5];
                i5++;
            }
        }
        byte[] bArr2 = xrd.b;
        if (!Arrays.equals(bArr, bArr2)) {
            i += u3e.m(bArr.length) + bArr.length + u3e.l(4);
        }
        if (!Arrays.equals(bneVar.f, bArr2)) {
            byte[] bArr3 = bneVar.f;
            i += u3e.m(bArr3.length) + bArr3.length + u3e.l(6);
        }
        if (str4 != null && !str4.equals("")) {
            i += u3e.g(8, str4);
        }
        int i6 = bneVar.c;
        if (i6 != 0) {
            int l = u3e.l(11);
            if (i6 >= 0) {
                i3 = u3e.m(i6);
            } else {
                i3 = 10;
            }
            i += i3 + l;
        }
        if (str3 != null && !str3.equals("")) {
            i += u3e.g(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            i += u3e.g(14, str2);
        }
        long j2 = bneVar.s;
        if (j2 != 180000) {
            i += u3e.k((j2 << 1) ^ (j2 >> 63)) + u3e.l(15);
        }
        long j3 = bneVar.b;
        if (j3 != 0) {
            i += u3e.k(j3) + u3e.l(17);
        }
        if (!Arrays.equals(bneVar.w, bArr2)) {
            byte[] bArr4 = bneVar.w;
            i += u3e.m(bArr4.length) + bArr4.length + u3e.l(18);
        }
        int[] iArr2 = bneVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i7 = 0;
            while (true) {
                iArr = bneVar.y;
                if (i4 >= iArr.length) {
                    break;
                }
                int i8 = iArr[i4];
                if (i8 >= 0) {
                    i2 = u3e.m(i8);
                } else {
                    i2 = 10;
                }
                i7 += i2;
                i4++;
            }
            i = i + i7 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            i += u3e.g(24, str);
        }
        if (bneVar.E) {
            return u3e.l(25) + 1 + i;
        }
        return i;
    }

    public final uee d() {
        uee ueeVar = (uee) super.clone();
        Object obj = sfe.a;
        return ueeVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            ncf.a(null, this, new StringBuffer(), stringBuffer);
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
