package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class pcf extends c4 {
    public static final Parcelable.Creator<pcf> CREATOR = new q7f((byte) 14);
    public final String a;
    public final String b;
    public final nte c;
    public final String d;
    public final String e;
    public final Float f;
    public final kkf h;

    public pcf(String str, String str2, nte nteVar, String str3, String str4, Float f, kkf kkfVar) {
        this.a = str;
        this.b = str2;
        this.c = nteVar;
        this.d = str3;
        this.e = str4;
        this.f = f;
        this.h = kkfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && pcf.class == obj.getClass()) {
            pcf pcfVar = (pcf) obj;
            if (ibf.a(this.a, pcfVar.a) && ibf.a(this.b, pcfVar.b) && ibf.a(this.c, pcfVar.c) && ibf.a(this.d, pcfVar.d) && ibf.a(this.e, pcfVar.e) && ibf.a(this.f, pcfVar.f) && ibf.a(this.h, pcfVar.h)) {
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
        StringBuilder l = mqb.l("AppParcelable{title='", this.b, "', developerName='", this.d, "', formattedPrice='");
        l.append(this.e);
        l.append("', starRating=");
        l.append(this.f);
        l.append(", wearDetails=");
        uv6.u(l, valueOf, ", deepLinkUri='", this.a, "', icon=");
        return b00.k(l, valueOf2, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 1, this.a);
        a1f.l(parcel, 2, this.b);
        a1f.k(parcel, 3, this.c, i);
        a1f.l(parcel, 4, this.d);
        a1f.l(parcel, 5, this.e);
        a1f.e(parcel, 6, this.f);
        a1f.k(parcel, 7, this.h, i);
        a1f.s(parcel, r);
    }
}
