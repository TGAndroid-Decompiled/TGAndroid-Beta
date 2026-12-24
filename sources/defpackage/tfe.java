package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import java.util.Arrays;
import java.util.List;
public final class tfe extends c4 {
    public static final Parcelable.Creator<tfe> CREATOR = new hie((byte) 14);
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final tfe h;
    public final dke n;

    static {
        Process.myUid();
        Process.myPid();
    }

    public tfe(int i, int i2, String str, String str2, String str3, int i3, List list, tfe tfeVar) {
        jke jkeVar;
        jke jkeVar2;
        dke dkeVar;
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.f = str3;
        this.e = i3;
        vje vjeVar = dke.b;
        if (list instanceof qje) {
            dkeVar = (dke) ((qje) list);
            if (dkeVar.k()) {
                Object[] array = dkeVar.toArray(qje.a);
                int length = array.length;
                if (length == 0) {
                    jkeVar2 = jke.e;
                    dkeVar = jkeVar2;
                } else {
                    jkeVar = new jke(length, array);
                    dkeVar = jkeVar;
                }
            }
        } else {
            Object[] array2 = list.toArray();
            int length2 = array2.length;
            for (int i4 = 0; i4 < length2; i4++) {
                if (array2[i4] == null) {
                    uod.j(dg9.m(i4, "at index "));
                    throw null;
                }
            }
            if (length2 == 0) {
                jkeVar2 = jke.e;
                dkeVar = jkeVar2;
            } else {
                jkeVar = new jke(length2, array2);
                dkeVar = jkeVar;
            }
        }
        this.n = dkeVar;
        this.h = tfeVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tfe) {
            tfe tfeVar = (tfe) obj;
            if (this.a == tfeVar.a && this.b == tfeVar.b && this.e == tfeVar.e && this.c.equals(tfeVar.c) && nuf.b(this.d, tfeVar.d) && nuf.b(this.f, tfeVar.f) && nuf.b(this.h, tfeVar.h) && this.n.equals(tfeVar.n)) {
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
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        umf.l(parcel, 3, this.c);
        umf.l(parcel, 4, this.d);
        umf.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        umf.l(parcel, 6, this.f);
        umf.k(parcel, 7, this.h, i);
        umf.p(parcel, 8, this.n);
        umf.s(parcel, r);
    }
}
