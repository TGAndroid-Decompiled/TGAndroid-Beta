package defpackage;

import java.nio.ByteBuffer;
import java.util.Arrays;
public final class aoe extends tfe implements Cloneable {
    public boolean E;
    public long a;
    public long b;
    public int c;
    public foe[] d;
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
    public final void a(wed wedVar) {
        String str = this.x;
        String str2 = this.r;
        String str3 = this.n;
        String str4 = this.h;
        byte[] bArr = this.e;
        long j = this.a;
        if (j != 0) {
            wedVar.r(1, 0);
            wedVar.t(j);
        }
        foe[] foeVarArr = this.d;
        if (foeVarArr != null && foeVarArr.length > 0) {
            int i = 0;
            while (true) {
                foe[] foeVarArr2 = this.d;
                if (i >= foeVarArr2.length) {
                    break;
                }
                foe foeVar = foeVarArr2[i];
                i++;
            }
        }
        byte[] bArr2 = xsd.b;
        if (!Arrays.equals(bArr, bArr2)) {
            wedVar.l(4, bArr);
        }
        if (!Arrays.equals(this.f, bArr2)) {
            wedVar.l(6, this.f);
        }
        if (str4 != null && !str4.equals("")) {
            wedVar.i(8, str4);
        }
        int i2 = this.c;
        if (i2 != 0) {
            wedVar.r(11, 0);
            if (i2 >= 0) {
                wedVar.p(i2);
            } else {
                wedVar.t(i2);
            }
        }
        if (str3 != null && !str3.equals("")) {
            wedVar.i(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            wedVar.i(14, str2);
        }
        long j2 = this.s;
        if (j2 != 180000) {
            wedVar.r(15, 0);
            wedVar.t((j2 << 1) ^ (j2 >> 63));
        }
        long j3 = this.b;
        if (j3 != 0) {
            wedVar.r(17, 0);
            wedVar.t(j3);
        }
        if (!Arrays.equals(this.w, bArr2)) {
            wedVar.l(18, this.w);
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
                wedVar.r(20, 0);
                if (i4 >= 0) {
                    wedVar.p(i4);
                } else {
                    wedVar.t(i4);
                }
                i3++;
            }
        }
        if (str != null && !str.equals("")) {
            wedVar.i(24, str);
        }
        boolean z = this.E;
        if (z) {
            wedVar.r(25, 0);
            byte b = z ? (byte) 1 : (byte) 0;
            ByteBuffer byteBuffer = (ByteBuffer) wedVar.b;
            if (byteBuffer.hasRemaining()) {
                byteBuffer.put(b);
                return;
            }
            throw new nm2(byteBuffer.position(), byteBuffer.limit());
        }
    }

    public final Object clone() {
        try {
            aoe aoeVar = (aoe) d();
            foe[] foeVarArr = this.d;
            if (foeVarArr != null && foeVarArr.length > 0) {
                aoeVar.d = new foe[foeVarArr.length];
                int i = 0;
                while (true) {
                    foe[] foeVarArr2 = this.d;
                    if (i >= foeVarArr2.length) {
                        break;
                    }
                    foe foeVar = foeVarArr2[i];
                    i++;
                }
            }
            int[] iArr = this.y;
            if (iArr != null && iArr.length > 0) {
                aoeVar.y = (int[]) iArr.clone();
            }
            return aoeVar;
        } catch (CloneNotSupportedException e) {
            a37.c(e);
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
        if (!(obj instanceof aoe)) {
            return false;
        }
        aoe aoeVar = (aoe) obj;
        if (this.a != aoeVar.a || this.b != aoeVar.b || this.c != aoeVar.c) {
            return false;
        }
        foe[] foeVarArr = this.d;
        foe[] foeVarArr2 = aoeVar.d;
        Object obj2 = rge.a;
        if (foeVarArr == null) {
            length = 0;
        } else {
            length = foeVarArr.length;
        }
        if (foeVarArr2 == null) {
            length2 = 0;
        } else {
            length2 = foeVarArr2.length;
        }
        int i = 0;
        while (i < length) {
            foe foeVar = foeVarArr[i];
            i++;
        }
        int i2 = 0;
        while (i2 < length2) {
            foe foeVar2 = foeVarArr2[i2];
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
            if (!Arrays.equals(this.e, aoeVar.e) || !Arrays.equals(this.f, aoeVar.f)) {
                return false;
            }
            String str = this.h;
            String str2 = aoeVar.h;
            if (str == null) {
                if (str2 != null) {
                    return false;
                }
            } else if (!str.equals(str2)) {
                return false;
            }
            String str3 = this.n;
            String str4 = aoeVar.n;
            if (str3 == null) {
                if (str4 != null) {
                    return false;
                }
            } else if (!str3.equals(str4)) {
                return false;
            }
            String str5 = this.r;
            String str6 = aoeVar.r;
            if (str5 == null) {
                if (str6 != null) {
                    return false;
                }
            } else if (!str5.equals(str6)) {
                return false;
            }
            if (this.s != aoeVar.s || !Arrays.equals(this.w, aoeVar.w)) {
                return false;
            }
            String str7 = this.x;
            String str8 = aoeVar.x;
            if (str7 == null) {
                if (str8 != null) {
                    return false;
                }
            } else if (!str7.equals(str8)) {
                return false;
            }
            int[] iArr = this.y;
            int[] iArr2 = aoeVar.y;
            if (iArr != null && iArr.length != 0) {
                z3 = Arrays.equals(iArr, iArr2);
            } else if (iArr2 != null && iArr2.length != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z3 && this.E == aoeVar.E) {
                return true;
            }
            return false;
        } else if (z != z2) {
            return false;
        } else {
            foe foeVar3 = foeVarArr[i];
            foe foeVar4 = foeVarArr2[i2];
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
        int hashCode5 = ((((((((aoe.class.getName().hashCode() + 527) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 29791) + this.c) * 29791) + 1237;
        foe[] foeVarArr = this.d;
        Object obj = rge.a;
        int i2 = 0;
        if (foeVarArr == null) {
            length = 0;
        } else {
            length = foeVarArr.length;
        }
        for (int i3 = 0; i3 < length; i3++) {
            foe foeVar = foeVarArr[i3];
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
