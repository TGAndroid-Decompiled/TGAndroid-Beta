package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import java.util.Arrays;
import java.util.List;
public final class o0h extends e4 {
    public static final Parcelable.Creator<o0h> CREATOR = new d3h((byte) 14);
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final o0h h;
    public final z4h n;

    static {
        Process.myUid();
        Process.myPid();
    }

    public o0h(int i, int i2, String str, String str2, String str3, int i3, List list, o0h o0hVar) {
        f5h f5hVar;
        f5h f5hVar2;
        z4h z4hVar;
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.f = str3;
        this.e = i3;
        r4h r4hVar = z4h.b;
        if (list instanceof m4h) {
            z4hVar = (z4h) ((m4h) list);
            if (z4hVar.k()) {
                Object[] array = z4hVar.toArray(m4h.a);
                int length = array.length;
                if (length == 0) {
                    f5hVar2 = f5h.e;
                    z4hVar = f5hVar2;
                } else {
                    f5hVar = new f5h(length, array);
                    z4hVar = f5hVar;
                }
            }
        } else {
            Object[] array2 = list.toArray();
            int length2 = array2.length;
            for (int i4 = 0; i4 < length2; i4++) {
                if (array2[i4] == null) {
                    scg.i(loa.k(i4, "at index "));
                    throw null;
                }
            }
            if (length2 == 0) {
                f5hVar2 = f5h.e;
                z4hVar = f5hVar2;
            } else {
                f5hVar = new f5h(length2, array2);
                z4hVar = f5hVar;
            }
        }
        this.n = z4hVar;
        this.h = o0hVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o0h) {
            o0h o0hVar = (o0h) obj;
            if (this.a == o0hVar.a && this.b == o0hVar.b && this.e == o0hVar.e && this.c.equals(o0hVar.c) && hji.a(this.d, o0hVar.d) && hji.a(this.f, o0hVar.f) && hji.a(this.h, o0hVar.h) && this.n.equals(o0hVar.n)) {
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
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        o8i.l(parcel, 3, this.c);
        o8i.l(parcel, 4, this.d);
        o8i.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        o8i.l(parcel, 6, this.f);
        o8i.k(parcel, 7, this.h, i);
        o8i.p(parcel, 8, this.n);
        o8i.s(parcel, r);
    }
}
