package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
public abstract class vee {
    public static final void b(vee veeVar, byte[] bArr, int i) {
        try {
            ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
            ?? obj = new Object();
            obj.a = wrap;
            wrap.order(ByteOrder.LITTLE_ENDIAN);
            veeVar.a(obj);
            ByteBuffer byteBuffer = (ByteBuffer) obj.a;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            int remaining = byteBuffer.remaining();
            throw new IllegalStateException("Did not write as much data as expected, " + remaining + " bytes remaining.");
        } catch (IOException e) {
            nic.g("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(v3e v3eVar);

    public final int c() {
        int i;
        int[] iArr;
        int i2;
        int i3;
        cne cneVar = (cne) this;
        String str = cneVar.x;
        String str2 = cneVar.r;
        String str3 = cneVar.n;
        String str4 = cneVar.h;
        byte[] bArr = cneVar.e;
        long j = cneVar.a;
        int i4 = 0;
        if (j != 0) {
            i = v3e.k(j) + v3e.l(1);
        } else {
            i = 0;
        }
        hne[] hneVarArr = cneVar.d;
        if (hneVarArr != null && hneVarArr.length > 0) {
            int i5 = 0;
            while (true) {
                hne[] hneVarArr2 = cneVar.d;
                if (i5 >= hneVarArr2.length) {
                    break;
                }
                hne hneVar = hneVarArr2[i5];
                i5++;
            }
        }
        byte[] bArr2 = yrd.b;
        if (!Arrays.equals(bArr, bArr2)) {
            i += v3e.m(bArr.length) + bArr.length + v3e.l(4);
        }
        if (!Arrays.equals(cneVar.f, bArr2)) {
            byte[] bArr3 = cneVar.f;
            i += v3e.m(bArr3.length) + bArr3.length + v3e.l(6);
        }
        if (str4 != null && !str4.equals("")) {
            i += v3e.g(8, str4);
        }
        int i6 = cneVar.c;
        if (i6 != 0) {
            int l = v3e.l(11);
            if (i6 >= 0) {
                i3 = v3e.m(i6);
            } else {
                i3 = 10;
            }
            i += i3 + l;
        }
        if (str3 != null && !str3.equals("")) {
            i += v3e.g(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            i += v3e.g(14, str2);
        }
        long j2 = cneVar.s;
        if (j2 != 180000) {
            i += v3e.k((j2 << 1) ^ (j2 >> 63)) + v3e.l(15);
        }
        long j3 = cneVar.b;
        if (j3 != 0) {
            i += v3e.k(j3) + v3e.l(17);
        }
        if (!Arrays.equals(cneVar.w, bArr2)) {
            byte[] bArr4 = cneVar.w;
            i += v3e.m(bArr4.length) + bArr4.length + v3e.l(18);
        }
        int[] iArr2 = cneVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i7 = 0;
            while (true) {
                iArr = cneVar.y;
                if (i4 >= iArr.length) {
                    break;
                }
                int i8 = iArr[i4];
                if (i8 >= 0) {
                    i2 = v3e.m(i8);
                } else {
                    i2 = 10;
                }
                i7 += i2;
                i4++;
            }
            i = i + i7 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            i += v3e.g(24, str);
        }
        if (cneVar.E) {
            return v3e.l(25) + 1 + i;
        }
        return i;
    }

    public final vee d() {
        vee veeVar = (vee) super.clone();
        Object obj = tfe.a;
        return veeVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            ocf.a(null, this, new StringBuffer(), stringBuffer);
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
