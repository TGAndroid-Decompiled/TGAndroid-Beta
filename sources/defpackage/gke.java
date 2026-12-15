package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
public abstract class gke {
    public static final void b(gke gkeVar, byte[] bArr, int i) {
        try {
            ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
            ?? obj = new Object();
            obj.a = wrap;
            wrap.order(ByteOrder.LITTLE_ENDIAN);
            gkeVar.a(obj);
            ByteBuffer byteBuffer = (ByteBuffer) obj.a;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            int remaining = byteBuffer.remaining();
            throw new IllegalStateException("Did not write as much data as expected, " + remaining + " bytes remaining.");
        } catch (IOException e) {
            rfc.h("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(q1e q1eVar);

    public final int c() {
        int i;
        int[] iArr;
        int i2;
        int i3;
        nse nseVar = (nse) this;
        String str = nseVar.x;
        String str2 = nseVar.r;
        String str3 = nseVar.n;
        String str4 = nseVar.h;
        byte[] bArr = nseVar.e;
        long j = nseVar.a;
        int i4 = 0;
        if (j != 0) {
            i = q1e.l(j) + q1e.m(1);
        } else {
            i = 0;
        }
        sse[] sseVarArr = nseVar.d;
        if (sseVarArr != null && sseVarArr.length > 0) {
            int i5 = 0;
            while (true) {
                sse[] sseVarArr2 = nseVar.d;
                if (i5 >= sseVarArr2.length) {
                    break;
                }
                sse sseVar = sseVarArr2[i5];
                i5++;
            }
        }
        byte[] bArr2 = jxd.b;
        if (!Arrays.equals(bArr, bArr2)) {
            i += q1e.n(bArr.length) + bArr.length + q1e.m(4);
        }
        if (!Arrays.equals(nseVar.f, bArr2)) {
            byte[] bArr3 = nseVar.f;
            i += q1e.n(bArr3.length) + bArr3.length + q1e.m(6);
        }
        if (str4 != null && !str4.equals("")) {
            i += q1e.h(8, str4);
        }
        int i6 = nseVar.c;
        if (i6 != 0) {
            int m = q1e.m(11);
            if (i6 >= 0) {
                i3 = q1e.n(i6);
            } else {
                i3 = 10;
            }
            i += i3 + m;
        }
        if (str3 != null && !str3.equals("")) {
            i += q1e.h(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            i += q1e.h(14, str2);
        }
        long j2 = nseVar.s;
        if (j2 != 180000) {
            i += q1e.l((j2 << 1) ^ (j2 >> 63)) + q1e.m(15);
        }
        long j3 = nseVar.b;
        if (j3 != 0) {
            i += q1e.l(j3) + q1e.m(17);
        }
        if (!Arrays.equals(nseVar.w, bArr2)) {
            byte[] bArr4 = nseVar.w;
            i += q1e.n(bArr4.length) + bArr4.length + q1e.m(18);
        }
        int[] iArr2 = nseVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i7 = 0;
            while (true) {
                iArr = nseVar.y;
                if (i4 >= iArr.length) {
                    break;
                }
                int i8 = iArr[i4];
                if (i8 >= 0) {
                    i2 = q1e.n(i8);
                } else {
                    i2 = 10;
                }
                i7 += i2;
                i4++;
            }
            i = i + i7 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            i += q1e.h(24, str);
        }
        if (nseVar.E) {
            return q1e.m(25) + 1 + i;
        }
        return i;
    }

    public final gke d() {
        gke gkeVar = (gke) super.clone();
        Object obj = ele.a;
        return gkeVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            fif.a(null, this, new StringBuffer(), stringBuffer);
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
