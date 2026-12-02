package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class kgf extends c4 {
    public static final Parcelable.Creator<kgf> CREATOR = new lbf((byte) 14);
    public final String a;
    public final String b;
    public final hxe c;
    public final String d;
    public final String e;
    public final Float f;
    public final fof h;

    public kgf(String str, String str2, hxe hxeVar, String str3, String str4, Float f, fof fofVar) {
        this.a = str;
        this.b = str2;
        this.c = hxeVar;
        this.d = str3;
        this.e = str4;
        this.f = f;
        this.h = fofVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && kgf.class == obj.getClass()) {
            kgf kgfVar = (kgf) obj;
            if (nff.a(this.a, kgfVar.a) && nff.a(this.b, kgfVar.b) && nff.a(this.c, kgfVar.c) && nff.a(this.d, kgfVar.d) && nff.a(this.e, kgfVar.e) && nff.a(this.f, kgfVar.f) && nff.a(this.h, kgfVar.h)) {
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
        StringBuilder l = utb.l("AppParcelable{title='", this.b, "', developerName='", this.d, "', formattedPrice='");
        l.append(this.e);
        l.append("', starRating=");
        l.append(this.f);
        l.append(", wearDetails=");
        ny6.u(l, valueOf, ", deepLinkUri='", this.a, "', icon=");
        return z00.k(l, valueOf2, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 1, this.a);
        w4f.l(parcel, 2, this.b);
        w4f.k(parcel, 3, this.c, i);
        w4f.l(parcel, 4, this.d);
        w4f.l(parcel, 5, this.e);
        w4f.e(parcel, 6, this.f);
        w4f.k(parcel, 7, this.h, i);
        w4f.s(parcel, r);
    }
}
