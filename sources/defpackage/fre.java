package defpackage;

import java.util.Arrays;
public final class fre extends use {
    public final sne a;

    public fre(sne sneVar) {
        this.a = sneVar;
    }

    @Override
    public final int compareTo(Object obj) {
        use useVar = (use) obj;
        int zza = useVar.zza();
        int c = use.c((byte) 64);
        if (c != zza) {
            return c - useVar.zza();
        }
        sne sneVar = ((fre) useVar).a;
        sne sneVar2 = this.a;
        byte[] bArr = sneVar2.b;
        int length = bArr.length;
        byte[] bArr2 = sneVar.b;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return tle.a.compare(sneVar2.p(), sneVar.p());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fre.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((fre) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(use.c((byte) 64)), this.a});
    }

    public final String toString() {
        rje rjeVar;
        int i;
        boolean z;
        xje xjeVar = oke.d;
        oke okeVar = xjeVar.c;
        if (okeVar == null) {
            rje rjeVar2 = xjeVar.a;
            char[] cArr = rjeVar2.b;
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
                            rjeVar = new rje(rjeVar2.a.concat(".upperCase()"), cArr2);
                            byte[] bArr = rjeVar.g;
                            if (rjeVar2.h && !rjeVar.h) {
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
                                            fpb.c(wdf.a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                                            return null;
                                        }
                                    }
                                }
                                rjeVar = new rje(rjeVar.a.concat(".ignoreCase()"), rjeVar.b, copyOf, true);
                            }
                        } else {
                            fpb.c("Cannot call upperCase() on a mixed-case alphabet");
                            return null;
                        }
                    } else {
                        i2++;
                    }
                } else {
                    rjeVar = rjeVar2;
                    break;
                }
            }
            if (rjeVar == rjeVar2) {
                okeVar = xjeVar;
            } else {
                okeVar = new xje(rjeVar);
            }
            xjeVar.c = okeVar;
        }
        byte[] p = this.a.p();
        return xg4.y("h'", okeVar.c(p.length, p), "'");
    }

    @Override
    public final int zza() {
        return use.c((byte) 64);
    }
}
