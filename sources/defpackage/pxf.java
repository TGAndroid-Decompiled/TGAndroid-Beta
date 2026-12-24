package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class pxf extends c4 {
    public static final Parcelable.Creator<pxf> CREATOR = new psf((byte) 14);
    public final String a;
    public final String b;
    public final nef c;
    public final String d;
    public final String e;
    public final Float f;
    public final j5g h;

    public pxf(String str, String str2, nef nefVar, String str3, String str4, Float f, j5g j5gVar) {
        this.a = str;
        this.b = str2;
        this.c = nefVar;
        this.d = str3;
        this.e = str4;
        this.f = f;
        this.h = j5gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && pxf.class == obj.getClass()) {
            pxf pxfVar = (pxf) obj;
            if (ryf.a(this.a, pxfVar.a) && ryf.a(this.b, pxfVar.b) && ryf.a(this.c, pxfVar.c) && ryf.a(this.d, pxfVar.d) && ryf.a(this.e, pxfVar.e) && ryf.a(this.f, pxfVar.f) && ryf.a(this.h, pxfVar.h)) {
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
        StringBuilder l = xyb.l("AppParcelable{title='", this.b, "', developerName='", this.d, "', formattedPrice='");
        l.append(this.e);
        l.append("', starRating=");
        l.append(this.f);
        l.append(", wearDetails=");
        yz6.v(l, valueOf, ", deepLinkUri='", this.a, "', icon=");
        return y50.k(l, valueOf2, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 1, this.a);
        umf.l(parcel, 2, this.b);
        umf.k(parcel, 3, this.c, i);
        umf.l(parcel, 4, this.d);
        umf.l(parcel, 5, this.e);
        umf.e(parcel, 6, this.f);
        umf.k(parcel, 7, this.h, i);
        umf.s(parcel, r);
    }
}
