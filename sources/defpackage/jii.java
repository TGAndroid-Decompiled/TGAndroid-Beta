package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class jii extends e4 {
    public static final Parcelable.Creator<jii> CREATOR = new kdi((byte) 14);
    public final String a;
    public final String b;
    public final izh c;
    public final String d;
    public final String e;
    public final Float f;
    public final cqi h;

    public jii(String str, String str2, izh izhVar, String str3, String str4, Float f, cqi cqiVar) {
        this.a = str;
        this.b = str2;
        this.c = izhVar;
        this.d = str3;
        this.e = str4;
        this.f = f;
        this.h = cqiVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && jii.class == obj.getClass()) {
            jii jiiVar = (jii) obj;
            if (xli.a(this.a, jiiVar.a) && xli.a(this.b, jiiVar.b) && xli.a(this.c, jiiVar.c) && xli.a(this.d, jiiVar.d) && xli.a(this.e, jiiVar.e) && xli.a(this.f, jiiVar.f) && xli.a(this.h, jiiVar.h)) {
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
        StringBuilder o = loa.o("AppParcelable{title='", this.b, "', developerName='", this.d, "', formattedPrice='");
        o.append(this.e);
        o.append("', starRating=");
        o.append(this.f);
        o.append(", wearDetails=");
        dd8.r(o, valueOf, ", deepLinkUri='", this.a, "', icon=");
        return c50.k(o, valueOf2, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 1, this.a);
        o8i.l(parcel, 2, this.b);
        o8i.k(parcel, 3, this.c, i);
        o8i.l(parcel, 4, this.d);
        o8i.l(parcel, 5, this.e);
        o8i.e(parcel, 6, this.f);
        o8i.k(parcel, 7, this.h, i);
        o8i.s(parcel, r);
    }
}
