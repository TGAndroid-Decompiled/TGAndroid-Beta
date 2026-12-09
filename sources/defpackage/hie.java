package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.Arrays;
public abstract class hie {
    public static final void b(hie hieVar, byte[] bArr, int i) {
        try {
            sm9 sm9Var = new sm9(i, bArr);
            hieVar.a(sm9Var);
            ByteBuffer byteBuffer = (ByteBuffer) sm9Var.b;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            int remaining = byteBuffer.remaining();
            throw new IllegalStateException("Did not write as much data as expected, " + remaining + " bytes remaining.");
        } catch (IOException e) {
            ffc.g("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(sm9 sm9Var);

    public final int c() {
        int i;
        int[] iArr;
        int i2;
        int i3;
        oqe oqeVar = (oqe) this;
        String str = oqeVar.x;
        String str2 = oqeVar.r;
        String str3 = oqeVar.n;
        String str4 = oqeVar.h;
        byte[] bArr = oqeVar.e;
        long j = oqeVar.a;
        int i4 = 0;
        if (j != 0) {
            i = sm9.p0(j) + sm9.q0(1);
        } else {
            i = 0;
        }
        tqe[] tqeVarArr = oqeVar.d;
        if (tqeVarArr != null && tqeVarArr.length > 0) {
            int i5 = 0;
            while (true) {
                tqe[] tqeVarArr2 = oqeVar.d;
                if (i5 >= tqeVarArr2.length) {
                    break;
                }
                tqe tqeVar = tqeVarArr2[i5];
                i5++;
            }
        }
        byte[] bArr2 = kvd.b;
        if (!Arrays.equals(bArr, bArr2)) {
            i += sm9.r0(bArr.length) + bArr.length + sm9.q0(4);
        }
        if (!Arrays.equals(oqeVar.f, bArr2)) {
            byte[] bArr3 = oqeVar.f;
            i += sm9.r0(bArr3.length) + bArr3.length + sm9.q0(6);
        }
        if (str4 != null && !str4.equals("")) {
            i += sm9.j0(8, str4);
        }
        int i6 = oqeVar.c;
        if (i6 != 0) {
            int q0 = sm9.q0(11);
            if (i6 >= 0) {
                i3 = sm9.r0(i6);
            } else {
                i3 = 10;
            }
            i += i3 + q0;
        }
        if (str3 != null && !str3.equals("")) {
            i += sm9.j0(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            i += sm9.j0(14, str2);
        }
        long j2 = oqeVar.s;
        if (j2 != 180000) {
            i += sm9.p0((j2 << 1) ^ (j2 >> 63)) + sm9.q0(15);
        }
        long j3 = oqeVar.b;
        if (j3 != 0) {
            i += sm9.p0(j3) + sm9.q0(17);
        }
        if (!Arrays.equals(oqeVar.w, bArr2)) {
            byte[] bArr4 = oqeVar.w;
            i += sm9.r0(bArr4.length) + bArr4.length + sm9.q0(18);
        }
        int[] iArr2 = oqeVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i7 = 0;
            while (true) {
                iArr = oqeVar.y;
                if (i4 >= iArr.length) {
                    break;
                }
                int i8 = iArr[i4];
                if (i8 >= 0) {
                    i2 = sm9.r0(i8);
                } else {
                    i2 = 10;
                }
                i7 += i2;
                i4++;
            }
            i = i + i7 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            i += sm9.j0(24, str);
        }
        if (oqeVar.E) {
            return sm9.q0(25) + 1 + i;
        }
        return i;
    }

    public final hie d() {
        hie hieVar = (hie) super.clone();
        Object obj = fje.a;
        return hieVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            ggf.a(null, this, new StringBuffer(), stringBuffer);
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
