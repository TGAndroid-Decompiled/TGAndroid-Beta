package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class hef extends c4 {
    public static final Parcelable.Creator<hef> CREATOR = new i9f((byte) 14);
    public final String a;
    public final String b;
    public final gve c;
    public final String d;
    public final String e;
    public final Float f;
    public final cmf h;

    public hef(String str, String str2, gve gveVar, String str3, String str4, Float f, cmf cmfVar) {
        this.a = str;
        this.b = str2;
        this.c = gveVar;
        this.d = str3;
        this.e = str4;
        this.f = f;
        this.h = cmfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && hef.class == obj.getClass()) {
            hef hefVar = (hef) obj;
            if (idf.a(this.a, hefVar.a) && idf.a(this.b, hefVar.b) && idf.a(this.c, hefVar.c) && idf.a(this.d, hefVar.d) && idf.a(this.e, hefVar.e) && idf.a(this.f, hefVar.f) && idf.a(this.h, hefVar.h)) {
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
        StringBuilder m = irb.m("AppParcelable{title='", this.b, "', developerName='", this.d, "', formattedPrice='");
        m.append(this.e);
        m.append("', starRating=");
        m.append(this.f);
        m.append(", wearDetails=");
        uv6.v(m, valueOf, ", deepLinkUri='", this.a, "', icon=");
        return b00.k(m, valueOf2, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 1, this.a);
        u2f.l(parcel, 2, this.b);
        u2f.k(parcel, 3, this.c, i);
        u2f.l(parcel, 4, this.d);
        u2f.l(parcel, 5, this.e);
        u2f.e(parcel, 6, this.f);
        u2f.k(parcel, 7, this.h, i);
        u2f.s(parcel, r);
    }
}
