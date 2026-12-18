package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import java.util.Arrays;
import java.util.List;
public final class cde extends c4 {
    public static final Parcelable.Creator<cde> CREATOR = new rfe((byte) 14);
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final cde h;
    public final nhe n;

    static {
        Process.myUid();
        Process.myPid();
    }

    public cde(int i, int i2, String str, String str2, String str3, int i3, List list, cde cdeVar) {
        the theVar;
        the theVar2;
        nhe nheVar;
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.f = str3;
        this.e = i3;
        fhe fheVar = nhe.b;
        if (list instanceof ahe) {
            nheVar = (nhe) ((ahe) list);
            if (nheVar.k()) {
                Object[] array = nheVar.toArray(ahe.a);
                int length = array.length;
                if (length == 0) {
                    theVar2 = the.e;
                    nheVar = theVar2;
                } else {
                    theVar = new the(length, array);
                    nheVar = theVar;
                }
            }
        } else {
            Object[] array2 = list.toArray();
            int length2 = array2.length;
            for (int i4 = 0; i4 < length2; i4++) {
                if (array2[i4] == null) {
                    ild.c(le9.l(i4, "at index "));
                    throw null;
                }
            }
            if (length2 == 0) {
                theVar2 = the.e;
                nheVar = theVar2;
            } else {
                theVar = new the(length2, array2);
                nheVar = theVar;
            }
        }
        this.n = nheVar;
        this.h = cdeVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cde) {
            cde cdeVar = (cde) obj;
            if (this.a == cdeVar.a && this.b == cdeVar.b && this.e == cdeVar.e && this.c.equals(cdeVar.c) && asf.b(this.d, cdeVar.d) && asf.b(this.f, cdeVar.f) && asf.b(this.h, cdeVar.h) && this.n.equals(cdeVar.n)) {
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
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        hkf.l(parcel, 3, this.c);
        hkf.l(parcel, 4, this.d);
        hkf.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        hkf.l(parcel, 6, this.f);
        hkf.k(parcel, 7, this.h, i);
        hkf.p(parcel, 8, this.n);
        hkf.s(parcel, r);
    }
}
