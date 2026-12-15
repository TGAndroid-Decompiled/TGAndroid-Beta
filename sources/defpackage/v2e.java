package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import java.util.Arrays;
import java.util.List;
public final class v2e extends c4 {
    public static final Parcelable.Creator<v2e> CREATOR = new k5e((byte) 14);
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final v2e h;
    public final g7e n;

    static {
        Process.myUid();
        Process.myPid();
    }

    public v2e(int i, int i2, String str, String str2, String str3, int i3, List list, v2e v2eVar) {
        m7e m7eVar;
        m7e m7eVar2;
        g7e g7eVar;
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.f = str3;
        this.e = i3;
        y6e y6eVar = g7e.b;
        if (list instanceof t6e) {
            g7eVar = (g7e) ((t6e) list);
            if (g7eVar.k()) {
                Object[] array = g7eVar.toArray(t6e.a);
                int length = array.length;
                if (length == 0) {
                    m7eVar2 = m7e.e;
                    g7eVar = m7eVar2;
                } else {
                    m7eVar = new m7e(length, array);
                    g7eVar = m7eVar;
                }
            }
        } else {
            Object[] array2 = list.toArray();
            int length2 = array2.length;
            for (int i4 = 0; i4 < length2; i4++) {
                if (array2[i4] == null) {
                    zad.f(qs9.j(i4, "at index "));
                    throw null;
                }
            }
            if (length2 == 0) {
                m7eVar2 = m7e.e;
                g7eVar = m7eVar2;
            } else {
                m7eVar = new m7e(length2, array2);
                g7eVar = m7eVar;
            }
        }
        this.n = g7eVar;
        this.h = v2eVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v2e) {
            v2e v2eVar = (v2e) obj;
            if (this.a == v2eVar.a && this.b == v2eVar.b && this.e == v2eVar.e && this.c.equals(v2eVar.c) && ihf.a(this.d, v2eVar.d) && ihf.a(this.f, v2eVar.f) && ihf.a(this.h, v2eVar.h) && this.n.equals(v2eVar.n)) {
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
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        o9f.l(parcel, 3, this.c);
        o9f.l(parcel, 4, this.d);
        o9f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        o9f.l(parcel, 6, this.f);
        o9f.k(parcel, 7, this.h, i);
        o9f.p(parcel, 8, this.n);
        o9f.s(parcel, r);
    }
}
