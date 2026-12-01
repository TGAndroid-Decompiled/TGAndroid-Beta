package defpackage;

import java.nio.ByteBuffer;
import java.util.Arrays;
public final class bne extends uee implements Cloneable {
    public boolean E;
    public long a;
    public long b;
    public int c;
    public gne[] d;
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
    public final void a(u3e u3eVar) {
        String str = this.x;
        String str2 = this.r;
        String str3 = this.n;
        String str4 = this.h;
        byte[] bArr = this.e;
        long j = this.a;
        if (j != 0) {
            u3eVar.h(1, 0);
            u3eVar.j(j);
        }
        gne[] gneVarArr = this.d;
        if (gneVarArr != null && gneVarArr.length > 0) {
            int i = 0;
            while (true) {
                gne[] gneVarArr2 = this.d;
                if (i >= gneVarArr2.length) {
                    break;
                }
                gne gneVar = gneVarArr2[i];
                i++;
            }
        }
        byte[] bArr2 = xrd.b;
        if (!Arrays.equals(bArr, bArr2)) {
            u3eVar.d(4, bArr);
        }
        if (!Arrays.equals(this.f, bArr2)) {
            u3eVar.d(6, this.f);
        }
        if (str4 != null && !str4.equals("")) {
            u3eVar.b(8, str4);
        }
        int i2 = this.c;
        if (i2 != 0) {
            u3eVar.h(11, 0);
            if (i2 >= 0) {
                u3eVar.f(i2);
            } else {
                u3eVar.j(i2);
            }
        }
        if (str3 != null && !str3.equals("")) {
            u3eVar.b(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            u3eVar.b(14, str2);
        }
        long j2 = this.s;
        if (j2 != 180000) {
            u3eVar.h(15, 0);
            u3eVar.j((j2 << 1) ^ (j2 >> 63));
        }
        long j3 = this.b;
        if (j3 != 0) {
            u3eVar.h(17, 0);
            u3eVar.j(j3);
        }
        if (!Arrays.equals(this.w, bArr2)) {
            u3eVar.d(18, this.w);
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
                u3eVar.h(20, 0);
                if (i4 >= 0) {
                    u3eVar.f(i4);
                } else {
                    u3eVar.j(i4);
                }
                i3++;
            }
        }
        if (str != null && !str.equals("")) {
            u3eVar.b(24, str);
        }
        boolean z = this.E;
        if (z) {
            u3eVar.h(25, 0);
            byte b = z ? (byte) 1 : (byte) 0;
            ByteBuffer byteBuffer = (ByteBuffer) u3eVar.a;
            if (byteBuffer.hasRemaining()) {
                byteBuffer.put(b);
                return;
            }
            throw new zl2(byteBuffer.position(), byteBuffer.limit());
        }
    }

    public final Object clone() {
        try {
            bne bneVar = (bne) d();
            gne[] gneVarArr = this.d;
            if (gneVarArr != null && gneVarArr.length > 0) {
                bneVar.d = new gne[gneVarArr.length];
                int i = 0;
                while (true) {
                    gne[] gneVarArr2 = this.d;
                    if (i >= gneVarArr2.length) {
                        break;
                    }
                    gne gneVar = gneVarArr2[i];
                    i++;
                }
            }
            int[] iArr = this.y;
            if (iArr != null && iArr.length > 0) {
                bneVar.y = (int[]) iArr.clone();
            }
            return bneVar;
        } catch (CloneNotSupportedException e) {
            i27.c(e);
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
        if (!(obj instanceof bne)) {
            return false;
        }
        bne bneVar = (bne) obj;
        if (this.a != bneVar.a || this.b != bneVar.b || this.c != bneVar.c) {
            return false;
        }
        gne[] gneVarArr = this.d;
        gne[] gneVarArr2 = bneVar.d;
        Object obj2 = sfe.a;
        if (gneVarArr == null) {
            length = 0;
        } else {
            length = gneVarArr.length;
        }
        if (gneVarArr2 == null) {
            length2 = 0;
        } else {
            length2 = gneVarArr2.length;
        }
        int i = 0;
        while (i < length) {
            gne gneVar = gneVarArr[i];
            i++;
        }
        int i2 = 0;
        while (i2 < length2) {
            gne gneVar2 = gneVarArr2[i2];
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
            if (!Arrays.equals(this.e, bneVar.e) || !Arrays.equals(this.f, bneVar.f)) {
                return false;
            }
            String str = this.h;
            String str2 = bneVar.h;
            if (str == null) {
                if (str2 != null) {
                    return false;
                }
            } else if (!str.equals(str2)) {
                return false;
            }
            String str3 = this.n;
            String str4 = bneVar.n;
            if (str3 == null) {
                if (str4 != null) {
                    return false;
                }
            } else if (!str3.equals(str4)) {
                return false;
            }
            String str5 = this.r;
            String str6 = bneVar.r;
            if (str5 == null) {
                if (str6 != null) {
                    return false;
                }
            } else if (!str5.equals(str6)) {
                return false;
            }
            if (this.s != bneVar.s || !Arrays.equals(this.w, bneVar.w)) {
                return false;
            }
            String str7 = this.x;
            String str8 = bneVar.x;
            if (str7 == null) {
                if (str8 != null) {
                    return false;
                }
            } else if (!str7.equals(str8)) {
                return false;
            }
            int[] iArr = this.y;
            int[] iArr2 = bneVar.y;
            if (iArr != null && iArr.length != 0) {
                z3 = Arrays.equals(iArr, iArr2);
            } else if (iArr2 != null && iArr2.length != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z3 && this.E == bneVar.E) {
                return true;
            }
            return false;
        } else if (z != z2) {
            return false;
        } else {
            gne gneVar3 = gneVarArr[i];
            gne gneVar4 = gneVarArr2[i2];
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
        int hashCode5 = ((((((((bne.class.getName().hashCode() + 527) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 29791) + this.c) * 29791) + 1237;
        gne[] gneVarArr = this.d;
        Object obj = sfe.a;
        int i2 = 0;
        if (gneVarArr == null) {
            length = 0;
        } else {
            length = gneVarArr.length;
        }
        for (int i3 = 0; i3 < length; i3++) {
            gne gneVar = gneVarArr[i3];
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
