package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class qs6 implements jm7 {
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    public qs6(String str, byte[] bArr, int i, int i2) {
        byte b;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1949883051:
                if (str.equals("com.android.capture.fps")) {
                    c = 0;
                    break;
                }
                break;
            case -269399509:
                if (str.equals("auxiliary.tracks.interleaved")) {
                    c = 1;
                    break;
                }
                break;
            case 1011693540:
                if (str.equals("auxiliary.tracks.length")) {
                    c = 2;
                    break;
                }
                break;
            case 1098277265:
                if (str.equals("auxiliary.tracks.offset")) {
                    c = 3;
                    break;
                }
                break;
            case 2002123038:
                if (str.equals("auxiliary.tracks.map")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                if (i2 == 23 && bArr.length == 4) {
                    r2 = true;
                }
                m7f.f(r2);
                break;
            case 1:
                if (i2 == 75 && bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    r2 = true;
                }
                m7f.f(r2);
                break;
            case 2:
            case 3:
                if (i2 == 78 && bArr.length == 8) {
                    r2 = true;
                }
                m7f.f(r2);
                break;
            case 4:
                m7f.f(i2 == 0);
                break;
        }
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final is4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final ArrayList d() {
        m7f.o("Metadata is not an auxiliary tracks map", this.a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.b;
        byte b = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i = jo4.g(bArr[i + 2] & 255, i, 1, arrayList)) {
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && qs6.class == obj.getClass()) {
                qs6 qs6Var = (qs6) obj;
                if (this.a.equals(qs6Var.a) && Arrays.equals(this.b, qs6Var.b) && this.c == qs6Var.c && this.d == qs6Var.d) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + zu2.h(527, 31, this.a)) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        String sb;
        boolean z;
        boolean z2;
        String str = this.a;
        byte[] bArr = this.b;
        int i = this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 23) {
                    if (i != 67) {
                        if (i != 75) {
                            if (i == 78) {
                                sb = String.valueOf(new t68(bArr).G());
                            }
                            sb = pmc.g0(bArr);
                        } else {
                            sb = String.valueOf(bArr[0] & 255);
                        }
                    } else {
                        if (bArr.length >= 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        m7f.b(bArr.length, 4, "array too small: %s < %s", z2);
                        sb = String.valueOf(h1f.c(bArr[0], bArr[1], bArr[2], bArr[3]));
                    }
                } else {
                    if (bArr.length >= 4) {
                        z = true;
                    } else {
                        z = false;
                    }
                    m7f.b(bArr.length, 4, "array too small: %s < %s", z);
                    sb = String.valueOf(Float.intBitsToFloat(h1f.c(bArr[0], bArr[1], bArr[2], bArr[3])));
                }
            } else {
                sb = pmc.r(bArr);
            }
        } else {
            if (str.equals("auxiliary.tracks.map")) {
                ArrayList d = d();
                StringBuilder r = jo4.r("track types = ");
                new b36(String.valueOf(',')).c(r, d.iterator());
                sb = r.toString();
            }
            sb = pmc.g0(bArr);
        }
        return jo4.q("mdta: key=", str, ", value=", sb);
    }

    @Override
    public final void b(rz6 rz6Var) {
    }
}
