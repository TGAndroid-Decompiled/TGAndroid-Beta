package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class vgh extends c4 {
    public static final Parcelable.Creator<vgh> CREATOR = new vbh((byte) 14);
    public final String a;
    public final String b;
    public final txg c;
    public final String d;
    public final String e;
    public final Float f;
    public final poh h;

    public vgh(String str, String str2, txg txgVar, String str3, String str4, Float f, poh pohVar) {
        this.a = str;
        this.b = str2;
        this.c = txgVar;
        this.d = str3;
        this.e = str4;
        this.f = f;
        this.h = pohVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && vgh.class == obj.getClass()) {
            vgh vghVar = (vgh) obj;
            if (eih.a(this.a, vghVar.a) && eih.a(this.b, vghVar.b) && eih.a(this.c, vghVar.c) && eih.a(this.d, vghVar.d) && eih.a(this.e, vghVar.e) && eih.a(this.f, vghVar.f) && eih.a(this.h, vghVar.h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.h});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.h);
        String valueOf2 = String.valueOf(this.c);
        StringBuilder m = ayb.m("AppParcelable{title='", this.b, "', developerName='", this.d, "', formattedPrice='");
        m.append(this.e);
        m.append("', starRating=");
        m.append(this.f);
        m.append(", wearDetails=");
        qz6.w(m, valueOf, ", deepLinkUri='", this.a, "', icon=");
        return w50.k(m, valueOf2, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 1, this.a);
        g6h.l(parcel, 2, this.b);
        g6h.k(parcel, 3, this.c, i);
        g6h.l(parcel, 4, this.d);
        g6h.l(parcel, 5, this.e);
        g6h.e(parcel, 6, this.f);
        g6h.k(parcel, 7, this.h, i);
        g6h.s(parcel, r);
    }
}
