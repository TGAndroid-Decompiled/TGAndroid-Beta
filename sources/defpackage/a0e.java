package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import java.util.Arrays;
import java.util.List;
public final class a0e extends c4 {
    public static final Parcelable.Creator<a0e> CREATOR = new p2e((byte) 14);
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final a0e h;
    public final l4e n;

    static {
        Process.myUid();
        Process.myPid();
    }

    public a0e(int i, int i2, String str, String str2, String str3, int i3, List list, a0e a0eVar) {
        r4e r4eVar;
        r4e r4eVar2;
        l4e l4eVar;
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.f = str3;
        this.e = i3;
        d4e d4eVar = l4e.b;
        if (list instanceof y3e) {
            l4eVar = (l4e) ((y3e) list);
            if (l4eVar.k()) {
                Object[] array = l4eVar.toArray(y3e.a);
                int length = array.length;
                if (length == 0) {
                    r4eVar2 = r4e.e;
                    l4eVar = r4eVar2;
                } else {
                    r4eVar = new r4e(length, array);
                    l4eVar = r4eVar;
                }
            }
        } else {
            Object[] array2 = list.toArray();
            int length2 = array2.length;
            for (int i4 = 0; i4 < length2; i4++) {
                if (array2[i4] == null) {
                    b8d.i(io9.j(i4, "at index "));
                    throw null;
                }
            }
            if (length2 == 0) {
                r4eVar2 = r4e.e;
                l4eVar = r4eVar2;
            } else {
                r4eVar = new r4e(length2, array2);
                l4eVar = r4eVar;
            }
        }
        this.n = l4eVar;
        this.h = a0eVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a0e) {
            a0e a0eVar = (a0e) obj;
            if (this.a == a0eVar.a && this.b == a0eVar.b && this.e == a0eVar.e && this.c.equals(a0eVar.c) && lef.a(this.d, a0eVar.d) && lef.a(this.f, a0eVar.f) && lef.a(this.h, a0eVar.h) && this.n.equals(a0eVar.n)) {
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
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        q6f.l(parcel, 3, this.c);
        q6f.l(parcel, 4, this.d);
        q6f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        q6f.l(parcel, 6, this.f);
        q6f.k(parcel, 7, this.h, i);
        q6f.p(parcel, 8, this.n);
        q6f.s(parcel, r);
    }
}
