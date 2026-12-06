package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class eif extends c4 {
    public static final Parcelable.Creator<eif> CREATOR = new fdf((byte) 14);
    public final String a;
    public final String b;
    public final bze c;
    public final String d;
    public final String e;
    public final Float f;
    public final zpf h;

    public eif(String str, String str2, bze bzeVar, String str3, String str4, Float f, zpf zpfVar) {
        this.a = str;
        this.b = str2;
        this.c = bzeVar;
        this.d = str3;
        this.e = str4;
        this.f = f;
        this.h = zpfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && eif.class == obj.getClass()) {
            eif eifVar = (eif) obj;
            if (lhf.a(this.a, eifVar.a) && lhf.a(this.b, eifVar.b) && lhf.a(this.c, eifVar.c) && lhf.a(this.d, eifVar.d) && lhf.a(this.e, eifVar.e) && lhf.a(this.f, eifVar.f) && lhf.a(this.h, eifVar.h)) {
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
        StringBuilder l = pvb.l("AppParcelable{title='", this.b, "', developerName='", this.d, "', formattedPrice='");
        l.append(this.e);
        l.append("', starRating=");
        l.append(this.f);
        l.append(", wearDetails=");
        ez6.u(l, valueOf, ", deepLinkUri='", this.a, "', icon=");
        return f10.k(l, valueOf2, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 1, this.a);
        u6f.l(parcel, 2, this.b);
        u6f.k(parcel, 3, this.c, i);
        u6f.l(parcel, 4, this.d);
        u6f.l(parcel, 5, this.e);
        u6f.e(parcel, 6, this.f);
        u6f.k(parcel, 7, this.h, i);
        u6f.s(parcel, r);
    }
}
