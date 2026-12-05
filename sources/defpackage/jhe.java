package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.Arrays;
public abstract class jhe {
    public static final void b(jhe jheVar, byte[] bArr, int i) {
        try {
            egd egdVar = new egd(i, bArr);
            jheVar.a(egdVar);
            ByteBuffer byteBuffer = (ByteBuffer) egdVar.b;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            int remaining = byteBuffer.remaining();
            throw new IllegalStateException("Did not write as much data as expected, " + remaining + " bytes remaining.");
        } catch (IOException e) {
            ucc.g("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(egd egdVar);

    public final int c() {
        int i;
        int[] iArr;
        int i2;
        int i3;
        qpe qpeVar = (qpe) this;
        String str = qpeVar.x;
        String str2 = qpeVar.r;
        String str3 = qpeVar.n;
        String str4 = qpeVar.h;
        byte[] bArr = qpeVar.e;
        long j = qpeVar.a;
        int i4 = 0;
        if (j != 0) {
            i = egd.u(j) + egd.v(1);
        } else {
            i = 0;
        }
        vpe[] vpeVarArr = qpeVar.d;
        if (vpeVarArr != null && vpeVarArr.length > 0) {
            int i5 = 0;
            while (true) {
                vpe[] vpeVarArr2 = qpeVar.d;
                if (i5 >= vpeVarArr2.length) {
                    break;
                }
                vpe vpeVar = vpeVarArr2[i5];
                i5++;
            }
        }
        byte[] bArr2 = nud.b;
        if (!Arrays.equals(bArr, bArr2)) {
            i += egd.w(bArr.length) + bArr.length + egd.v(4);
        }
        if (!Arrays.equals(qpeVar.f, bArr2)) {
            byte[] bArr3 = qpeVar.f;
            i += egd.w(bArr3.length) + bArr3.length + egd.v(6);
        }
        if (str4 != null && !str4.equals("")) {
            i += egd.q(8, str4);
        }
        int i6 = qpeVar.c;
        if (i6 != 0) {
            int v = egd.v(11);
            if (i6 >= 0) {
                i3 = egd.w(i6);
            } else {
                i3 = 10;
            }
            i += i3 + v;
        }
        if (str3 != null && !str3.equals("")) {
            i += egd.q(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            i += egd.q(14, str2);
        }
        long j2 = qpeVar.s;
        if (j2 != 180000) {
            i += egd.u((j2 << 1) ^ (j2 >> 63)) + egd.v(15);
        }
        long j3 = qpeVar.b;
        if (j3 != 0) {
            i += egd.u(j3) + egd.v(17);
        }
        if (!Arrays.equals(qpeVar.w, bArr2)) {
            byte[] bArr4 = qpeVar.w;
            i += egd.w(bArr4.length) + bArr4.length + egd.v(18);
        }
        int[] iArr2 = qpeVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i7 = 0;
            while (true) {
                iArr = qpeVar.y;
                if (i4 >= iArr.length) {
                    break;
                }
                int i8 = iArr[i4];
                if (i8 >= 0) {
                    i2 = egd.w(i8);
                } else {
                    i2 = 10;
                }
                i7 += i2;
                i4++;
            }
            i = i + i7 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            i += egd.q(24, str);
        }
        if (qpeVar.E) {
            return egd.v(25) + 1 + i;
        }
        return i;
    }

    public final jhe d() {
        jhe jheVar = (jhe) super.clone();
        Object obj = hie.a;
        return jheVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            gff.a(null, this, new StringBuffer(), stringBuffer);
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
