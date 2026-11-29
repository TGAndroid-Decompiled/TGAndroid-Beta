package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import java.util.Arrays;
import java.util.List;
public final class bvd extends c4 {
    public static final Parcelable.Creator<bvd> CREATOR = new rxd((byte) 14);
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final bvd h;
    public final nzd n;

    static {
        Process.myUid();
        Process.myPid();
    }

    public bvd(int i, int i2, String str, String str2, String str3, int i3, List list, bvd bvdVar) {
        tzd tzdVar;
        tzd tzdVar2;
        nzd nzdVar;
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.f = str3;
        this.e = i3;
        fzd fzdVar = nzd.b;
        if (list instanceof azd) {
            nzdVar = (nzd) ((azd) list);
            if (nzdVar.k()) {
                Object[] array = nzdVar.toArray(azd.a);
                int length = array.length;
                if (length == 0) {
                    tzdVar2 = tzd.e;
                    nzdVar = tzdVar2;
                } else {
                    tzdVar = new tzd(length, array);
                    nzdVar = tzdVar;
                }
            }
        } else {
            Object[] array2 = list.toArray();
            int length2 = array2.length;
            for (int i4 = 0; i4 < length2; i4++) {
                if (array2[i4] == null) {
                    w3d.j(mk9.k(i4, "at index "));
                    throw null;
                }
            }
            if (length2 == 0) {
                tzdVar2 = tzd.e;
                nzdVar = tzdVar2;
            } else {
                tzdVar = new tzd(length2, array2);
                nzdVar = tzdVar;
            }
        }
        this.n = nzdVar;
        this.h = bvdVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bvd) {
            bvd bvdVar = (bvd) obj;
            if (this.a == bvdVar.a && this.b == bvdVar.b && this.e == bvdVar.e && this.c.equals(bvdVar.c) && j9f.a(this.d, bvdVar.d) && j9f.a(this.f, bvdVar.f) && j9f.a(this.h, bvdVar.h) && this.n.equals(bvdVar.n)) {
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
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        m1f.l(parcel, 3, this.c);
        m1f.l(parcel, 4, this.d);
        m1f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        m1f.l(parcel, 6, this.f);
        m1f.k(parcel, 7, this.h, i);
        m1f.p(parcel, 8, this.n);
        m1f.s(parcel, r);
    }
}
