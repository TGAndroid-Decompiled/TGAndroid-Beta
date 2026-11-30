package defpackage;

import java.util.Arrays;
public final class jne extends yoe {
    public final wje a;

    public jne(wje wjeVar) {
        this.a = wjeVar;
    }

    @Override
    public final int compareTo(Object obj) {
        yoe yoeVar = (yoe) obj;
        int zza = yoeVar.zza();
        int c = yoe.c((byte) 64);
        if (c != zza) {
            return c - yoeVar.zza();
        }
        wje wjeVar = ((jne) yoeVar).a;
        wje wjeVar2 = this.a;
        byte[] bArr = wjeVar2.b;
        int length = bArr.length;
        byte[] bArr2 = wjeVar.b;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return xhe.a.compare(wjeVar2.p(), wjeVar.p());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || jne.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((jne) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(yoe.c((byte) 64)), this.a});
    }

    public final String toString() {
        ufe ufeVar;
        int i;
        boolean z;
        age ageVar = sge.d;
        sge sgeVar = ageVar.c;
        if (sgeVar == null) {
            ufe ufeVar2 = ageVar.a;
            char[] cArr = ufeVar2.b;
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
                            ufeVar = new ufe(ufeVar2.a.concat(".upperCase()"), cArr2);
                            byte[] bArr = ufeVar.g;
                            if (ufeVar2.h && !ufeVar.h) {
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
                                            llb.g(v9f.a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                                            return null;
                                        }
                                    }
                                }
                                ufeVar = new ufe(ufeVar.a.concat(".ignoreCase()"), ufeVar.b, copyOf, true);
                            }
                        } else {
                            llb.g("Cannot call upperCase() on a mixed-case alphabet");
                            return null;
                        }
                    } else {
                        i2++;
                    }
                } else {
                    ufeVar = ufeVar2;
                    break;
                }
            }
            if (ufeVar == ufeVar2) {
                sgeVar = ageVar;
            } else {
                sgeVar = new age(ufeVar);
            }
            ageVar.c = sgeVar;
        }
        byte[] p = this.a.p();
        return uv6.o("h'", sgeVar.c(p.length, p), "'");
    }

    @Override
    public final int zza() {
        return yoe.c((byte) 64);
    }
}
