package defpackage;

import java.util.Arrays;
public final class loe extends aqe {
    public final yke a;

    public loe(yke ykeVar) {
        this.a = ykeVar;
    }

    @Override
    public final int compareTo(Object obj) {
        aqe aqeVar = (aqe) obj;
        int zza = aqeVar.zza();
        int c = aqe.c((byte) 64);
        if (c != zza) {
            return c - aqeVar.zza();
        }
        yke ykeVar = ((loe) aqeVar).a;
        yke ykeVar2 = this.a;
        byte[] bArr = ykeVar2.b;
        int length = bArr.length;
        byte[] bArr2 = ykeVar.b;
        if (length != bArr2.length) {
            return bArr.length - bArr2.length;
        }
        return zie.a.compare(ykeVar2.p(), ykeVar.p());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || loe.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((loe) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(aqe.c((byte) 64)), this.a});
    }

    public final String toString() {
        xge xgeVar;
        int i;
        boolean z;
        dhe dheVar = uhe.d;
        uhe uheVar = dheVar.c;
        if (uheVar == null) {
            xge xgeVar2 = dheVar.a;
            char[] cArr = xgeVar2.b;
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
                            xgeVar = new xge(xgeVar2.a.concat(".upperCase()"), cArr2);
                            byte[] bArr = xgeVar.g;
                            if (xgeVar2.h && !xgeVar.h) {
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
                                            qmb.g(zaf.a("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c4), Character.valueOf(c5)));
                                            return null;
                                        }
                                    }
                                }
                                xgeVar = new xge(xgeVar.a.concat(".ignoreCase()"), xgeVar.b, copyOf, true);
                            }
                        } else {
                            qmb.g("Cannot call upperCase() on a mixed-case alphabet");
                            return null;
                        }
                    } else {
                        i2++;
                    }
                } else {
                    xgeVar = xgeVar2;
                    break;
                }
            }
            if (xgeVar == xgeVar2) {
                uheVar = dheVar;
            } else {
                uheVar = new dhe(xgeVar);
            }
            dheVar.c = uheVar;
        }
        byte[] p = this.a.p();
        return sw6.o("h'", uheVar.c(p.length, p), "'");
    }

    @Override
    public final int zza() {
        return aqe.c((byte) 64);
    }
}
