package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.Arrays;
public abstract class ohe {
    public static final void b(ohe oheVar, byte[] bArr, int i) {
        try {
            rgd rgdVar = new rgd(i, bArr);
            oheVar.a(rgdVar);
            ByteBuffer byteBuffer = (ByteBuffer) rgdVar.b;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            int remaining = byteBuffer.remaining();
            throw new IllegalStateException("Did not write as much data as expected, " + remaining + " bytes remaining.");
        } catch (IOException e) {
            lec.g("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(rgd rgdVar);

    public final int c() {
        int i;
        int[] iArr;
        int i2;
        int i3;
        vpe vpeVar = (vpe) this;
        String str = vpeVar.x;
        String str2 = vpeVar.r;
        String str3 = vpeVar.n;
        String str4 = vpeVar.h;
        byte[] bArr = vpeVar.e;
        long j = vpeVar.a;
        int i4 = 0;
        if (j != 0) {
            i = rgd.u(j) + rgd.v(1);
        } else {
            i = 0;
        }
        aqe[] aqeVarArr = vpeVar.d;
        if (aqeVarArr != null && aqeVarArr.length > 0) {
            int i5 = 0;
            while (true) {
                aqe[] aqeVarArr2 = vpeVar.d;
                if (i5 >= aqeVarArr2.length) {
                    break;
                }
                aqe aqeVar = aqeVarArr2[i5];
                i5++;
            }
        }
        byte[] bArr2 = sud.b;
        if (!Arrays.equals(bArr, bArr2)) {
            i += rgd.w(bArr.length) + bArr.length + rgd.v(4);
        }
        if (!Arrays.equals(vpeVar.f, bArr2)) {
            byte[] bArr3 = vpeVar.f;
            i += rgd.w(bArr3.length) + bArr3.length + rgd.v(6);
        }
        if (str4 != null && !str4.equals("")) {
            i += rgd.q(8, str4);
        }
        int i6 = vpeVar.c;
        if (i6 != 0) {
            int v = rgd.v(11);
            if (i6 >= 0) {
                i3 = rgd.w(i6);
            } else {
                i3 = 10;
            }
            i += i3 + v;
        }
        if (str3 != null && !str3.equals("")) {
            i += rgd.q(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            i += rgd.q(14, str2);
        }
        long j2 = vpeVar.s;
        if (j2 != 180000) {
            i += rgd.u((j2 << 1) ^ (j2 >> 63)) + rgd.v(15);
        }
        long j3 = vpeVar.b;
        if (j3 != 0) {
            i += rgd.u(j3) + rgd.v(17);
        }
        if (!Arrays.equals(vpeVar.w, bArr2)) {
            byte[] bArr4 = vpeVar.w;
            i += rgd.w(bArr4.length) + bArr4.length + rgd.v(18);
        }
        int[] iArr2 = vpeVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i7 = 0;
            while (true) {
                iArr = vpeVar.y;
                if (i4 >= iArr.length) {
                    break;
                }
                int i8 = iArr[i4];
                if (i8 >= 0) {
                    i2 = rgd.w(i8);
                } else {
                    i2 = 10;
                }
                i7 += i2;
                i4++;
            }
            i = i + i7 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            i += rgd.q(24, str);
        }
        if (vpeVar.E) {
            return rgd.v(25) + 1 + i;
        }
        return i;
    }

    public final ohe d() {
        ohe oheVar = (ohe) super.clone();
        Object obj = mie.a;
        return oheVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            mff.a(null, this, new StringBuffer(), stringBuffer);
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
