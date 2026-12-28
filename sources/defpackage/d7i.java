package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class d7i extends c4 {
    public static final Parcelable.Creator<d7i> CREATOR = new d2i((byte) 14);
    public final String a;
    public final String b;
    public final aoh c;
    public final String d;
    public final String e;
    public final Float f;
    public final xei h;

    public d7i(String str, String str2, aoh aohVar, String str3, String str4, Float f, xei xeiVar) {
        this.a = str;
        this.b = str2;
        this.c = aohVar;
        this.d = str3;
        this.e = str4;
        this.f = f;
        this.h = xeiVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d7i.class == obj.getClass()) {
            d7i d7iVar = (d7i) obj;
            if (a9i.a(this.a, d7iVar.a) && a9i.a(this.b, d7iVar.b) && a9i.a(this.c, d7iVar.c) && a9i.a(this.d, d7iVar.d) && a9i.a(this.e, d7iVar.e) && a9i.a(this.f, d7iVar.f) && a9i.a(this.h, d7iVar.h)) {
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
        StringBuilder n = emb.n("AppParcelable{title='", this.b, "', developerName='", this.d, "', formattedPrice='");
        n.append(this.e);
        n.append("', starRating=");
        n.append(this.f);
        n.append(", wearDetails=");
        ss6.x(n, valueOf, ", deepLinkUri='", this.a, "', icon=");
        return h50.k(n, valueOf2, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 1, this.a);
        wwh.l(parcel, 2, this.b);
        wwh.k(parcel, 3, this.c, i);
        wwh.l(parcel, 4, this.d);
        wwh.l(parcel, 5, this.e);
        wwh.e(parcel, 6, this.f);
        wwh.k(parcel, 7, this.h, i);
        wwh.s(parcel, r);
    }
}
