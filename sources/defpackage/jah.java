package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
public abstract class jah {
    public static final void b(jah jahVar, byte[] bArr, int i) {
        try {
            ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
            ?? obj = new Object();
            obj.a = wrap;
            wrap.order(ByteOrder.LITTLE_ENDIAN);
            jahVar.a(obj);
            ByteBuffer byteBuffer = obj.a;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            int remaining = byteBuffer.remaining();
            throw new IllegalStateException("Did not write as much data as expected, " + remaining + " bytes remaining.");
        } catch (IOException e) {
            cze.g("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(pb6 pb6Var);

    public final int c() {
        int i;
        int[] iArr;
        int i2;
        int i3;
        oih oihVar = (oih) this;
        String str = oihVar.x;
        String str2 = oihVar.r;
        String str3 = oihVar.n;
        String str4 = oihVar.h;
        byte[] bArr = oihVar.e;
        long j = oihVar.a;
        int i4 = 0;
        if (j != 0) {
            i = pb6.j(j) + pb6.k(1);
        } else {
            i = 0;
        }
        tih[] tihVarArr = oihVar.d;
        if (tihVarArr != null && tihVarArr.length > 0) {
            int i5 = 0;
            while (true) {
                tih[] tihVarArr2 = oihVar.d;
                if (i5 >= tihVarArr2.length) {
                    break;
                }
                tih tihVar = tihVarArr2[i5];
                i5++;
            }
        }
        byte[] bArr2 = fqg.b;
        if (!Arrays.equals(bArr, bArr2)) {
            i += pb6.l(bArr.length) + bArr.length + pb6.k(4);
        }
        if (!Arrays.equals(oihVar.f, bArr2)) {
            byte[] bArr3 = oihVar.f;
            i += pb6.l(bArr3.length) + bArr3.length + pb6.k(6);
        }
        if (str4 != null && !str4.equals("")) {
            i += pb6.f(8, str4);
        }
        int i6 = oihVar.c;
        if (i6 != 0) {
            int k = pb6.k(11);
            if (i6 >= 0) {
                i3 = pb6.l(i6);
            } else {
                i3 = 10;
            }
            i += i3 + k;
        }
        if (str3 != null && !str3.equals("")) {
            i += pb6.f(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            i += pb6.f(14, str2);
        }
        long j2 = oihVar.s;
        if (j2 != 180000) {
            i += pb6.j((j2 << 1) ^ (j2 >> 63)) + pb6.k(15);
        }
        long j3 = oihVar.b;
        if (j3 != 0) {
            i += pb6.j(j3) + pb6.k(17);
        }
        if (!Arrays.equals(oihVar.w, bArr2)) {
            byte[] bArr4 = oihVar.w;
            i += pb6.l(bArr4.length) + bArr4.length + pb6.k(18);
        }
        int[] iArr2 = oihVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i7 = 0;
            while (true) {
                iArr = oihVar.y;
                if (i4 >= iArr.length) {
                    break;
                }
                int i8 = iArr[i4];
                if (i8 >= 0) {
                    i2 = pb6.l(i8);
                } else {
                    i2 = 10;
                }
                i7 += i2;
                i4++;
            }
            i = i + i7 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            i += pb6.f(24, str);
        }
        if (oihVar.H) {
            return pb6.k(25) + 1 + i;
        }
        return i;
    }

    public final jah d() {
        jah jahVar = (jah) super.clone();
        Object obj = hbh.a;
        return jahVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            mai.a(null, this, new StringBuffer(), stringBuffer);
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
