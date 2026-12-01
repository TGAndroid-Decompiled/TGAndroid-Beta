package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import java.util.Arrays;
import java.util.List;
public final class lxd extends c4 {
    public static final Parcelable.Creator<lxd> CREATOR = new a0e((byte) 14);
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final lxd h;
    public final w1e n;

    static {
        Process.myUid();
        Process.myPid();
    }

    public lxd(int i, int i2, String str, String str2, String str3, int i3, List list, lxd lxdVar) {
        c2e c2eVar;
        c2e c2eVar2;
        w1e w1eVar;
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.f = str3;
        this.e = i3;
        o1e o1eVar = w1e.b;
        if (list instanceof j1e) {
            w1eVar = (w1e) ((j1e) list);
            if (w1eVar.k()) {
                Object[] array = w1eVar.toArray(j1e.a);
                int length = array.length;
                if (length == 0) {
                    c2eVar2 = c2e.e;
                    w1eVar = c2eVar2;
                } else {
                    c2eVar = new c2e(length, array);
                    w1eVar = c2eVar;
                }
            }
        } else {
            Object[] array2 = list.toArray();
            int length2 = array2.length;
            for (int i4 = 0; i4 < length2; i4++) {
                if (array2[i4] == null) {
                    u5d.j(nm9.j(i4, "at index "));
                    throw null;
                }
            }
            if (length2 == 0) {
                c2eVar2 = c2e.e;
                w1eVar = c2eVar2;
            } else {
                c2eVar = new c2e(length2, array2);
                w1eVar = c2eVar;
            }
        }
        this.n = w1eVar;
        this.h = lxdVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lxd) {
            lxd lxdVar = (lxd) obj;
            if (this.a == lxdVar.a && this.b == lxdVar.b && this.e == lxdVar.e && this.c.equals(lxdVar.c) && vbf.a(this.d, lxdVar.d) && vbf.a(this.f, lxdVar.f) && vbf.a(this.h, lxdVar.h) && this.n.equals(lxdVar.n)) {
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
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        y3f.l(parcel, 3, this.c);
        y3f.l(parcel, 4, this.d);
        y3f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        y3f.l(parcel, 6, this.f);
        y3f.k(parcel, 7, this.h, i);
        y3f.p(parcel, 8, this.n);
        y3f.s(parcel, r);
    }
}
