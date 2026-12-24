package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import java.util.Arrays;
import java.util.List;
public final class g6e extends c4 {
    public static final Parcelable.Creator<g6e> CREATOR = new u8e((byte) 14);
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final g6e h;
    public final qae n;

    static {
        Process.myUid();
        Process.myPid();
    }

    public g6e(int i, int i2, String str, String str2, String str3, int i3, List list, g6e g6eVar) {
        wae waeVar;
        wae waeVar2;
        qae qaeVar;
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.f = str3;
        this.e = i3;
        iae iaeVar = qae.b;
        if (list instanceof dae) {
            qaeVar = (qae) ((dae) list);
            if (qaeVar.k()) {
                Object[] array = qaeVar.toArray(dae.a);
                int length = array.length;
                if (length == 0) {
                    waeVar2 = wae.e;
                    qaeVar = waeVar2;
                } else {
                    waeVar = new wae(length, array);
                    qaeVar = waeVar;
                }
            }
        } else {
            Object[] array2 = list.toArray();
            int length2 = array2.length;
            for (int i4 = 0; i4 < length2; i4++) {
                if (array2[i4] == null) {
                    hed.e(nu9.k(i4, "at index "));
                    throw null;
                }
            }
            if (length2 == 0) {
                waeVar2 = wae.e;
                qaeVar = waeVar2;
            } else {
                waeVar = new wae(length2, array2);
                qaeVar = waeVar;
            }
        }
        this.n = qaeVar;
        this.h = g6eVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g6e) {
            g6e g6eVar = (g6e) obj;
            if (this.a == g6eVar.a && this.b == g6eVar.b && this.e == g6eVar.e && this.c.equals(g6eVar.c) && rkf.a(this.d, g6eVar.d) && rkf.a(this.f, g6eVar.f) && rkf.a(this.h, g6eVar.h) && this.n.equals(g6eVar.n)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), this.c, this.d, this.f});
    }

    public final String toString() {
        String str = this.c;
        int length = str.length() + 18;
        String str2 = this.d;
        if (str2 != null) {
            length += str2.length();
        }
        StringBuilder sb = new StringBuilder(length);
        sb.append(this.a);
        sb.append("/");
        sb.append(str);
        if (str2 != null) {
            sb.append("[");
            if (str2.startsWith(str)) {
                sb.append((CharSequence) str2, str.length(), str2.length());
            } else {
                sb.append(str2);
            }
            sb.append("]");
        }
        String str3 = this.f;
        if (str3 != null) {
            sb.append("/");
            sb.append(Integer.toHexString(str3.hashCode()));
        }
        return sb.toString();
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        vcf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        vcf.l(parcel, 3, this.c);
        vcf.l(parcel, 4, this.d);
        vcf.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        vcf.l(parcel, 6, this.f);
        vcf.k(parcel, 7, this.h, i);
        vcf.p(parcel, 8, this.n);
        vcf.s(parcel, r);
    }
}
