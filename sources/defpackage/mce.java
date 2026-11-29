package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.Arrays;
public abstract class mce {
    public static final void b(mce mceVar, byte[] bArr, int i) {
        try {
            obd obdVar = new obd(i, bArr);
            mceVar.a(obdVar);
            ByteBuffer byteBuffer = (ByteBuffer) obdVar.b;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            int remaining = byteBuffer.remaining();
            throw new IllegalStateException("Did not write as much data as expected, " + remaining + " bytes remaining.");
        } catch (IOException e) {
            okb.h("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(obd obdVar);

    public final int c() {
        int i;
        int[] iArr;
        int i2;
        int i3;
        tke tkeVar = (tke) this;
        String str = tkeVar.x;
        String str2 = tkeVar.r;
        String str3 = tkeVar.n;
        String str4 = tkeVar.h;
        byte[] bArr = tkeVar.e;
        long j = tkeVar.a;
        int i4 = 0;
        if (j != 0) {
            i = obd.u(j) + obd.v(1);
        } else {
            i = 0;
        }
        yke[] ykeVarArr = tkeVar.d;
        if (ykeVarArr != null && ykeVarArr.length > 0) {
            int i5 = 0;
            while (true) {
                yke[] ykeVarArr2 = tkeVar.d;
                if (i5 >= ykeVarArr2.length) {
                    break;
                }
                yke ykeVar = ykeVarArr2[i5];
                i5++;
            }
        }
        byte[] bArr2 = xmd.b;
        if (!Arrays.equals(bArr, bArr2)) {
            i += obd.w(bArr.length) + bArr.length + obd.v(4);
        }
        if (!Arrays.equals(tkeVar.f, bArr2)) {
            byte[] bArr3 = tkeVar.f;
            i += obd.w(bArr3.length) + bArr3.length + obd.v(6);
        }
        if (str4 != null && !str4.equals("")) {
            i += obd.o(8, str4);
        }
        int i6 = tkeVar.c;
        if (i6 != 0) {
            int v = obd.v(11);
            if (i6 >= 0) {
                i3 = obd.w(i6);
            } else {
                i3 = 10;
            }
            i += i3 + v;
        }
        if (str3 != null && !str3.equals("")) {
            i += obd.o(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            i += obd.o(14, str2);
        }
        long j2 = tkeVar.s;
        if (j2 != 180000) {
            i += obd.u((j2 << 1) ^ (j2 >> 63)) + obd.v(15);
        }
        long j3 = tkeVar.b;
        if (j3 != 0) {
            i += obd.u(j3) + obd.v(17);
        }
        if (!Arrays.equals(tkeVar.w, bArr2)) {
            byte[] bArr4 = tkeVar.w;
            i += obd.w(bArr4.length) + bArr4.length + obd.v(18);
        }
        int[] iArr2 = tkeVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i7 = 0;
            while (true) {
                iArr = tkeVar.y;
                if (i4 >= iArr.length) {
                    break;
                }
                int i8 = iArr[i4];
                if (i8 >= 0) {
                    i2 = obd.w(i8);
                } else {
                    i2 = 10;
                }
                i7 += i2;
                i4++;
            }
            i = i + i7 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            i += obd.o(24, str);
        }
        if (tkeVar.E) {
            return obd.v(25) + 1 + i;
        }
        return i;
    }

    public final mce d() {
        mce mceVar = (mce) super.clone();
        Object obj = kde.a;
        return mceVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            caf.a(null, this, new StringBuffer(), stringBuffer);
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
