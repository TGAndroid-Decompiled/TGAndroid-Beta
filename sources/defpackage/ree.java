package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
public abstract class ree {
    public static final void b(ree reeVar, byte[] bArr, int i) {
        try {
            ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
            ?? obj = new Object();
            obj.a = wrap;
            wrap.order(ByteOrder.LITTLE_ENDIAN);
            reeVar.a(obj);
            ByteBuffer byteBuffer = (ByteBuffer) obj.a;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            int remaining = byteBuffer.remaining();
            throw new IllegalStateException("Did not write as much data as expected, " + remaining + " bytes remaining.");
        } catch (IOException e) {
            hic.g("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(r3e r3eVar);

    public final int c() {
        int i;
        int[] iArr;
        int i2;
        int i3;
        yme ymeVar = (yme) this;
        String str = ymeVar.x;
        String str2 = ymeVar.r;
        String str3 = ymeVar.n;
        String str4 = ymeVar.h;
        byte[] bArr = ymeVar.e;
        long j = ymeVar.a;
        int i4 = 0;
        if (j != 0) {
            i = r3e.k(j) + r3e.l(1);
        } else {
            i = 0;
        }
        dne[] dneVarArr = ymeVar.d;
        if (dneVarArr != null && dneVarArr.length > 0) {
            int i5 = 0;
            while (true) {
                dne[] dneVarArr2 = ymeVar.d;
                if (i5 >= dneVarArr2.length) {
                    break;
                }
                dne dneVar = dneVarArr2[i5];
                i5++;
            }
        }
        byte[] bArr2 = urd.b;
        if (!Arrays.equals(bArr, bArr2)) {
            i += r3e.m(bArr.length) + bArr.length + r3e.l(4);
        }
        if (!Arrays.equals(ymeVar.f, bArr2)) {
            byte[] bArr3 = ymeVar.f;
            i += r3e.m(bArr3.length) + bArr3.length + r3e.l(6);
        }
        if (str4 != null && !str4.equals("")) {
            i += r3e.g(8, str4);
        }
        int i6 = ymeVar.c;
        if (i6 != 0) {
            int l = r3e.l(11);
            if (i6 >= 0) {
                i3 = r3e.m(i6);
            } else {
                i3 = 10;
            }
            i += i3 + l;
        }
        if (str3 != null && !str3.equals("")) {
            i += r3e.g(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            i += r3e.g(14, str2);
        }
        long j2 = ymeVar.s;
        if (j2 != 180000) {
            i += r3e.k((j2 << 1) ^ (j2 >> 63)) + r3e.l(15);
        }
        long j3 = ymeVar.b;
        if (j3 != 0) {
            i += r3e.k(j3) + r3e.l(17);
        }
        if (!Arrays.equals(ymeVar.w, bArr2)) {
            byte[] bArr4 = ymeVar.w;
            i += r3e.m(bArr4.length) + bArr4.length + r3e.l(18);
        }
        int[] iArr2 = ymeVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i7 = 0;
            while (true) {
                iArr = ymeVar.y;
                if (i4 >= iArr.length) {
                    break;
                }
                int i8 = iArr[i4];
                if (i8 >= 0) {
                    i2 = r3e.m(i8);
                } else {
                    i2 = 10;
                }
                i7 += i2;
                i4++;
            }
            i = i + i7 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            i += r3e.g(24, str);
        }
        if (ymeVar.E) {
            return r3e.l(25) + 1 + i;
        }
        return i;
    }

    public final ree d() {
        ree reeVar = (ree) super.clone();
        Object obj = pfe.a;
        return reeVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            kcf.a(null, this, new StringBuffer(), stringBuffer);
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
