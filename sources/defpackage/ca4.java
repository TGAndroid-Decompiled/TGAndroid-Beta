package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
public final class ca4 extends c4 {
    public static final Parcelable.Creator<ca4> CREATOR = new xde((byte) 23);
    public final String a;
    public final byte[] b;
    public final byte[][] c;
    public final byte[][] d;
    public final byte[][] e;
    public final byte[][] f;
    public final int[] h;
    public final byte[][] n;

    public ca4(String str, byte[] bArr, byte[][] bArr2, byte[][] bArr3, byte[][] bArr4, byte[][] bArr5, int[] iArr, byte[][] bArr6) {
        this.a = str;
        this.b = bArr;
        this.c = bArr2;
        this.d = bArr3;
        this.e = bArr4;
        this.f = bArr5;
        this.h = iArr;
        this.n = bArr6;
    }

    public static List b(int[] iArr) {
        if (iArr == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        int length = iArr.length;
        int i = 0;
        while (i < length) {
            i = go4.g(iArr[i], i, 1, arrayList);
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static List c(byte[][] bArr) {
        if (bArr == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte[] bArr2 : bArr) {
            arrayList.add(Base64.encodeToString(bArr2, 3));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static void d(StringBuilder sb, String str, byte[][] bArr) {
        String str2;
        sb.append(str);
        sb.append("=");
        if (bArr == null) {
            str2 = "null";
        } else {
            sb.append("(");
            int length = bArr.length;
            boolean z = true;
            int i = 0;
            while (i < length) {
                byte[] bArr2 = bArr[i];
                if (!z) {
                    sb.append(", ");
                }
                sb.append("'");
                sb.append(Base64.encodeToString(bArr2, 3));
                sb.append("'");
                i++;
                z = false;
            }
            str2 = ")";
        }
        sb.append(str2);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ca4) {
            ca4 ca4Var = (ca4) obj;
            if (qjf.a(this.a, ca4Var.a) && Arrays.equals(this.b, ca4Var.b) && qjf.a(c(this.c), c(ca4Var.c)) && qjf.a(c(this.d), c(ca4Var.d)) && qjf.a(c(this.e), c(ca4Var.e)) && qjf.a(c(this.f), c(ca4Var.f)) && qjf.a(b(this.h), b(ca4Var.h)) && qjf.a(c(this.n), c(ca4Var.n))) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        String sb;
        StringBuilder m = o40.m("ExperimentTokens", "(");
        String str = this.a;
        if (str == null) {
            sb = "null";
        } else {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 2);
            sb2.append("'");
            sb2.append(str);
            sb2.append("'");
            sb = sb2.toString();
        }
        m.append(sb);
        m.append(", direct=");
        byte[] bArr = this.b;
        if (bArr == null) {
            m.append("null");
        } else {
            m.append("'");
            m.append(Base64.encodeToString(bArr, 3));
            m.append("'");
        }
        m.append(", ");
        d(m, "GAIA", this.c);
        m.append(", ");
        d(m, "PSEUDO", this.d);
        m.append(", ");
        d(m, "ALWAYS", this.e);
        m.append(", ");
        d(m, "OTHER", this.f);
        m.append(", ");
        m.append("weak");
        m.append("=");
        int[] iArr = this.h;
        if (iArr == null) {
            m.append("null");
        } else {
            m.append("(");
            int length = iArr.length;
            boolean z = true;
            int i = 0;
            while (i < length) {
                int i2 = iArr[i];
                if (!z) {
                    m.append(", ");
                }
                m.append(i2);
                i++;
                z = false;
            }
            m.append(")");
        }
        m.append(", ");
        d(m, "directs", this.n);
        m.append(")");
        return m.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 2, this.a);
        c9f.c(parcel, 3, this.b);
        c9f.d(parcel, 4, this.c);
        c9f.d(parcel, 5, this.d);
        c9f.d(parcel, 6, this.e);
        c9f.d(parcel, 7, this.f);
        c9f.g(parcel, 8, this.h);
        c9f.d(parcel, 9, this.n);
        c9f.s(parcel, r);
    }
}
