package defpackage;

import java.util.Arrays;
public final class are extends pse {
    public final mne a;

    public are(mne mneVar) {
        this.a = mneVar;
    }

    @Override
    public final int compareTo(Object obj) {
        pse pseVar = (pse) obj;
        int zza = pseVar.zza();
        int c = pse.c((byte) 64);
        if (c != zza) {
            return c - pseVar.zza();
        }
        mne mneVar = ((are) pseVar).a;
        mne mneVar2 = this.a;
        byte[] bArr = mneVar2.b;
        int length = bArr.length;
        byte[] bArr2 = mneVar.b;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return nle.a.compare(mneVar2.p(), mneVar.p());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || are.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((are) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(pse.c((byte) 64)), this.a});
    }

    public final String toString() {
        lje ljeVar;
        int i;
        boolean z;
        rje rjeVar = ike.d;
        ike ikeVar = rjeVar.c;
        if (ikeVar == null) {
            lje ljeVar2 = rjeVar.a;
            char[] cArr = ljeVar2.b;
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
                            ljeVar = new lje(ljeVar2.a.concat(".upperCase()"), cArr2);
                            byte[] bArr = ljeVar.g;
                            if (ljeVar2.h && !ljeVar.h) {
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
                                            xob.c(qdf.a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                                            return null;
                                        }
                                    }
                                }
                                ljeVar = new lje(ljeVar.a.concat(".ignoreCase()"), ljeVar.b, copyOf, true);
                            }
                        } else {
                            xob.c("Cannot call upperCase() on a mixed-case alphabet");
                            return null;
                        }
                    } else {
                        i2++;
                    }
                } else {
                    ljeVar = ljeVar2;
                    break;
                }
            }
            if (ljeVar == ljeVar2) {
                ikeVar = rjeVar;
            } else {
                ikeVar = new rje(ljeVar);
            }
            rjeVar.c = ikeVar;
        }
        byte[] p = this.a.p();
        return wx6.o("h'", ikeVar.c(p.length, p), "'");
    }

    @Override
    public final int zza() {
        return pse.c((byte) 64);
    }
}
