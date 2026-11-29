package defpackage;

import java.nio.ByteBuffer;
import java.util.Arrays;
public final class tke extends mce implements Cloneable {
    public boolean E;
    public long a;
    public long b;
    public int c;
    public yke[] d;
    public byte[] e;
    public byte[] f;
    public String h;
    public String n;
    public String r;
    public long s;
    public byte[] w;
    public String x;
    public int[] y;

    @Override
    public final void a(obd obdVar) {
        String str = this.x;
        String str2 = this.r;
        String str3 = this.n;
        String str4 = this.h;
        byte[] bArr = this.e;
        long j = this.a;
        if (j != 0) {
            obdVar.r(1, 0);
            obdVar.t(j);
        }
        yke[] ykeVarArr = this.d;
        if (ykeVarArr != null && ykeVarArr.length > 0) {
            int i = 0;
            while (true) {
                yke[] ykeVarArr2 = this.d;
                if (i >= ykeVarArr2.length) {
                    break;
                }
                yke ykeVar = ykeVarArr2[i];
                i++;
            }
        }
        byte[] bArr2 = xmd.b;
        if (!Arrays.equals(bArr, bArr2)) {
            obdVar.l(4, bArr);
        }
        if (!Arrays.equals(this.f, bArr2)) {
            obdVar.l(6, this.f);
        }
        if (str4 != null && !str4.equals("")) {
            obdVar.i(8, str4);
        }
        int i2 = this.c;
        if (i2 != 0) {
            obdVar.r(11, 0);
            if (i2 >= 0) {
                obdVar.n(i2);
            } else {
                obdVar.t(i2);
            }
        }
        if (str3 != null && !str3.equals("")) {
            obdVar.i(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            obdVar.i(14, str2);
        }
        long j2 = this.s;
        if (j2 != 180000) {
            obdVar.r(15, 0);
            obdVar.t((j2 << 1) ^ (j2 >> 63));
        }
        long j3 = this.b;
        if (j3 != 0) {
            obdVar.r(17, 0);
            obdVar.t(j3);
        }
        if (!Arrays.equals(this.w, bArr2)) {
            obdVar.l(18, this.w);
        }
        int[] iArr = this.y;
        if (iArr != null && iArr.length > 0) {
            int i3 = 0;
            while (true) {
                int[] iArr2 = this.y;
                if (i3 >= iArr2.length) {
                    break;
                }
                int i4 = iArr2[i3];
                obdVar.r(20, 0);
                if (i4 >= 0) {
                    obdVar.n(i4);
                } else {
                    obdVar.t(i4);
                }
                i3++;
            }
        }
        if (str != null && !str.equals("")) {
            obdVar.i(24, str);
        }
        boolean z = this.E;
        if (z) {
            obdVar.r(25, 0);
            byte b = z ? (byte) 1 : (byte) 0;
            ByteBuffer byteBuffer = (ByteBuffer) obdVar.b;
            if (byteBuffer.hasRemaining()) {
                byteBuffer.put(b);
                return;
            }
            throw new dm2(byteBuffer.position(), byteBuffer.limit());
        }
    }

    public final Object clone() {
        try {
            tke tkeVar = (tke) d();
            yke[] ykeVarArr = this.d;
            if (ykeVarArr != null && ykeVarArr.length > 0) {
                tkeVar.d = new yke[ykeVarArr.length];
                int i = 0;
                while (true) {
                    yke[] ykeVarArr2 = this.d;
                    if (i >= ykeVarArr2.length) {
                        break;
                    }
                    yke ykeVar = ykeVarArr2[i];
                    i++;
                }
            }
            int[] iArr = this.y;
            if (iArr != null && iArr.length > 0) {
                tkeVar.y = (int[]) iArr.clone();
            }
            return tkeVar;
        } catch (CloneNotSupportedException e) {
            c17.c(e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        int length;
        int length2;
        boolean z;
        boolean z2;
        boolean z3;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof tke)) {
            return false;
        }
        tke tkeVar = (tke) obj;
        if (this.a != tkeVar.a || this.b != tkeVar.b || this.c != tkeVar.c) {
            return false;
        }
        yke[] ykeVarArr = this.d;
        yke[] ykeVarArr2 = tkeVar.d;
        Object obj2 = kde.a;
        if (ykeVarArr == null) {
            length = 0;
        } else {
            length = ykeVarArr.length;
        }
        if (ykeVarArr2 == null) {
            length2 = 0;
        } else {
            length2 = ykeVarArr2.length;
        }
        int i = 0;
        while (i < length) {
            yke ykeVar = ykeVarArr[i];
            i++;
        }
        int i2 = 0;
        while (i2 < length2) {
            yke ykeVar2 = ykeVarArr2[i2];
            i2++;
        }
        if (i >= length) {
            z = true;
        } else {
            z = false;
        }
        if (i2 >= length2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && z2) {
            if (!Arrays.equals(this.e, tkeVar.e) || !Arrays.equals(this.f, tkeVar.f)) {
                return false;
            }
            String str = this.h;
            String str2 = tkeVar.h;
            if (str == null) {
                if (str2 != null) {
                    return false;
                }
            } else if (!str.equals(str2)) {
                return false;
            }
            String str3 = this.n;
            String str4 = tkeVar.n;
            if (str3 == null) {
                if (str4 != null) {
                    return false;
                }
            } else if (!str3.equals(str4)) {
                return false;
            }
            String str5 = this.r;
            String str6 = tkeVar.r;
            if (str5 == null) {
                if (str6 != null) {
                    return false;
                }
            } else if (!str5.equals(str6)) {
                return false;
            }
            if (this.s != tkeVar.s || !Arrays.equals(this.w, tkeVar.w)) {
                return false;
            }
            String str7 = this.x;
            String str8 = tkeVar.x;
            if (str7 == null) {
                if (str8 != null) {
                    return false;
                }
            } else if (!str7.equals(str8)) {
                return false;
            }
            int[] iArr = this.y;
            int[] iArr2 = tkeVar.y;
            if (iArr != null && iArr.length != 0) {
                z3 = Arrays.equals(iArr, iArr2);
            } else if (iArr2 != null && iArr2.length != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z3 && this.E == tkeVar.E) {
                return true;
            }
            return false;
        } else if (z != z2) {
            return false;
        } else {
            yke ykeVar3 = ykeVarArr[i];
            yke ykeVar4 = ykeVarArr2[i2];
            throw null;
        }
    }

    public final int hashCode() {
        int length;
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        long j = this.a;
        long j2 = this.b;
        int i = 1237;
        int hashCode5 = ((((((((tke.class.getName().hashCode() + 527) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 29791) + this.c) * 29791) + 1237;
        yke[] ykeVarArr = this.d;
        Object obj = kde.a;
        int i2 = 0;
        if (ykeVarArr == null) {
            length = 0;
        } else {
            length = ykeVarArr.length;
        }
        for (int i3 = 0; i3 < length; i3++) {
            yke ykeVar = ykeVarArr[i3];
        }
        int hashCode6 = (Arrays.hashCode(this.f) + ((Arrays.hashCode(this.e) + (hashCode5 * 961)) * 961)) * 31;
        String str = this.h;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i4 = (hashCode6 + hashCode) * 31;
        String str2 = this.n;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i5 = (i4 + hashCode2) * 961;
        String str3 = this.r;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        long j3 = this.s;
        int hashCode7 = (Arrays.hashCode(this.w) + ((((i5 + hashCode3) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 961)) * 31;
        String str4 = this.x;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i6 = (hashCode7 + hashCode4) * 961;
        int[] iArr = this.y;
        if (iArr != null && iArr.length != 0) {
            i2 = Arrays.hashCode(iArr);
        }
        int i7 = (i6 + i2) * 29791;
        if (this.E) {
            i = 1231;
        }
        return (i7 + i) * 31;
    }
}
