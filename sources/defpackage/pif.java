package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class pif extends c4 {
    public static final Parcelable.Creator<pif> CREATOR = new qdf((byte) 14);
    public final String a;
    public final String b;
    public final mze c;
    public final String d;
    public final String e;
    public final Float f;
    public final kqf h;

    public pif(String str, String str2, mze mzeVar, String str3, String str4, Float f, kqf kqfVar) {
        this.a = str;
        this.b = str2;
        this.c = mzeVar;
        this.d = str3;
        this.e = str4;
        this.f = f;
        this.h = kqfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && pif.class == obj.getClass()) {
            pif pifVar = (pif) obj;
            if (yhf.a(this.a, pifVar.a) && yhf.a(this.b, pifVar.b) && yhf.a(this.c, pifVar.c) && yhf.a(this.d, pifVar.d) && yhf.a(this.e, pifVar.e) && yhf.a(this.f, pifVar.f) && yhf.a(this.h, pifVar.h)) {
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
        StringBuilder l = gwb.l("AppParcelable{title='", this.b, "', developerName='", this.d, "', formattedPrice='");
        l.append(this.e);
        l.append("', starRating=");
        l.append(this.f);
        l.append(", wearDetails=");
        xz6.u(l, valueOf, ", deepLinkUri='", this.a, "', icon=");
        return j10.k(l, valueOf2, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.l(parcel, 1, this.a);
        i7f.l(parcel, 2, this.b);
        i7f.k(parcel, 3, this.c, i);
        i7f.l(parcel, 4, this.d);
        i7f.l(parcel, 5, this.e);
        i7f.e(parcel, 6, this.f);
        i7f.k(parcel, 7, this.h, i);
        i7f.s(parcel, r);
    }
}
