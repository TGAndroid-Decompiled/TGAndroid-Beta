package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.Arrays;
public abstract class tfe {
    public static final void b(tfe tfeVar, byte[] bArr, int i) {
        try {
            wed wedVar = new wed(i, bArr);
            tfeVar.a(wedVar);
            ByteBuffer byteBuffer = (ByteBuffer) wedVar.b;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            int remaining = byteBuffer.remaining();
            throw new IllegalStateException("Did not write as much data as expected, " + remaining + " bytes remaining.");
        } catch (IOException e) {
            qkc.f("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(wed wedVar);

    public final int c() {
        int i;
        int[] iArr;
        int i2;
        int i3;
        aoe aoeVar = (aoe) this;
        String str = aoeVar.x;
        String str2 = aoeVar.r;
        String str3 = aoeVar.n;
        String str4 = aoeVar.h;
        byte[] bArr = aoeVar.e;
        long j = aoeVar.a;
        int i4 = 0;
        if (j != 0) {
            i = wed.u(j) + wed.v(1);
        } else {
            i = 0;
        }
        foe[] foeVarArr = aoeVar.d;
        if (foeVarArr != null && foeVarArr.length > 0) {
            int i5 = 0;
            while (true) {
                foe[] foeVarArr2 = aoeVar.d;
                if (i5 >= foeVarArr2.length) {
                    break;
                }
                foe foeVar = foeVarArr2[i5];
                i5++;
            }
        }
        byte[] bArr2 = xsd.b;
        if (!Arrays.equals(bArr, bArr2)) {
            i += wed.w(bArr.length) + bArr.length + wed.v(4);
        }
        if (!Arrays.equals(aoeVar.f, bArr2)) {
            byte[] bArr3 = aoeVar.f;
            i += wed.w(bArr3.length) + bArr3.length + wed.v(6);
        }
        if (str4 != null && !str4.equals("")) {
            i += wed.q(8, str4);
        }
        int i6 = aoeVar.c;
        if (i6 != 0) {
            int v = wed.v(11);
            if (i6 >= 0) {
                i3 = wed.w(i6);
            } else {
                i3 = 10;
            }
            i += i3 + v;
        }
        if (str3 != null && !str3.equals("")) {
            i += wed.q(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            i += wed.q(14, str2);
        }
        long j2 = aoeVar.s;
        if (j2 != 180000) {
            i += wed.u((j2 << 1) ^ (j2 >> 63)) + wed.v(15);
        }
        long j3 = aoeVar.b;
        if (j3 != 0) {
            i += wed.u(j3) + wed.v(17);
        }
        if (!Arrays.equals(aoeVar.w, bArr2)) {
            byte[] bArr4 = aoeVar.w;
            i += wed.w(bArr4.length) + bArr4.length + wed.v(18);
        }
        int[] iArr2 = aoeVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i7 = 0;
            while (true) {
                iArr = aoeVar.y;
                if (i4 >= iArr.length) {
                    break;
                }
                int i8 = iArr[i4];
                if (i8 >= 0) {
                    i2 = wed.w(i8);
                } else {
                    i2 = 10;
                }
                i7 += i2;
                i4++;
            }
            i = i + i7 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            i += wed.q(24, str);
        }
        if (aoeVar.E) {
            return wed.v(25) + 1 + i;
        }
        return i;
    }

    public final tfe d() {
        tfe tfeVar = (tfe) super.clone();
        Object obj = rge.a;
        return tfeVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            ndf.a(null, this, new StringBuffer(), stringBuffer);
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
