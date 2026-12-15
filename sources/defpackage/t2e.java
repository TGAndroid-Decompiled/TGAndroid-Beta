package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import java.util.Arrays;
import java.util.List;
public final class t2e extends c4 {
    public static final Parcelable.Creator<t2e> CREATOR = new i5e((byte) 14);
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final t2e h;
    public final e7e n;

    static {
        Process.myUid();
        Process.myPid();
    }

    public t2e(int i, int i2, String str, String str2, String str3, int i3, List list, t2e t2eVar) {
        k7e k7eVar;
        k7e k7eVar2;
        e7e e7eVar;
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.f = str3;
        this.e = i3;
        w6e w6eVar = e7e.b;
        if (list instanceof r6e) {
            e7eVar = (e7e) ((r6e) list);
            if (e7eVar.k()) {
                Object[] array = e7eVar.toArray(r6e.a);
                int length = array.length;
                if (length == 0) {
                    k7eVar2 = k7e.e;
                    e7eVar = k7eVar2;
                } else {
                    k7eVar = new k7e(length, array);
                    e7eVar = k7eVar;
                }
            }
        } else {
            Object[] array2 = list.toArray();
            int length2 = array2.length;
            for (int i4 = 0; i4 < length2; i4++) {
                if (array2[i4] == null) {
                    xad.f(ps9.j(i4, "at index "));
                    throw null;
                }
            }
            if (length2 == 0) {
                k7eVar2 = k7e.e;
                e7eVar = k7eVar2;
            } else {
                k7eVar = new k7e(length2, array2);
                e7eVar = k7eVar;
            }
        }
        this.n = e7eVar;
        this.h = t2eVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof t2e) {
            t2e t2eVar = (t2e) obj;
            if (this.a == t2eVar.a && this.b == t2eVar.b && this.e == t2eVar.e && this.c.equals(t2eVar.c) && ghf.a(this.d, t2eVar.d) && ghf.a(this.f, t2eVar.f) && ghf.a(this.h, t2eVar.h) && this.n.equals(t2eVar.n)) {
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
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        m9f.l(parcel, 3, this.c);
        m9f.l(parcel, 4, this.d);
        m9f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        m9f.l(parcel, 6, this.f);
        m9f.k(parcel, 7, this.h, i);
        m9f.p(parcel, 8, this.n);
        m9f.s(parcel, r);
    }
}
