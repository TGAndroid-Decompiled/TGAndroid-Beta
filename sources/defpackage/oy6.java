package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
public final class oy6 implements cs7 {
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    public oy6(String str, byte[] bArr, int i, int i2) {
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
                nif.f(r2);
                break;
            case 1:
                if (i2 == 75 && bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    r2 = true;
                }
                nif.f(r2);
                break;
            case 2:
            case 3:
                if (i2 == 78 && bArr.length == 8) {
                    r2 = true;
                }
                nif.f(r2);
                break;
            case 4:
                nif.f(i2 == 0);
                break;
        }
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final ew4 a() {
        return null;
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final ArrayList d() {
        nif.p("Metadata is not an auxiliary tracks map", this.a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.b;
        byte b = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i = ny6.e(bArr[i + 2] & 255, i, 1, arrayList)) {
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && oy6.class == obj.getClass()) {
            oy6 oy6Var = (oy6) obj;
            if (this.a.equals(oy6Var.a) && Arrays.equals(this.b, oy6Var.b) && this.c == oy6Var.c && this.d == oy6Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + xv2.k(527, 31, this.a)) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        String sb;
        String str = this.a;
        byte[] bArr = this.b;
        int i = this.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 23) {
                    if (i != 67) {
                        if (i != 75) {
                            if (i == 78) {
                                sb = String.valueOf(new jd8(bArr).G());
                            }
                            sb = ovc.l0(bArr);
                        } else {
                            sb = String.valueOf(bArr[0] & 255);
                        }
                    } else {
                        sb = String.valueOf(bcf.c(bArr));
                    }
                } else {
                    sb = String.valueOf(Float.intBitsToFloat(bcf.c(bArr)));
                }
            } else {
                sb = ovc.t(bArr);
            }
        } else {
            if (str.equals("auxiliary.tracks.map")) {
                ArrayList d = d();
                StringBuilder s = nk4.s("track types = ");
                new ix2(String.valueOf(','), (byte) 1).a(s, d.iterator());
                sb = s.toString();
            }
            sb = ovc.l0(bArr);
        }
        return ny6.n("mdta: key=", str, ", value=", sb);
    }

    @Override
    public final void b(m57 m57Var) {
    }
}
