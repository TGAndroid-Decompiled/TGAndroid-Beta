package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.Arrays;
public abstract class sde {
    public static final void b(sde sdeVar, byte[] bArr, int i) {
        try {
            ucd ucdVar = new ucd(i, bArr);
            sdeVar.a(ucdVar);
            ByteBuffer byteBuffer = (ByteBuffer) ucdVar.b;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            int remaining = byteBuffer.remaining();
            throw new IllegalStateException("Did not write as much data as expected, " + remaining + " bytes remaining.");
        } catch (IOException e) {
            fhc.g("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(ucd ucdVar);

    public final int c() {
        int i;
        int[] iArr;
        int i2;
        int i3;
        zle zleVar = (zle) this;
        String str = zleVar.x;
        String str2 = zleVar.r;
        String str3 = zleVar.n;
        String str4 = zleVar.h;
        byte[] bArr = zleVar.e;
        long j = zleVar.a;
        int i4 = 0;
        if (j != 0) {
            i = ucd.u(j) + ucd.v(1);
        } else {
            i = 0;
        }
        eme[] emeVarArr = zleVar.d;
        if (emeVarArr != null && emeVarArr.length > 0) {
            int i5 = 0;
            while (true) {
                eme[] emeVarArr2 = zleVar.d;
                if (i5 >= emeVarArr2.length) {
                    break;
                }
                eme emeVar = emeVarArr2[i5];
                i5++;
            }
        }
        byte[] bArr2 = uqd.b;
        if (!Arrays.equals(bArr, bArr2)) {
            i += ucd.w(bArr.length) + bArr.length + ucd.v(4);
        }
        if (!Arrays.equals(zleVar.f, bArr2)) {
            byte[] bArr3 = zleVar.f;
            i += ucd.w(bArr3.length) + bArr3.length + ucd.v(6);
        }
        if (str4 != null && !str4.equals("")) {
            i += ucd.o(8, str4);
        }
        int i6 = zleVar.c;
        if (i6 != 0) {
            int v = ucd.v(11);
            if (i6 >= 0) {
                i3 = ucd.w(i6);
            } else {
                i3 = 10;
            }
            i += i3 + v;
        }
        if (str3 != null && !str3.equals("")) {
            i += ucd.o(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            i += ucd.o(14, str2);
        }
        long j2 = zleVar.s;
        if (j2 != 180000) {
            i += ucd.u((j2 << 1) ^ (j2 >> 63)) + ucd.v(15);
        }
        long j3 = zleVar.b;
        if (j3 != 0) {
            i += ucd.u(j3) + ucd.v(17);
        }
        if (!Arrays.equals(zleVar.w, bArr2)) {
            byte[] bArr4 = zleVar.w;
            i += ucd.w(bArr4.length) + bArr4.length + ucd.v(18);
        }
        int[] iArr2 = zleVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i7 = 0;
            while (true) {
                iArr = zleVar.y;
                if (i4 >= iArr.length) {
                    break;
                }
                int i8 = iArr[i4];
                if (i8 >= 0) {
                    i2 = ucd.w(i8);
                } else {
                    i2 = 10;
                }
                i7 += i2;
                i4++;
            }
            i = i + i7 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            i += ucd.o(24, str);
        }
        if (zleVar.E) {
            return ucd.v(25) + 1 + i;
        }
        return i;
    }

    public final sde d() {
        sde sdeVar = (sde) super.clone();
        Object obj = qee.a;
        return sdeVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            jbf.a(null, this, new StringBuffer(), stringBuffer);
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
