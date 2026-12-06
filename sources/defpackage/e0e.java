package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import java.util.Arrays;
import java.util.List;
public final class e0e extends c4 {
    public static final Parcelable.Creator<e0e> CREATOR = new u2e((byte) 14);
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final e0e h;
    public final q4e n;

    static {
        Process.myUid();
        Process.myPid();
    }

    public e0e(int i, int i2, String str, String str2, String str3, int i3, List list, e0e e0eVar) {
        w4e w4eVar;
        w4e w4eVar2;
        q4e q4eVar;
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.f = str3;
        this.e = i3;
        i4e i4eVar = q4e.b;
        if (list instanceof d4e) {
            q4eVar = (q4e) ((d4e) list);
            if (q4eVar.k()) {
                Object[] array = q4eVar.toArray(d4e.a);
                int length = array.length;
                if (length == 0) {
                    w4eVar2 = w4e.e;
                    q4eVar = w4eVar2;
                } else {
                    w4eVar = new w4e(length, array);
                    q4eVar = w4eVar;
                }
            }
        } else {
            Object[] array2 = list.toArray();
            int length2 = array2.length;
            for (int i4 = 0; i4 < length2; i4++) {
                if (array2[i4] == null) {
                    i8d.i(to9.k(i4, "at index "));
                    throw null;
                }
            }
            if (length2 == 0) {
                w4eVar2 = w4e.e;
                q4eVar = w4eVar2;
            } else {
                w4eVar = new w4e(length2, array2);
                q4eVar = w4eVar;
            }
        }
        this.n = q4eVar;
        this.h = e0eVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e0e) {
            e0e e0eVar = (e0e) obj;
            if (this.a == e0eVar.a && this.b == e0eVar.b && this.e == e0eVar.e && this.c.equals(e0eVar.c) && ref.a(this.d, e0eVar.d) && ref.a(this.f, e0eVar.f) && ref.a(this.h, e0eVar.h) && this.n.equals(e0eVar.n)) {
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
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u6f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        u6f.l(parcel, 3, this.c);
        u6f.l(parcel, 4, this.d);
        u6f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        u6f.l(parcel, 6, this.f);
        u6f.k(parcel, 7, this.h, i);
        u6f.p(parcel, 8, this.n);
        u6f.s(parcel, r);
    }
}
