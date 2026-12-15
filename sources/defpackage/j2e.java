package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import java.util.Arrays;
import java.util.List;
public final class j2e extends c4 {
    public static final Parcelable.Creator<j2e> CREATOR = new y4e((byte) 14);
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final j2e h;
    public final u6e n;

    static {
        Process.myUid();
        Process.myPid();
    }

    public j2e(int i, int i2, String str, String str2, String str3, int i3, List list, j2e j2eVar) {
        a7e a7eVar;
        a7e a7eVar2;
        u6e u6eVar;
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.f = str3;
        this.e = i3;
        m6e m6eVar = u6e.b;
        if (list instanceof h6e) {
            u6eVar = (u6e) ((h6e) list);
            if (u6eVar.k()) {
                Object[] array = u6eVar.toArray(h6e.a);
                int length = array.length;
                if (length == 0) {
                    a7eVar2 = a7e.e;
                    u6eVar = a7eVar2;
                } else {
                    a7eVar = new a7e(length, array);
                    u6eVar = a7eVar;
                }
            }
        } else {
            Object[] array2 = list.toArray();
            int length2 = array2.length;
            for (int i4 = 0; i4 < length2; i4++) {
                if (array2[i4] == null) {
                    oad.f(ms9.j(i4, "at index "));
                    throw null;
                }
            }
            if (length2 == 0) {
                a7eVar2 = a7e.e;
                u6eVar = a7eVar2;
            } else {
                a7eVar = new a7e(length2, array2);
                u6eVar = a7eVar;
            }
        }
        this.n = u6eVar;
        this.h = j2eVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j2e) {
            j2e j2eVar = (j2e) obj;
            if (this.a == j2eVar.a && this.b == j2eVar.b && this.e == j2eVar.e && this.c.equals(j2eVar.c) && wgf.a(this.d, j2eVar.d) && wgf.a(this.f, j2eVar.f) && wgf.a(this.h, j2eVar.h) && this.n.equals(j2eVar.n)) {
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
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        c9f.l(parcel, 3, this.c);
        c9f.l(parcel, 4, this.d);
        c9f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        c9f.l(parcel, 6, this.f);
        c9f.k(parcel, 7, this.h, i);
        c9f.p(parcel, 8, this.n);
        c9f.s(parcel, r);
    }
}
