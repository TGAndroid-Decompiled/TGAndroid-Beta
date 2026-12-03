package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import java.util.Arrays;
import java.util.List;
public final class kyd extends c4 {
    public static final Parcelable.Creator<kyd> CREATOR = new z0e((byte) 14);
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final kyd h;
    public final v2e n;

    static {
        Process.myUid();
        Process.myPid();
    }

    public kyd(int i, int i2, String str, String str2, String str3, int i3, List list, kyd kydVar) {
        b3e b3eVar;
        b3e b3eVar2;
        v2e v2eVar;
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.f = str3;
        this.e = i3;
        n2e n2eVar = v2e.b;
        if (list instanceof i2e) {
            v2eVar = (v2e) ((i2e) list);
            if (v2eVar.k()) {
                Object[] array = v2eVar.toArray(i2e.a);
                int length = array.length;
                if (length == 0) {
                    b3eVar2 = b3e.e;
                    v2eVar = b3eVar2;
                } else {
                    b3eVar = new b3e(length, array);
                    v2eVar = b3eVar;
                }
            }
        } else {
            Object[] array2 = list.toArray();
            int length2 = array2.length;
            for (int i4 = 0; i4 < length2; i4++) {
                if (array2[i4] == null) {
                    g7d.j(cn9.k(i4, "at index "));
                    throw null;
                }
            }
            if (length2 == 0) {
                b3eVar2 = b3e.e;
                v2eVar = b3eVar2;
            } else {
                b3eVar = new b3e(length2, array2);
                v2eVar = b3eVar;
            }
        }
        this.n = v2eVar;
        this.h = kydVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof kyd) {
            kyd kydVar = (kyd) obj;
            if (this.a == kydVar.a && this.b == kydVar.b && this.e == kydVar.e && this.c.equals(kydVar.c) && ucf.a(this.d, kydVar.d) && ucf.a(this.f, kydVar.f) && ucf.a(this.h, kydVar.h) && this.n.equals(kydVar.n)) {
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
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        v4f.l(parcel, 3, this.c);
        v4f.l(parcel, 4, this.d);
        v4f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        v4f.l(parcel, 6, this.f);
        v4f.k(parcel, 7, this.h, i);
        v4f.p(parcel, 8, this.n);
        v4f.s(parcel, r);
    }
}
