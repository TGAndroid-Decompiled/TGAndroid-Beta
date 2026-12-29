package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import java.util.Arrays;
import java.util.List;
public final class atg extends c4 {
    public static final Parcelable.Creator<atg> CREATOR = new pvg((byte) 14);
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final atg h;
    public final lxg n;

    static {
        Process.myUid();
        Process.myPid();
    }

    public atg(int i, int i2, String str, String str2, String str3, int i3, List list, atg atgVar) {
        rxg rxgVar;
        rxg rxgVar2;
        lxg lxgVar;
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.f = str3;
        this.e = i3;
        dxg dxgVar = lxg.b;
        if (list instanceof ywg) {
            lxgVar = (lxg) ((ywg) list);
            if (lxgVar.k()) {
                Object[] array = lxgVar.toArray(ywg.a);
                int length = array.length;
                if (length == 0) {
                    rxgVar2 = rxg.e;
                    lxgVar = rxgVar2;
                } else {
                    rxgVar = new rxg(length, array);
                    lxgVar = rxgVar;
                }
            }
        } else {
            Object[] array2 = list.toArray();
            int length2 = array2.length;
            for (int i4 = 0; i4 < length2; i4++) {
                if (array2[i4] == null) {
                    i3g.j(mob.j(i4, "at index "));
                    throw null;
                }
            }
            if (length2 == 0) {
                rxgVar2 = rxg.e;
                lxgVar = rxgVar2;
            } else {
                rxgVar = new rxg(length2, array2);
                lxgVar = rxgVar;
            }
        }
        this.n = lxgVar;
        this.h = atgVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof atg) {
            atg atgVar = (atg) obj;
            if (this.a == atgVar.a && this.b == atgVar.b && this.e == atgVar.e && this.c.equals(atgVar.c) && k8i.a(this.d, atgVar.d) && k8i.a(this.f, atgVar.f) && k8i.a(this.h, atgVar.h) && this.n.equals(atgVar.n)) {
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
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        n0i.l(parcel, 3, this.c);
        n0i.l(parcel, 4, this.d);
        n0i.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        n0i.l(parcel, 6, this.f);
        n0i.k(parcel, 7, this.h, i);
        n0i.p(parcel, 8, this.n);
        n0i.s(parcel, r);
    }
}
