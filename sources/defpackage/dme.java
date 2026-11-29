package defpackage;

import java.util.Arrays;
public final class dme extends sne {
    public final qie a;

    public dme(qie qieVar) {
        this.a = qieVar;
    }

    @Override
    public final int compareTo(Object obj) {
        sne sneVar = (sne) obj;
        int zza = sneVar.zza();
        int c = sne.c((byte) 64);
        if (c != zza) {
            return c - sneVar.zza();
        }
        qie qieVar = ((dme) sneVar).a;
        qie qieVar2 = this.a;
        byte[] bArr = qieVar2.b;
        int length = bArr.length;
        byte[] bArr2 = qieVar.b;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return rge.a.compare(qieVar2.p(), qieVar.p());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || dme.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((dme) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(sne.c((byte) 64)), this.a});
    }

    public final String toString() {
        oee oeeVar;
        int i;
        boolean z;
        uee ueeVar = mfe.d;
        mfe mfeVar = ueeVar.c;
        if (mfeVar == null) {
            oee oeeVar2 = ueeVar.a;
            char[] cArr = oeeVar2.b;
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
                            oeeVar = new oee(oeeVar2.a.concat(".upperCase()"), cArr2);
                            byte[] bArr = oeeVar.g;
                            if (oeeVar2.h && !oeeVar.h) {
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
                                            okb.g(n8f.a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                                            return null;
                                        }
                                    }
                                }
                                oeeVar = new oee(oeeVar.a.concat(".ignoreCase()"), oeeVar.b, copyOf, true);
                            }
                        } else {
                            okb.g("Cannot call upperCase() on a mixed-case alphabet");
                            return null;
                        }
                    } else {
                        i2++;
                    }
                } else {
                    oeeVar = oeeVar2;
                    break;
                }
            }
            if (oeeVar == oeeVar2) {
                mfeVar = ueeVar;
            } else {
                mfeVar = new uee(oeeVar);
            }
            ueeVar.c = mfeVar;
        }
        byte[] p = this.a.p();
        return te4.y("h'", mfeVar.c(p.length, p), "'");
    }

    @Override
    public final int zza() {
        return sne.c((byte) 64);
    }
}
