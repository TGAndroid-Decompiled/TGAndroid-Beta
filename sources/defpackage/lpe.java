package defpackage;

import java.util.Arrays;
public final class lpe extends are {
    public final yle a;

    public lpe(yle yleVar) {
        this.a = yleVar;
    }

    @Override
    public final int compareTo(Object obj) {
        are areVar = (are) obj;
        int zza = areVar.zza();
        int c = are.c((byte) 64);
        if (c != zza) {
            return c - areVar.zza();
        }
        yle yleVar = ((lpe) areVar).a;
        yle yleVar2 = this.a;
        byte[] bArr = yleVar2.b;
        int length = bArr.length;
        byte[] bArr2 = yleVar.b;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return zje.a.compare(yleVar2.p(), yleVar.p());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || lpe.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((lpe) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(are.c((byte) 64)), this.a});
    }

    public final String toString() {
        xhe xheVar;
        int i;
        boolean z;
        die dieVar = uie.d;
        uie uieVar = dieVar.c;
        if (uieVar == null) {
            xhe xheVar2 = dieVar.a;
            char[] cArr = xheVar2.b;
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
                            xheVar = new xhe(xheVar2.a.concat(".upperCase()"), cArr2);
                            byte[] bArr = xheVar.g;
                            if (xheVar2.h && !xheVar.h) {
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
                                            knb.g(acf.a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                                            return null;
                                        }
                                    }
                                }
                                xheVar = new xhe(xheVar.a.concat(".ignoreCase()"), xheVar.b, copyOf, true);
                            }
                        } else {
                            knb.g("Cannot call upperCase() on a mixed-case alphabet");
                            return null;
                        }
                    } else {
                        i2++;
                    }
                } else {
                    xheVar = xheVar2;
                    break;
                }
            }
            if (xheVar == xheVar2) {
                uieVar = dieVar;
            } else {
                uieVar = new die(xheVar);
            }
            dieVar.c = uieVar;
        }
        byte[] p = this.a.p();
        return jg4.y("h'", uieVar.c(p.length, p), "'");
    }

    @Override
    public final int zza() {
        return are.c((byte) 64);
    }
}
