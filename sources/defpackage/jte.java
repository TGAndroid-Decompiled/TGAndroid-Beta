package defpackage;

import java.util.Arrays;
public final class jte extends yue {
    public final wpe a;

    public jte(wpe wpeVar) {
        this.a = wpeVar;
    }

    @Override
    public final int compareTo(Object obj) {
        yue yueVar = (yue) obj;
        int zza = yueVar.zza();
        int c = yue.c((byte) 64);
        if (c != zza) {
            return c - yueVar.zza();
        }
        wpe wpeVar = ((jte) yueVar).a;
        wpe wpeVar2 = this.a;
        byte[] bArr = wpeVar2.b;
        int length = bArr.length;
        byte[] bArr2 = wpeVar.b;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return xne.a.compare(wpeVar2.p(), wpeVar.p());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || jte.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((jte) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(yue.c((byte) 64)), this.a});
    }

    public final String toString() {
        vle vleVar;
        int i;
        boolean z;
        bme bmeVar = sme.d;
        sme smeVar = bmeVar.c;
        if (smeVar == null) {
            vle vleVar2 = bmeVar.a;
            char[] cArr = vleVar2.b;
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
                            vleVar = new vle(vleVar2.a.concat(".upperCase()"), cArr2);
                            byte[] bArr = vleVar.g;
                            if (vleVar2.h && !vleVar.h) {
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
                                            irb.b(bgf.a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                                            return null;
                                        }
                                    }
                                }
                                vleVar = new vle(vleVar.a.concat(".ignoreCase()"), vleVar.b, copyOf, true);
                            }
                        } else {
                            irb.b("Cannot call upperCase() on a mixed-case alphabet");
                            return null;
                        }
                    } else {
                        i2++;
                    }
                } else {
                    vleVar = vleVar2;
                    break;
                }
            }
            if (vleVar == vleVar2) {
                smeVar = bmeVar;
            } else {
                smeVar = new bme(vleVar);
            }
            bmeVar.c = smeVar;
        }
        byte[] p = this.a.p();
        return go4.x("h'", smeVar.c(p.length, p), "'");
    }

    @Override
    public final int zza() {
        return yue.c((byte) 64);
    }
}
