package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
public abstract class cke {
    public static final void b(cke ckeVar, byte[] bArr, int i) {
        try {
            ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
            ?? obj = new Object();
            obj.a = wrap;
            wrap.order(ByteOrder.LITTLE_ENDIAN);
            ckeVar.a(obj);
            ByteBuffer byteBuffer = (ByteBuffer) obj.a;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            int remaining = byteBuffer.remaining();
            throw new IllegalStateException("Did not write as much data as expected, " + remaining + " bytes remaining.");
        } catch (IOException e) {
            nfc.h("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(m1e m1eVar);

    public final int c() {
        int i;
        int[] iArr;
        int i2;
        int i3;
        jse jseVar = (jse) this;
        String str = jseVar.x;
        String str2 = jseVar.r;
        String str3 = jseVar.n;
        String str4 = jseVar.h;
        byte[] bArr = jseVar.e;
        long j = jseVar.a;
        int i4 = 0;
        if (j != 0) {
            i = m1e.l(j) + m1e.m(1);
        } else {
            i = 0;
        }
        ose[] oseVarArr = jseVar.d;
        if (oseVarArr != null && oseVarArr.length > 0) {
            int i5 = 0;
            while (true) {
                ose[] oseVarArr2 = jseVar.d;
                if (i5 >= oseVarArr2.length) {
                    break;
                }
                ose oseVar = oseVarArr2[i5];
                i5++;
            }
        }
        byte[] bArr2 = fxd.b;
        if (!Arrays.equals(bArr, bArr2)) {
            i += m1e.n(bArr.length) + bArr.length + m1e.m(4);
        }
        if (!Arrays.equals(jseVar.f, bArr2)) {
            byte[] bArr3 = jseVar.f;
            i += m1e.n(bArr3.length) + bArr3.length + m1e.m(6);
        }
        if (str4 != null && !str4.equals("")) {
            i += m1e.h(8, str4);
        }
        int i6 = jseVar.c;
        if (i6 != 0) {
            int m = m1e.m(11);
            if (i6 >= 0) {
                i3 = m1e.n(i6);
            } else {
                i3 = 10;
            }
            i += i3 + m;
        }
        if (str3 != null && !str3.equals("")) {
            i += m1e.h(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            i += m1e.h(14, str2);
        }
        long j2 = jseVar.s;
        if (j2 != 180000) {
            i += m1e.l((j2 << 1) ^ (j2 >> 63)) + m1e.m(15);
        }
        long j3 = jseVar.b;
        if (j3 != 0) {
            i += m1e.l(j3) + m1e.m(17);
        }
        if (!Arrays.equals(jseVar.w, bArr2)) {
            byte[] bArr4 = jseVar.w;
            i += m1e.n(bArr4.length) + bArr4.length + m1e.m(18);
        }
        int[] iArr2 = jseVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i7 = 0;
            while (true) {
                iArr = jseVar.y;
                if (i4 >= iArr.length) {
                    break;
                }
                int i8 = iArr[i4];
                if (i8 >= 0) {
                    i2 = m1e.n(i8);
                } else {
                    i2 = 10;
                }
                i7 += i2;
                i4++;
            }
            i = i + i7 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            i += m1e.h(24, str);
        }
        if (jseVar.E) {
            return m1e.m(25) + 1 + i;
        }
        return i;
    }

    public final cke d() {
        cke ckeVar = (cke) super.clone();
        Object obj = ale.a;
        return ckeVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            bif.a(null, this, new StringBuffer(), stringBuffer);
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
