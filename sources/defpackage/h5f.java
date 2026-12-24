package defpackage;

import java.nio.ByteBuffer;
import java.util.Arrays;
public final class h5f extends bxe implements Cloneable {
    public boolean H;
    public long a;
    public long b;
    public int c;
    public m5f[] d;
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
    public final void a(tld tldVar) {
        String str = this.x;
        String str2 = this.r;
        String str3 = this.n;
        String str4 = this.h;
        byte[] bArr = this.e;
        long j = this.a;
        if (j != 0) {
            tldVar.o(1, 0);
            tldVar.r(j);
        }
        m5f[] m5fVarArr = this.d;
        if (m5fVarArr != null && m5fVarArr.length > 0) {
            int i = 0;
            while (true) {
                m5f[] m5fVarArr2 = this.d;
                if (i >= m5fVarArr2.length) {
                    break;
                }
                m5f m5fVar = m5fVarArr2[i];
                i++;
            }
        }
        byte[] bArr2 = qce.b;
        if (!Arrays.equals(bArr, bArr2)) {
            tldVar.i(4, bArr);
        }
        if (!Arrays.equals(this.f, bArr2)) {
            tldVar.i(6, this.f);
        }
        if (str4 != null && !str4.equals("")) {
            tldVar.g(8, str4);
        }
        int i2 = this.c;
        if (i2 != 0) {
            tldVar.o(11, 0);
            if (i2 >= 0) {
                tldVar.m(i2);
            } else {
                tldVar.r(i2);
            }
        }
        if (str3 != null && !str3.equals("")) {
            tldVar.g(13, str3);
        }
        if (str2 != null && !str2.equals("")) {
            tldVar.g(14, str2);
        }
        long j2 = this.s;
        if (j2 != 180000) {
            tldVar.o(15, 0);
            tldVar.r((j2 << 1) ^ (j2 >> 63));
        }
        long j3 = this.b;
        if (j3 != 0) {
            tldVar.o(17, 0);
            tldVar.r(j3);
        }
        if (!Arrays.equals(this.w, bArr2)) {
            tldVar.i(18, this.w);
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
                tldVar.o(20, 0);
                if (i4 >= 0) {
                    tldVar.m(i4);
                } else {
                    tldVar.r(i4);
                }
                i3++;
            }
        }
        if (str != null && !str.equals("")) {
            tldVar.g(24, str);
        }
        boolean z = this.H;
        if (z) {
            tldVar.o(25, 0);
            byte b = z ? (byte) 1 : (byte) 0;
            ByteBuffer byteBuffer = (ByteBuffer) tldVar.b;
            if (byteBuffer.hasRemaining()) {
                byteBuffer.put(b);
                return;
            }
            throw new np2(byteBuffer.position(), byteBuffer.limit());
        }
    }

    public final Object clone() {
        try {
            h5f h5fVar = (h5f) d();
            m5f[] m5fVarArr = this.d;
            if (m5fVarArr != null && m5fVarArr.length > 0) {
                h5fVar.d = new m5f[m5fVarArr.length];
                int i = 0;
                while (true) {
                    m5f[] m5fVarArr2 = this.d;
                    if (i >= m5fVarArr2.length) {
                        break;
                    }
                    m5f m5fVar = m5fVarArr2[i];
                    i++;
                }
            }
            int[] iArr = this.y;
            if (iArr != null && iArr.length > 0) {
                h5fVar.y = (int[]) iArr.clone();
            }
            return h5fVar;
        } catch (CloneNotSupportedException e) {
            ft7.h(e);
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
        if (!(obj instanceof h5f)) {
            return false;
        }
        h5f h5fVar = (h5f) obj;
        if (this.a != h5fVar.a || this.b != h5fVar.b || this.c != h5fVar.c) {
            return false;
        }
        m5f[] m5fVarArr = this.d;
        m5f[] m5fVarArr2 = h5fVar.d;
        Object obj2 = zxe.a;
        if (m5fVarArr == null) {
            length = 0;
        } else {
            length = m5fVarArr.length;
        }
        if (m5fVarArr2 == null) {
            length2 = 0;
        } else {
            length2 = m5fVarArr2.length;
        }
        int i = 0;
        while (i < length) {
            m5f m5fVar = m5fVarArr[i];
            i++;
        }
        int i2 = 0;
        while (i2 < length2) {
            m5f m5fVar2 = m5fVarArr2[i2];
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
            if (!Arrays.equals(this.e, h5fVar.e) || !Arrays.equals(this.f, h5fVar.f)) {
                return false;
            }
            String str = this.h;
            String str2 = h5fVar.h;
            if (str == null) {
                if (str2 != null) {
                    return false;
                }
            } else if (!str.equals(str2)) {
                return false;
            }
            String str3 = this.n;
            String str4 = h5fVar.n;
            if (str3 == null) {
                if (str4 != null) {
                    return false;
                }
            } else if (!str3.equals(str4)) {
                return false;
            }
            String str5 = this.r;
            String str6 = h5fVar.r;
            if (str5 == null) {
                if (str6 != null) {
                    return false;
                }
            } else if (!str5.equals(str6)) {
                return false;
            }
            if (this.s != h5fVar.s || !Arrays.equals(this.w, h5fVar.w)) {
                return false;
            }
            String str7 = this.x;
            String str8 = h5fVar.x;
            if (str7 == null) {
                if (str8 != null) {
                    return false;
                }
            } else if (!str7.equals(str8)) {
                return false;
            }
            int[] iArr = this.y;
            int[] iArr2 = h5fVar.y;
            if (iArr != null && iArr.length != 0) {
                z3 = Arrays.equals(iArr, iArr2);
            } else if (iArr2 != null && iArr2.length != 0) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z3 && this.H == h5fVar.H) {
                return true;
            }
            return false;
        } else if (z != z2) {
            return false;
        } else {
            m5f m5fVar3 = m5fVarArr[i];
            m5f m5fVar4 = m5fVarArr2[i2];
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
        int hashCode5 = ((((((((h5f.class.getName().hashCode() + 527) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 29791) + this.c) * 29791) + 1237;
        m5f[] m5fVarArr = this.d;
        Object obj = zxe.a;
        int i2 = 0;
        if (m5fVarArr == null) {
            length = 0;
        } else {
            length = m5fVarArr.length;
        }
        for (int i3 = 0; i3 < length; i3++) {
            m5f m5fVar = m5fVarArr[i3];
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
        if (this.H) {
            i = 1231;
        }
        return (i7 + i) * 31;
    }
}
