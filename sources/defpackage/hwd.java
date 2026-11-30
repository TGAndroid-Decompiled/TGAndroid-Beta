package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import java.util.Arrays;
import java.util.List;
public final class hwd extends c4 {
    public static final Parcelable.Creator<hwd> CREATOR = new xyd((byte) 14);
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final hwd h;
    public final t0e n;

    static {
        Process.myUid();
        Process.myPid();
    }

    public hwd(int i, int i2, String str, String str2, String str3, int i3, List list, hwd hwdVar) {
        z0e z0eVar;
        z0e z0eVar2;
        t0e t0eVar;
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.f = str3;
        this.e = i3;
        l0e l0eVar = t0e.b;
        if (list instanceof g0e) {
            t0eVar = (t0e) ((g0e) list);
            if (t0eVar.k()) {
                Object[] array = t0eVar.toArray(g0e.a);
                int length = array.length;
                if (length == 0) {
                    z0eVar2 = z0e.e;
                    t0eVar = z0eVar2;
                } else {
                    z0eVar = new z0e(length, array);
                    t0eVar = z0eVar;
                }
            }
        } else {
            Object[] array2 = list.toArray();
            int length2 = array2.length;
            for (int i4 = 0; i4 < length2; i4++) {
                if (array2[i4] == null) {
                    p4d.j(jl9.j(i4, "at index "));
                    throw null;
                }
            }
            if (length2 == 0) {
                z0eVar2 = z0e.e;
                t0eVar = z0eVar2;
            } else {
                z0eVar = new z0e(length2, array2);
                t0eVar = z0eVar;
            }
        }
        this.n = t0eVar;
        this.h = hwdVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hwd) {
            hwd hwdVar = (hwd) obj;
            if (this.a == hwdVar.a && this.b == hwdVar.b && this.e == hwdVar.e && this.c.equals(hwdVar.c) && raf.a(this.d, hwdVar.d) && raf.a(this.f, hwdVar.f) && raf.a(this.h, hwdVar.h) && this.n.equals(hwdVar.n)) {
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
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        u2f.l(parcel, 3, this.c);
        u2f.l(parcel, 4, this.d);
        u2f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        u2f.l(parcel, 6, this.f);
        u2f.k(parcel, 7, this.h, i);
        u2f.p(parcel, 8, this.n);
        u2f.s(parcel, r);
    }
}
