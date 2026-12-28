package defpackage;

import java.util.Arrays;
public final class egh extends thh {
    public final rch a;

    public egh(rch rchVar) {
        this.a = rchVar;
    }

    @Override
    public final int compareTo(Object obj) {
        thh thhVar = (thh) obj;
        int zza = thhVar.zza();
        int c = thh.c((byte) 64);
        if (c != zza) {
            return c - thhVar.zza();
        }
        rch rchVar = ((egh) thhVar).a;
        rch rchVar2 = this.a;
        byte[] bArr = rchVar2.b;
        int length = bArr.length;
        byte[] bArr2 = rchVar.b;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return tah.a.compare(rchVar2.p(), rchVar.p());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || egh.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((egh) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(thh.c((byte) 64)), this.a});
    }

    public final String toString() {
        r8h r8hVar;
        int i;
        boolean z;
        x8h x8hVar = o9h.d;
        o9h o9hVar = x8hVar.c;
        if (o9hVar == null) {
            r8h r8hVar2 = x8hVar.a;
            char[] cArr = r8hVar2.b;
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
                            r8hVar = new r8h(r8hVar2.a.concat(".upperCase()"), cArr2);
                            byte[] bArr = r8hVar.g;
                            if (r8hVar2.h && !r8hVar.h) {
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
                                            vce.b(z3i.a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                                            return null;
                                        }
                                    }
                                }
                                r8hVar = new r8h(r8hVar.a.concat(".ignoreCase()"), r8hVar.b, copyOf, true);
                            }
                        } else {
                            vce.b("Cannot call upperCase() on a mixed-case alphabet");
                            return null;
                        }
                    } else {
                        i2++;
                    }
                } else {
                    r8hVar = r8hVar2;
                    break;
                }
            }
            if (r8hVar == r8hVar2) {
                o9hVar = x8hVar;
            } else {
                o9hVar = new x8h(r8hVar);
            }
            x8hVar.c = o9hVar;
        }
        byte[] p = this.a.p();
        return ss6.o("h'", o9hVar.c(p.length, p), "'");
    }

    @Override
    public final int zza() {
        return thh.c((byte) 64);
    }
}
