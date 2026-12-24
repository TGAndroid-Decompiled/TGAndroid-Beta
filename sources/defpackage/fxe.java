package defpackage;

import java.util.Arrays;
public final class fxe extends uye {
    public final ste a;

    public fxe(ste steVar) {
        this.a = steVar;
    }

    @Override
    public final int compareTo(Object obj) {
        uye uyeVar = (uye) obj;
        int zza = uyeVar.zza();
        int c = uye.c((byte) 64);
        if (c != zza) {
            return c - uyeVar.zza();
        }
        ste steVar = ((fxe) uyeVar).a;
        ste steVar2 = this.a;
        byte[] bArr = steVar2.b;
        int length = bArr.length;
        byte[] bArr2 = steVar.b;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return tre.a.compare(steVar2.p(), steVar.p());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fxe.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((fxe) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(uye.c((byte) 64)), this.a});
    }

    public final String toString() {
        rpe rpeVar;
        int i;
        boolean z;
        xpe xpeVar = oqe.d;
        oqe oqeVar = xpeVar.c;
        if (oqeVar == null) {
            rpe rpeVar2 = xpeVar.a;
            char[] cArr = rpeVar2.b;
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
                            rpeVar = new rpe(rpeVar2.a.concat(".upperCase()"), cArr2);
                            byte[] bArr = rpeVar.g;
                            if (rpeVar2.h && !rpeVar.h) {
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
                                            cub.b(vjf.a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                                            return null;
                                        }
                                    }
                                }
                                rpeVar = new rpe(rpeVar.a.concat(".ignoreCase()"), rpeVar.b, copyOf, true);
                            }
                        } else {
                            cub.b("Cannot call upperCase() on a mixed-case alphabet");
                            return null;
                        }
                    } else {
                        i2++;
                    }
                } else {
                    rpeVar = rpeVar2;
                    break;
                }
            }
            if (rpeVar == rpeVar2) {
                oqeVar = xpeVar;
            } else {
                oqeVar = new xpe(rpeVar);
            }
            xpeVar.c = oqeVar;
        }
        byte[] p = this.a.p();
        return ho4.x("h'", oqeVar.c(p.length, p), "'");
    }

    @Override
    public final int zza() {
        return uye.c((byte) 64);
    }
}
