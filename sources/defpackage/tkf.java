package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class tkf extends c4 {
    public static final Parcelable.Creator<tkf> CREATOR = new uff((byte) 14);
    public final String a;
    public final String b;
    public final r1f c;
    public final String d;
    public final String e;
    public final Float f;
    public final psf h;

    public tkf(String str, String str2, r1f r1fVar, String str3, String str4, Float f, psf psfVar) {
        this.a = str;
        this.b = str2;
        this.c = r1fVar;
        this.d = str3;
        this.e = str4;
        this.f = f;
        this.h = psfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && tkf.class == obj.getClass()) {
            tkf tkfVar = (tkf) obj;
            if (ekf.a(this.a, tkfVar.a) && ekf.a(this.b, tkfVar.b) && ekf.a(this.c, tkfVar.c) && ekf.a(this.d, tkfVar.d) && ekf.a(this.e, tkfVar.e) && ekf.a(this.f, tkfVar.f) && ekf.a(this.h, tkfVar.h)) {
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
        StringBuilder l = l4c.l("AppParcelable{title='", this.b, "', developerName='", this.d, "', formattedPrice='");
        l.append(this.e);
        l.append("', starRating=");
        l.append(this.f);
        l.append(", wearDetails=");
        e37.u(l, valueOf, ", deepLinkUri='", this.a, "', icon=");
        return o40.l(l, valueOf2, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 1, this.a);
        o9f.l(parcel, 2, this.b);
        o9f.k(parcel, 3, this.c, i);
        o9f.l(parcel, 4, this.d);
        o9f.l(parcel, 5, this.e);
        o9f.e(parcel, 6, this.f);
        o9f.k(parcel, 7, this.h, i);
        o9f.s(parcel, r);
    }
}
