package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import java.util.Arrays;
import java.util.List;
public final class q0e extends c4 {
    public static final Parcelable.Creator<q0e> CREATOR = new g3e((byte) 14);
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final q0e h;
    public final c5e n;

    static {
        Process.myUid();
        Process.myPid();
    }

    public q0e(int i, int i2, String str, String str2, String str3, int i3, List list, q0e q0eVar) {
        i5e i5eVar;
        i5e i5eVar2;
        c5e c5eVar;
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.f = str3;
        this.e = i3;
        u4e u4eVar = c5e.b;
        if (list instanceof p4e) {
            c5eVar = (c5e) ((p4e) list);
            if (c5eVar.k()) {
                Object[] array = c5eVar.toArray(p4e.a);
                int length = array.length;
                if (length == 0) {
                    i5eVar2 = i5e.e;
                    c5eVar = i5eVar2;
                } else {
                    i5eVar = new i5e(length, array);
                    c5eVar = i5eVar;
                }
            }
        } else {
            Object[] array2 = list.toArray();
            int length2 = array2.length;
            for (int i4 = 0; i4 < length2; i4++) {
                if (array2[i4] == null) {
                    t8d.i(gp9.k(i4, "at index "));
                    throw null;
                }
            }
            if (length2 == 0) {
                i5eVar2 = i5e.e;
                c5eVar = i5eVar2;
            } else {
                i5eVar = new i5e(length2, array2);
                c5eVar = i5eVar;
            }
        }
        this.n = c5eVar;
        this.h = q0eVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q0e) {
            q0e q0eVar = (q0e) obj;
            if (this.a == q0eVar.a && this.b == q0eVar.b && this.e == q0eVar.e && this.c.equals(q0eVar.c) && dff.a(this.d, q0eVar.d) && dff.a(this.f, q0eVar.f) && dff.a(this.h, q0eVar.h) && this.n.equals(q0eVar.n)) {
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
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        i7f.l(parcel, 3, this.c);
        i7f.l(parcel, 4, this.d);
        i7f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        i7f.l(parcel, 6, this.f);
        i7f.k(parcel, 7, this.h, i);
        i7f.p(parcel, 8, this.n);
        i7f.s(parcel, r);
    }
}
