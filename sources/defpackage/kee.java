package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import java.util.Arrays;
import java.util.List;
public final class kee extends c4 {
    public static final Parcelable.Creator<kee> CREATOR = new yge((byte) 14);
    public final int a;
    public final int b;
    public final String c;
    public final String d;
    public final int e;
    public final String f;
    public final kee h;
    public final uie n;

    static {
        Process.myUid();
        Process.myPid();
    }

    public kee(int i, int i2, String str, String str2, String str3, int i3, List list, kee keeVar) {
        aje ajeVar;
        aje ajeVar2;
        uie uieVar;
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = str2;
        this.f = str3;
        this.e = i3;
        mie mieVar = uie.b;
        if (list instanceof hie) {
            uieVar = (uie) ((hie) list);
            if (uieVar.k()) {
                Object[] array = uieVar.toArray(hie.a);
                int length = array.length;
                if (length == 0) {
                    ajeVar2 = aje.e;
                    uieVar = ajeVar2;
                } else {
                    ajeVar = new aje(length, array);
                    uieVar = ajeVar;
                }
            }
        } else {
            Object[] array2 = list.toArray();
            int length2 = array2.length;
            for (int i4 = 0; i4 < length2; i4++) {
                if (array2[i4] == null) {
                    pod.j(bxb.i(i4, "at index "));
                    throw null;
                }
            }
            if (length2 == 0) {
                ajeVar2 = aje.e;
                uieVar = ajeVar2;
            } else {
                ajeVar = new aje(length2, array2);
                uieVar = ajeVar;
            }
        }
        this.n = uieVar;
        this.h = keeVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof kee) {
            kee keeVar = (kee) obj;
            if (this.a == keeVar.a && this.b == keeVar.b && this.e == keeVar.e && this.c.equals(keeVar.c) && ftf.a(this.d, keeVar.d) && ftf.a(this.f, keeVar.f) && ftf.a(this.h, keeVar.h) && this.n.equals(keeVar.n)) {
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
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        nlf.l(parcel, 3, this.c);
        nlf.l(parcel, 4, this.d);
        nlf.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        nlf.l(parcel, 6, this.f);
        nlf.k(parcel, 7, this.h, i);
        nlf.p(parcel, 8, this.n);
        nlf.s(parcel, r);
    }
}
