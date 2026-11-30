package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import java.util.Arrays;
import java.util.List;
public final class pud extends c4 {
    public static final Parcelable.Creator<pud> CREATOR = new exd((byte) 14);
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final pud h;
    public final azd n;

    static {
        Process.myUid();
        Process.myPid();
    }

    public pud(int i, int i2, String str, String str2, String str3, int i3, List list, pud pudVar) {
        fzd fzdVar;
        fzd fzdVar2;
        azd azdVar;
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.f = str3;
        this.e = i3;
        syd sydVar = azd.b;
        if (list instanceof nyd) {
            azdVar = (azd) ((nyd) list);
            if (azdVar.k()) {
                Object[] array = azdVar.toArray(nyd.a);
                int length = array.length;
                if (length == 0) {
                    fzdVar2 = fzd.e;
                    azdVar = fzdVar2;
                } else {
                    fzdVar = new fzd(length, array);
                    azdVar = fzdVar;
                }
            }
        } else {
            Object[] array2 = list.toArray();
            int length2 = array2.length;
            for (int i4 = 0; i4 < length2; i4++) {
                if (array2[i4] == null) {
                    m6d.h(ck9.k(i4, "at index "));
                    throw null;
                }
            }
            if (length2 == 0) {
                fzdVar2 = fzd.e;
                azdVar = fzdVar2;
            } else {
                fzdVar = new fzd(length2, array2);
                azdVar = fzdVar;
            }
        }
        this.n = azdVar;
        this.h = pudVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pud) {
            pud pudVar = (pud) obj;
            if (this.a == pudVar.a && this.b == pudVar.b && this.e == pudVar.e && this.c.equals(pudVar.c) && x8f.a(this.d, pudVar.d) && x8f.a(this.f, pudVar.f) && x8f.a(this.h, pudVar.h) && this.n.equals(pudVar.n)) {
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
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        a1f.l(parcel, 3, this.c);
        a1f.l(parcel, 4, this.d);
        a1f.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        a1f.l(parcel, 6, this.f);
        a1f.k(parcel, 7, this.h, i);
        a1f.p(parcel, 8, this.n);
        a1f.s(parcel, r);
    }
}
