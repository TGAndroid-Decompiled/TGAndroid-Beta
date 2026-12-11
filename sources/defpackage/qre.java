package defpackage;

import java.util.Arrays;
public final class qre extends fte {
    public final doe a;

    public qre(doe doeVar) {
        this.a = doeVar;
    }

    @Override
    public final int compareTo(Object obj) {
        fte fteVar = (fte) obj;
        int zza = fteVar.zza();
        int c = fte.c((byte) 64);
        if (c != zza) {
            return c - fteVar.zza();
        }
        doe doeVar = ((qre) fteVar).a;
        doe doeVar2 = this.a;
        byte[] bArr = doeVar2.b;
        int length = bArr.length;
        byte[] bArr2 = doeVar.b;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return eme.a.compare(doeVar2.p(), doeVar.p());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qre.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((qre) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(fte.c((byte) 64)), this.a});
    }

    public final String toString() {
        cke ckeVar;
        int i;
        boolean z;
        ike ikeVar = zke.d;
        zke zkeVar = ikeVar.c;
        if (zkeVar == null) {
            cke ckeVar2 = ikeVar.a;
            char[] cArr = ckeVar2.b;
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
                            ckeVar = new cke(ckeVar2.a.concat(".upperCase()"), cArr2);
                            byte[] bArr = ckeVar.g;
                            if (ckeVar2.h && !ckeVar.h) {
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
                                            xpb.d(ief.a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                                            return null;
                                        }
                                    }
                                }
                                ckeVar = new cke(ckeVar.a.concat(".ignoreCase()"), ckeVar.b, copyOf, true);
                            }
                        } else {
                            xpb.d("Cannot call upperCase() on a mixed-case alphabet");
                            return null;
                        }
                    } else {
                        i2++;
                    }
                } else {
                    ckeVar = ckeVar2;
                    break;
                }
            }
            if (ckeVar == ckeVar2) {
                zkeVar = ikeVar;
            } else {
                zkeVar = new ike(ckeVar);
            }
            ikeVar.c = zkeVar;
        }
        byte[] p = this.a.p();
        return ah4.y("h'", zkeVar.c(p.length, p), "'");
    }

    @Override
    public final int zza() {
        return fte.c((byte) 64);
    }
}
