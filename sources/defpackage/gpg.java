package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import java.util.Arrays;
import java.util.List;
public final class gpg extends c4 {
    public static final Parcelable.Creator<gpg> CREATOR = new urg((byte) 14);
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final gpg h;
    public final qtg n;

    static {
        Process.myUid();
        Process.myPid();
    }

    public gpg(int i, int i2, String str, String str2, String str3, int i3, List list, gpg gpgVar) {
        wtg wtgVar;
        wtg wtgVar2;
        qtg qtgVar;
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.f = str3;
        this.e = i3;
        itg itgVar = qtg.b;
        if (list instanceof dtg) {
            qtgVar = (qtg) ((dtg) list);
            if (qtgVar.k()) {
                Object[] array = qtgVar.toArray(dtg.a);
                int length = array.length;
                if (length == 0) {
                    wtgVar2 = wtg.e;
                    qtgVar = wtgVar2;
                } else {
                    wtgVar = new wtg(length, array);
                    qtgVar = wtgVar;
                }
            }
        } else {
            Object[] array2 = list.toArray();
            int length2 = array2.length;
            for (int i4 = 0; i4 < length2; i4++) {
                if (array2[i4] == null) {
                    i1g.h(emb.j(i4, "at index "));
                    throw null;
                }
            }
            if (length2 == 0) {
                wtgVar2 = wtg.e;
                qtgVar = wtgVar2;
            } else {
                wtgVar = new wtg(length2, array2);
                qtgVar = wtgVar;
            }
        }
        this.n = qtgVar;
        this.h = gpgVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gpg) {
            gpg gpgVar = (gpg) obj;
            if (this.a == gpgVar.a && this.b == gpgVar.b && this.e == gpgVar.e && this.c.equals(gpgVar.c) && t4i.a(this.d, gpgVar.d) && t4i.a(this.f, gpgVar.f) && t4i.a(this.h, gpgVar.h) && this.n.equals(gpgVar.n)) {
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
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        wwh.l(parcel, 3, this.c);
        wwh.l(parcel, 4, this.d);
        wwh.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        wwh.l(parcel, 6, this.f);
        wwh.k(parcel, 7, this.h, i);
        wwh.p(parcel, 8, this.n);
        wwh.s(parcel, r);
    }
}
