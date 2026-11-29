package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class bdf extends c4 {
    public static final Parcelable.Creator<bdf> CREATOR = new c8f((byte) 14);
    public final String a;
    public final String b;
    public final zte c;
    public final String d;
    public final String e;
    public final Float f;
    public final wkf h;

    public bdf(String str, String str2, zte zteVar, String str3, String str4, Float f, wkf wkfVar) {
        this.a = str;
        this.b = str2;
        this.c = zteVar;
        this.d = str3;
        this.e = str4;
        this.f = f;
        this.h = wkfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && bdf.class == obj.getClass()) {
            bdf bdfVar = (bdf) obj;
            if (ubf.a(this.a, bdfVar.a) && ubf.a(this.b, bdfVar.b) && ubf.a(this.c, bdfVar.c) && ubf.a(this.d, bdfVar.d) && ubf.a(this.e, bdfVar.e) && ubf.a(this.f, bdfVar.f) && ubf.a(this.h, bdfVar.h)) {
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
        StringBuilder l = yqb.l("AppParcelable{title='", this.b, "', developerName='", this.d, "', formattedPrice='");
        l.append(this.e);
        l.append("', starRating=");
        l.append(this.f);
        l.append(", wearDetails=");
        ow6.u(l, valueOf, ", deepLinkUri='", this.a, "', icon=");
        return b10.k(l, valueOf2, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 1, this.a);
        m1f.l(parcel, 2, this.b);
        m1f.k(parcel, 3, this.c, i);
        m1f.l(parcel, 4, this.d);
        m1f.l(parcel, 5, this.e);
        m1f.e(parcel, 6, this.f);
        m1f.k(parcel, 7, this.h, i);
        m1f.s(parcel, r);
    }
}
