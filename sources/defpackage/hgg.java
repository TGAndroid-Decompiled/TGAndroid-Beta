package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
public abstract class hgg {
    public static final void b(hgg hggVar, byte[] bArr, int i) {
        try {
            ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
            ?? obj = new Object();
            obj.a = wrap;
            wrap.order(ByteOrder.LITTLE_ENDIAN);
            hggVar.a(obj);
            ByteBuffer byteBuffer = obj.a;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            int remaining = byteBuffer.remaining();
            throw new IllegalStateException("Did not write as much data as expected, " + remaining + " bytes remaining.");
        } catch (IOException e) {
            zwd.h("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(ph6 ph6Var);

    public final int c() {
        int i;
        int[] iArr;
        int i2;
        int i3;
        nog nogVar = (nog) this;
        String str = nogVar.x;
        String str2 = nogVar.r;
        String str3 = nogVar.n;
        String str4 = nogVar.h;
        byte[] bArr = nogVar.e;
        long j = nogVar.a;
        int i4 = 0;
        if (j != 0) {
            i = ph6.j(j) + ph6.k(1);
        } else {
            i = 0;
        }
        sog[] sogVarArr = nogVar.d;
        if (sogVarArr != null && sogVarArr.length > 0) {
            int i5 = 0;
            while (true) {
                sog[] sogVarArr2 = nogVar.d;
                if (i5 >= sogVarArr2.length) {
                    break;
                }
                sog sogVar = sogVarArr2[i5];
                i5++;
            }
        }
        byte[] bArr2 = ewf.b;
        if (!Arrays.equals(bArr, bArr2)) {
            i += ph6.l(bArr.length) + bArr.length + ph6.k(4);
        }
        if (!Arrays.equals(nogVar.f, bArr2)) {
            byte[] bArr3 = nogVar.f;
            i += ph6.l(bArr3.length) + bArr3.length + ph6.k(6);
        }
        if (str4 != null && !str4.equals("")) {
            i += ph6.f(8, str4);
        }
        int i6 = nogVar.c;
        if (i6 != 0) {
            int k = ph6.k(11);
            if (i6 >= 0) {
                i3 = ph6.l(i6);
            } else {
                i3 = 10;
            }
            i += i3 + k;
        }
        if (str3 != null && !str3.equals("")) {
            i += ph6.f(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            i += ph6.f(14, str2);
        }
        long j2 = nogVar.s;
        if (j2 != 180000) {
            i += ph6.j((j2 << 1) ^ (j2 >> 63)) + ph6.k(15);
        }
        long j3 = nogVar.b;
        if (j3 != 0) {
            i += ph6.j(j3) + ph6.k(17);
        }
        if (!Arrays.equals(nogVar.w, bArr2)) {
            byte[] bArr4 = nogVar.w;
            i += ph6.l(bArr4.length) + bArr4.length + ph6.k(18);
        }
        int[] iArr2 = nogVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i7 = 0;
            while (true) {
                iArr = nogVar.y;
                if (i4 >= iArr.length) {
                    break;
                }
                int i8 = iArr[i4];
                if (i8 >= 0) {
                    i2 = ph6.l(i8);
                } else {
                    i2 = 10;
                }
                i7 += i2;
                i4++;
            }
            i = i + i7 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            i += ph6.f(24, str);
        }
        if (nogVar.H) {
            return ph6.k(25) + 1 + i;
        }
        return i;
    }

    public final hgg d() {
        hgg hggVar = (hgg) super.clone();
        Object obj = fhg.a;
        return hggVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            ofh.a(null, this, new StringBuffer(), stringBuffer);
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
