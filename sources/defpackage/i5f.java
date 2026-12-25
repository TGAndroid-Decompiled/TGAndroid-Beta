package defpackage;

import java.util.Arrays;
public final class i5f extends x6f {
    public final v1f a;

    public i5f(v1f v1fVar) {
        this.a = v1fVar;
    }

    @Override
    public final int compareTo(Object obj) {
        x6f x6fVar = (x6f) obj;
        int zza = x6fVar.zza();
        int c = x6f.c((byte) 64);
        if (c != zza) {
            return c - x6fVar.zza();
        }
        v1f v1fVar = ((i5f) x6fVar).a;
        v1f v1fVar2 = this.a;
        byte[] bArr = v1fVar2.b;
        int length = bArr.length;
        byte[] bArr2 = v1fVar.b;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return wze.a.compare(v1fVar2.p(), v1fVar.p());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i5f.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((i5f) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(x6f.c((byte) 64)), this.a});
    }

    public final String toString() {
        uxe uxeVar;
        int i;
        boolean z;
        aye ayeVar = rye.d;
        rye ryeVar = ayeVar.c;
        if (ryeVar == null) {
            uxe uxeVar2 = ayeVar.a;
            char[] cArr = uxeVar2.b;
            int i2 = 0;
            while (true) {
                if (i2 < cArr.length) {
                    char c = cArr[i2];
                    if (c >= 'a' && c <= 'z') {
                        int i3 = 0;
                        while (true) {
                            if (i3 < cArr.length) {
                                char c2 = cArr[i3];
                                if (c2 >= 'A' && c2 <= 'Z') {
                                    z = true;
                                    break;
                                }
                                i3++;
                            } else {
                                z = false;
                                break;
                            }
                        }
                        if (!z) {
                            char[] cArr2 = new char[cArr.length];
                            for (int i4 = 0; i4 < cArr.length; i4++) {
                                char c3 = cArr[i4];
                                if (c3 >= 97 && c3 <= 122) {
                                    c3 ^= 32;
                                }
                                cArr2[i4] = (char) c3;
                            }
                            uxeVar = new uxe(uxeVar2.a.concat(".upperCase()"), cArr2);
                            byte[] bArr = uxeVar.g;
                            if (uxeVar2.h && !uxeVar.h) {
                                byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                                for (i = 65; i <= 90; i++) {
                                    int i5 = i | 32;
                                    byte b = bArr[i];
                                    byte b2 = bArr[i5];
                                    if (b == -1) {
                                        copyOf[i] = b2;
                                    } else {
                                        char c4 = (char) i;
                                        char c5 = (char) i5;
                                        if (b2 == -1) {
                                            copyOf[i5] = b;
                                        } else {
                                            qac.g(psf.a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                                            return null;
                                        }
                                    }
                                }
                                uxeVar = new uxe(uxeVar.a.concat(".ignoreCase()"), uxeVar.b, copyOf, true);
                            }
                        } else {
                            qac.g("Cannot call upperCase() on a mixed-case alphabet");
                            return null;
                        }
                    } else {
                        i2++;
                    }
                } else {
                    uxeVar = uxeVar2;
                    break;
                }
            }
            if (uxeVar == uxeVar2) {
                ryeVar = ayeVar;
            } else {
                ryeVar = new aye(uxeVar);
            }
            ayeVar.c = ryeVar;
        }
        byte[] p = this.a.p();
        return jz6.n("h'", ryeVar.c(p.length, p), "'");
    }

    @Override
    public final int zza() {
        return x6f.c((byte) 64);
    }
}
