package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.Arrays;
public abstract class pne {
    public static final void b(pne pneVar, byte[] bArr, int i) {
        try {
            oq9 oq9Var = new oq9(i, bArr);
            pneVar.a(oq9Var);
            ByteBuffer byteBuffer = (ByteBuffer) oq9Var.b;
            if (byteBuffer.remaining() == 0) {
                return;
            }
            int remaining = byteBuffer.remaining();
            throw new IllegalStateException("Did not write as much data as expected, " + remaining + " bytes remaining.");
        } catch (IOException e) {
            gic.h("Serializing to a byte array threw an IOException (should never happen).", e);
        }
    }

    public abstract void a(oq9 oq9Var);

    public final int c() {
        int i;
        int[] iArr;
        int i2;
        int i3;
        vve vveVar = (vve) this;
        String str = vveVar.x;
        String str2 = vveVar.r;
        String str3 = vveVar.n;
        String str4 = vveVar.h;
        byte[] bArr = vveVar.e;
        long j = vveVar.a;
        int i4 = 0;
        if (j != 0) {
            i = oq9.P(j) + oq9.Q(1);
        } else {
            i = 0;
        }
        awe[] aweVarArr = vveVar.d;
        if (aweVarArr != null && aweVarArr.length > 0) {
            int i5 = 0;
            while (true) {
                awe[] aweVarArr2 = vveVar.d;
                if (i5 >= aweVarArr2.length) {
                    break;
                }
                awe aweVar = aweVarArr2[i5];
                i5++;
            }
        }
        byte[] bArr2 = cyd.b;
        if (!Arrays.equals(bArr, bArr2)) {
            i += oq9.R(bArr.length) + bArr.length + oq9.Q(4);
        }
        if (!Arrays.equals(vveVar.f, bArr2)) {
            byte[] bArr3 = vveVar.f;
            i += oq9.R(bArr3.length) + bArr3.length + oq9.Q(6);
        }
        if (str4 != null && !str4.equals("")) {
            i += oq9.J(8, str4);
        }
        int i6 = vveVar.c;
        if (i6 != 0) {
            int Q = oq9.Q(11);
            if (i6 >= 0) {
                i3 = oq9.R(i6);
            } else {
                i3 = 10;
            }
            i += i3 + Q;
        }
        if (str3 != null && !str3.equals("")) {
            i += oq9.J(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            i += oq9.J(14, str2);
        }
        long j2 = vveVar.s;
        if (j2 != 180000) {
            i += oq9.P((j2 << 1) ^ (j2 >> 63)) + oq9.Q(15);
        }
        long j3 = vveVar.b;
        if (j3 != 0) {
            i += oq9.P(j3) + oq9.Q(17);
        }
        if (!Arrays.equals(vveVar.w, bArr2)) {
            byte[] bArr4 = vveVar.w;
            i += oq9.R(bArr4.length) + bArr4.length + oq9.Q(18);
        }
        int[] iArr2 = vveVar.y;
        if (iArr2 != null && iArr2.length > 0) {
            int i7 = 0;
            while (true) {
                iArr = vveVar.y;
                if (i4 >= iArr.length) {
                    break;
                }
                int i8 = iArr[i4];
                if (i8 >= 0) {
                    i2 = oq9.R(i8);
                } else {
                    i2 = 10;
                }
                i7 += i2;
                i4++;
            }
            i = i + i7 + (iArr.length << 1);
        }
        if (str != null && !str.equals("")) {
            i += oq9.J(24, str);
        }
        if (vveVar.E) {
            return oq9.Q(25) + 1 + i;
        }
        return i;
    }

    public final pne d() {
        pne pneVar = (pne) super.clone();
        Object obj = noe.a;
        return pneVar;
    }

    public final String toString() {
        String valueOf;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            llf.a(null, this, new StringBuffer(), stringBuffer);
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
