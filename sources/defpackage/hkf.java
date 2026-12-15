package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class hkf extends c4 {
    public static final Parcelable.Creator<hkf> CREATOR = new iff((byte) 14);
    public final String a;
    public final String b;
    public final f1f c;
    public final String d;
    public final String e;
    public final Float f;
    public final dsf h;

    public hkf(String str, String str2, f1f f1fVar, String str3, String str4, Float f, dsf dsfVar) {
        this.a = str;
        this.b = str2;
        this.c = f1fVar;
        this.d = str3;
        this.e = str4;
        this.f = f;
        this.h = dsfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && hkf.class == obj.getClass()) {
            hkf hkfVar = (hkf) obj;
            if (sjf.a(this.a, hkfVar.a) && sjf.a(this.b, hkfVar.b) && sjf.a(this.c, hkfVar.c) && sjf.a(this.d, hkfVar.d) && sjf.a(this.e, hkfVar.e) && sjf.a(this.f, hkfVar.f) && sjf.a(this.h, hkfVar.h)) {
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
        StringBuilder l = c4c.l("AppParcelable{title='", this.b, "', developerName='", this.d, "', formattedPrice='");
        l.append(this.e);
        l.append("', starRating=");
        l.append(this.f);
        l.append(", wearDetails=");
        a37.u(l, valueOf, ", deepLinkUri='", this.a, "', icon=");
        return o40.l(l, valueOf2, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 1, this.a);
        c9f.l(parcel, 2, this.b);
        c9f.k(parcel, 3, this.c, i);
        c9f.l(parcel, 4, this.d);
        c9f.l(parcel, 5, this.e);
        c9f.e(parcel, 6, this.f);
        c9f.k(parcel, 7, this.h, i);
        c9f.s(parcel, r);
    }
}
