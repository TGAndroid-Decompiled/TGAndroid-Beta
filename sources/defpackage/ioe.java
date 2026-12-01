package defpackage;

import java.util.Arrays;
public final class ioe extends xpe {
    public final vke a;

    public ioe(vke vkeVar) {
        this.a = vkeVar;
    }

    @Override
    public final int compareTo(Object obj) {
        xpe xpeVar = (xpe) obj;
        int zza = xpeVar.zza();
        int c = xpe.c((byte) 64);
        if (c != zza) {
            return c - xpeVar.zza();
        }
        vke vkeVar = ((ioe) xpeVar).a;
        vke vkeVar2 = this.a;
        byte[] bArr = vkeVar2.b;
        int length = bArr.length;
        byte[] bArr2 = vkeVar.b;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return wie.a.compare(vkeVar2.p(), vkeVar.p());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ioe.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((ioe) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(xpe.c((byte) 64)), this.a});
    }

    public final String toString() {
        uge ugeVar;
        int i;
        boolean z;
        ahe aheVar = rhe.d;
        rhe rheVar = aheVar.c;
        if (rheVar == null) {
            uge ugeVar2 = aheVar.a;
            char[] cArr = ugeVar2.b;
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
                            ugeVar = new uge(ugeVar2.a.concat(".upperCase()"), cArr2);
                            byte[] bArr = ugeVar.g;
                            if (ugeVar2.h && !ugeVar.h) {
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
                                            nmb.g(waf.a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                                            return null;
                                        }
                                    }
                                }
                                ugeVar = new uge(ugeVar.a.concat(".ignoreCase()"), ugeVar.b, copyOf, true);
                            }
                        } else {
                            nmb.g("Cannot call upperCase() on a mixed-case alphabet");
                            return null;
                        }
                    } else {
                        i2++;
                    }
                } else {
                    ugeVar = ugeVar2;
                    break;
                }
            }
            if (ugeVar == ugeVar2) {
                rheVar = aheVar;
            } else {
                rheVar = new ahe(ugeVar);
            }
            aheVar.c = rheVar;
        }
        byte[] p = this.a.p();
        return rw6.o("h'", rheVar.c(p.length, p), "'");
    }

    @Override
    public final int zza() {
        return xpe.c((byte) 64);
    }
}
