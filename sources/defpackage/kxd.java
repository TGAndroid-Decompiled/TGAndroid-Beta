package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import java.util.Arrays;
import java.util.List;
public final class kxd extends c4 {
    public static final Parcelable.Creator<kxd> CREATOR = new zzd((byte) 14);
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final kxd h;
    public final v1e n;

    static {
        Process.myUid();
        Process.myPid();
    }

    public kxd(int i, int i2, String str, String str2, String str3, int i3, List list, kxd kxdVar) {
        b2e b2eVar;
        b2e b2eVar2;
        v1e v1eVar;
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.f = str3;
        this.e = i3;
        n1e n1eVar = v1e.b;
        if (list instanceof i1e) {
            v1eVar = (v1e) ((i1e) list);
            if (v1eVar.k()) {
                Object[] array = v1eVar.toArray(i1e.a);
                int length = array.length;
                if (length == 0) {
                    b2eVar2 = b2e.e;
                    v1eVar = b2eVar2;
                } else {
                    b2eVar = new b2e(length, array);
                    v1eVar = b2eVar;
                }
            }
        } else {
            Object[] array2 = list.toArray();
            int length2 = array2.length;
            for (int i4 = 0; i4 < length2; i4++) {
                if (array2[i4] == null) {
                    s5d.j(mm9.j(i4, "at index "));
                    throw null;
                }
            }
            if (length2 == 0) {
                b2eVar2 = b2e.e;
                v1eVar = b2eVar2;
            } else {
                b2eVar = new b2e(length2, array2);
                v1eVar = b2eVar;
            }
        }
        this.n = v1eVar;
        this.h = kxdVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof kxd) {
            kxd kxdVar = (kxd) obj;
            if (this.a == kxdVar.a && this.b == kxdVar.b && this.e == kxdVar.e && this.c.equals(kxdVar.c) && ubf.a(this.d, kxdVar.d) && ubf.a(this.f, kxdVar.f) && ubf.a(this.h, kxdVar.h) && this.n.equals(kxdVar.n)) {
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
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        x3f.l(parcel, 3, this.c);
        x3f.l(parcel, 4, this.d);
        x3f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        x3f.l(parcel, 6, this.f);
        x3f.k(parcel, 7, this.h, i);
        x3f.p(parcel, 8, this.n);
        x3f.s(parcel, r);
    }
}
