package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import java.util.Arrays;
import java.util.List;
public final class lyd extends c4 {
    public static final Parcelable.Creator<lyd> CREATOR = new a1e((byte) 14);
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final lyd h;
    public final w2e n;

    static {
        Process.myUid();
        Process.myPid();
    }

    public lyd(int i, int i2, String str, String str2, String str3, int i3, List list, lyd lydVar) {
        c3e c3eVar;
        c3e c3eVar2;
        w2e w2eVar;
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.f = str3;
        this.e = i3;
        o2e o2eVar = w2e.b;
        if (list instanceof j2e) {
            w2eVar = (w2e) ((j2e) list);
            if (w2eVar.k()) {
                Object[] array = w2eVar.toArray(j2e.a);
                int length = array.length;
                if (length == 0) {
                    c3eVar2 = c3e.e;
                    w2eVar = c3eVar2;
                } else {
                    c3eVar = new c3e(length, array);
                    w2eVar = c3eVar;
                }
            }
        } else {
            Object[] array2 = list.toArray();
            int length2 = array2.length;
            for (int i4 = 0; i4 < length2; i4++) {
                if (array2[i4] == null) {
                    h7d.j(dn9.k(i4, "at index "));
                    throw null;
                }
            }
            if (length2 == 0) {
                c3eVar2 = c3e.e;
                w2eVar = c3eVar2;
            } else {
                c3eVar = new c3e(length2, array2);
                w2eVar = c3eVar;
            }
        }
        this.n = w2eVar;
        this.h = lydVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lyd) {
            lyd lydVar = (lyd) obj;
            if (this.a == lydVar.a && this.b == lydVar.b && this.e == lydVar.e && this.c.equals(lydVar.c) && vcf.a(this.d, lydVar.d) && vcf.a(this.f, lydVar.f) && vcf.a(this.h, lydVar.h) && this.n.equals(lydVar.n)) {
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
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        w4f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        w4f.l(parcel, 3, this.c);
        w4f.l(parcel, 4, this.d);
        w4f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        w4f.l(parcel, 6, this.f);
        w4f.k(parcel, 7, this.h, i);
        w4f.p(parcel, 8, this.n);
        w4f.s(parcel, r);
    }
}
