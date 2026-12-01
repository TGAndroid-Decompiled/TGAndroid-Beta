package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import java.util.Arrays;
import java.util.List;
public final class hxd extends c4 {
    public static final Parcelable.Creator<hxd> CREATOR = new wzd((byte) 14);
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final hxd h;
    public final s1e n;

    static {
        Process.myUid();
        Process.myPid();
    }

    public hxd(int i, int i2, String str, String str2, String str3, int i3, List list, hxd hxdVar) {
        y1e y1eVar;
        y1e y1eVar2;
        s1e s1eVar;
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.f = str3;
        this.e = i3;
        k1e k1eVar = s1e.b;
        if (list instanceof f1e) {
            s1eVar = (s1e) ((f1e) list);
            if (s1eVar.k()) {
                Object[] array = s1eVar.toArray(f1e.a);
                int length = array.length;
                if (length == 0) {
                    y1eVar2 = y1e.e;
                    s1eVar = y1eVar2;
                } else {
                    y1eVar = new y1e(length, array);
                    s1eVar = y1eVar;
                }
            }
        } else {
            Object[] array2 = list.toArray();
            int length2 = array2.length;
            for (int i4 = 0; i4 < length2; i4++) {
                if (array2[i4] == null) {
                    p5d.j(jm9.j(i4, "at index "));
                    throw null;
                }
            }
            if (length2 == 0) {
                y1eVar2 = y1e.e;
                s1eVar = y1eVar2;
            } else {
                y1eVar = new y1e(length2, array2);
                s1eVar = y1eVar;
            }
        }
        this.n = s1eVar;
        this.h = hxdVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hxd) {
            hxd hxdVar = (hxd) obj;
            if (this.a == hxdVar.a && this.b == hxdVar.b && this.e == hxdVar.e && this.c.equals(hxdVar.c) && rbf.a(this.d, hxdVar.d) && rbf.a(this.f, hxdVar.f) && rbf.a(this.h, hxdVar.h) && this.n.equals(hxdVar.n)) {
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
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        u3f.l(parcel, 3, this.c);
        u3f.l(parcel, 4, this.d);
        u3f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        u3f.l(parcel, 6, this.f);
        u3f.k(parcel, 7, this.h, i);
        u3f.p(parcel, 8, this.n);
        u3f.s(parcel, r);
    }
}
