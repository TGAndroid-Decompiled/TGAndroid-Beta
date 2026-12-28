package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
public abstract class p6h {
    public static final void b(p6h p6hVar, byte[] bArr, int i) {
        try {
            ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
            ?? obj = new Object();
            obj.a = wrap;
            wrap.order(ByteOrder.LITTLE_ENDIAN);
            p6hVar.a(obj);
            ByteBuffer byteBuffer = obj.a;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            int remaining = byteBuffer.remaining();
            throw new IllegalStateException("Did not write as much data as expected, " + remaining + " bytes remaining.");
        } catch (IOException e) {
            wte.i("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(lb6 lb6Var);

    public final int c() {
        int i;
        int[] iArr;
        int i2;
        int i3;
        ueh uehVar = (ueh) this;
        String str = uehVar.x;
        String str2 = uehVar.r;
        String str3 = uehVar.n;
        String str4 = uehVar.h;
        byte[] bArr = uehVar.e;
        long j = uehVar.a;
        int i4 = 0;
        if (j != 0) {
            i = lb6.j(j) + lb6.k(1);
        } else {
            i = 0;
        }
        zeh[] zehVarArr = uehVar.d;
        if (zehVarArr != null && zehVarArr.length > 0) {
            int i5 = 0;
            while (true) {
                zeh[] zehVarArr2 = uehVar.d;
                if (i5 >= zehVarArr2.length) {
                    break;
                }
                zeh zehVar = zehVarArr2[i5];
                i5++;
            }
        }
        byte[] bArr2 = rmg.b;
        if (!Arrays.equals(bArr, bArr2)) {
            i += lb6.l(bArr.length) + bArr.length + lb6.k(4);
        }
        if (!Arrays.equals(uehVar.f, bArr2)) {
            byte[] bArr3 = uehVar.f;
            i += lb6.l(bArr3.length) + bArr3.length + lb6.k(6);
        }
        if (str4 != null && !str4.equals("")) {
            i += lb6.f(8, str4);
        }
        int i6 = uehVar.c;
        if (i6 != 0) {
            int k = lb6.k(11);
            if (i6 >= 0) {
                i3 = lb6.l(i6);
            } else {
                i3 = 10;
            }
            i += i3 + k;
        }
        if (str3 != null && !str3.equals("")) {
            i += lb6.f(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            i += lb6.f(14, str2);
        }
        long j2 = uehVar.s;
        if (j2 != 180000) {
            i += lb6.j((j2 << 1) ^ (j2 >> 63)) + lb6.k(15);
        }
        long j3 = uehVar.b;
        if (j3 != 0) {
            i += lb6.j(j3) + lb6.k(17);
        }
        if (!Arrays.equals(uehVar.w, bArr2)) {
            byte[] bArr4 = uehVar.w;
            i += lb6.l(bArr4.length) + bArr4.length + lb6.k(18);
        }
        int[] iArr2 = uehVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i7 = 0;
            while (true) {
                iArr = uehVar.y;
                if (i4 >= iArr.length) {
                    break;
                }
                int i8 = iArr[i4];
                if (i8 >= 0) {
                    i2 = lb6.l(i8);
                } else {
                    i2 = 10;
                }
                i7 += i2;
                i4++;
            }
            i = i + i7 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            i += lb6.f(24, str);
        }
        if (uehVar.H) {
            return lb6.k(25) + 1 + i;
        }
        return i;
    }

    public final p6h d() {
        p6h p6hVar = (p6h) super.clone();
        Object obj = n7h.a;
        return p6hVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            v6i.a(null, this, new StringBuffer(), stringBuffer);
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
