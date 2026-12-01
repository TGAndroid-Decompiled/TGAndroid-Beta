package defpackage;

import java.util.Arrays;
public final class moe extends bqe {
    public final zke a;

    public moe(zke zkeVar) {
        this.a = zkeVar;
    }

    @Override
    public final int compareTo(Object obj) {
        bqe bqeVar = (bqe) obj;
        int zza = bqeVar.zza();
        int c = bqe.c((byte) 64);
        if (c != zza) {
            return c - bqeVar.zza();
        }
        zke zkeVar = ((moe) bqeVar).a;
        zke zkeVar2 = this.a;
        byte[] bArr = zkeVar2.b;
        int length = bArr.length;
        byte[] bArr2 = zkeVar.b;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return aje.a.compare(zkeVar2.p(), zkeVar.p());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || moe.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((moe) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(bqe.c((byte) 64)), this.a});
    }

    public final String toString() {
        yge ygeVar;
        int i;
        boolean z;
        ehe eheVar = vhe.d;
        vhe vheVar = eheVar.c;
        if (vheVar == null) {
            yge ygeVar2 = eheVar.a;
            char[] cArr = ygeVar2.b;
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
                            ygeVar = new yge(ygeVar2.a.concat(".upperCase()"), cArr2);
                            byte[] bArr = ygeVar.g;
                            if (ygeVar2.h && !ygeVar.h) {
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
                                            rmb.g(abf.a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                                            return null;
                                        }
                                    }
                                }
                                ygeVar = new yge(ygeVar.a.concat(".ignoreCase()"), ygeVar.b, copyOf, true);
                            }
                        } else {
                            rmb.g("Cannot call upperCase() on a mixed-case alphabet");
                            return null;
                        }
                    } else {
                        i2++;
                    }
                } else {
                    ygeVar = ygeVar2;
                    break;
                }
            }
            if (ygeVar == ygeVar2) {
                vheVar = eheVar;
            } else {
                vheVar = new ehe(ygeVar);
            }
            eheVar.c = vheVar;
        }
        byte[] p = this.a.p();
        return rw6.o("h'", vheVar.c(p.length, p), "'");
    }

    @Override
    public final int zza() {
        return bqe.c((byte) 64);
    }
}
