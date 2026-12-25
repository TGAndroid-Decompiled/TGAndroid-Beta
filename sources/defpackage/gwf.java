package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class gwf extends c4 {
    public static final Parcelable.Creator<gwf> CREATOR = new grf((byte) 14);
    public final String a;
    public final String b;
    public final edf c;
    public final String d;
    public final String e;
    public final Float f;
    public final a4g h;

    public gwf(String str, String str2, edf edfVar, String str3, String str4, Float f, a4g a4gVar) {
        this.a = str;
        this.b = str2;
        this.c = edfVar;
        this.d = str3;
        this.e = str4;
        this.f = f;
        this.h = a4gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && gwf.class == obj.getClass()) {
            gwf gwfVar = (gwf) obj;
            if (kxf.a(this.a, gwfVar.a) && kxf.a(this.b, gwfVar.b) && kxf.a(this.c, gwfVar.c) && kxf.a(this.d, gwfVar.d) && kxf.a(this.e, gwfVar.e) && kxf.a(this.f, gwfVar.f) && kxf.a(this.h, gwfVar.h)) {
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
        StringBuilder m = bxb.m("AppParcelable{title='", this.b, "', developerName='", this.d, "', formattedPrice='");
        m.append(this.e);
        m.append("', starRating=");
        m.append(this.f);
        m.append(", wearDetails=");
        jz6.w(m, valueOf, ", deepLinkUri='", this.a, "', icon=");
        return y50.k(m, valueOf2, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 1, this.a);
        nlf.l(parcel, 2, this.b);
        nlf.k(parcel, 3, this.c, i);
        nlf.l(parcel, 4, this.d);
        nlf.l(parcel, 5, this.e);
        nlf.e(parcel, 6, this.f);
        nlf.k(parcel, 7, this.h, i);
        nlf.s(parcel, r);
    }
}
