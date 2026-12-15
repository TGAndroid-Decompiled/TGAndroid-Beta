package defpackage;

import java.util.Arrays;
public final class tte extends ive {
    public final gqe a;

    public tte(gqe gqeVar) {
        this.a = gqeVar;
    }

    @Override
    public final int compareTo(Object obj) {
        ive iveVar = (ive) obj;
        int zza = iveVar.zza();
        int c = ive.c((byte) 64);
        if (c != zza) {
            return c - iveVar.zza();
        }
        gqe gqeVar = ((tte) iveVar).a;
        gqe gqeVar2 = this.a;
        byte[] bArr = gqeVar2.b;
        int length = bArr.length;
        byte[] bArr2 = gqeVar.b;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return hoe.a.compare(gqeVar2.p(), gqeVar.p());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || tte.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((tte) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(ive.c((byte) 64)), this.a});
    }

    public final String toString() {
        fme fmeVar;
        int i;
        boolean z;
        lme lmeVar = cne.d;
        cne cneVar = lmeVar.c;
        if (cneVar == null) {
            fme fmeVar2 = lmeVar.a;
            char[] cArr = fmeVar2.b;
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
                            fmeVar = new fme(fmeVar2.a.concat(".upperCase()"), cArr2);
                            byte[] bArr = fmeVar.g;
                            if (fmeVar2.h && !fmeVar.h) {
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
                                            prb.b(lgf.a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                                            return null;
                                        }
                                    }
                                }
                                fmeVar = new fme(fmeVar.a.concat(".ignoreCase()"), fmeVar.b, copyOf, true);
                            }
                        } else {
                            prb.b("Cannot call upperCase() on a mixed-case alphabet");
                            return null;
                        }
                    } else {
                        i2++;
                    }
                } else {
                    fmeVar = fmeVar2;
                    break;
                }
            }
            if (fmeVar == fmeVar2) {
                cneVar = lmeVar;
            } else {
                cneVar = new lme(fmeVar);
            }
            lmeVar.c = cneVar;
        }
        byte[] p = this.a.p();
        return io4.x("h'", cneVar.c(p.length, p), "'");
    }

    @Override
    public final int zza() {
        return ive.c((byte) 64);
    }
}
