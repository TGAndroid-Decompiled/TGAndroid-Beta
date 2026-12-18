package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class cvf extends c4 {
    public static final Parcelable.Creator<cvf> CREATOR = new cqf((byte) 14);
    public final String a;
    public final String b;
    public final acf c;
    public final String d;
    public final String e;
    public final Float f;
    public final x2g h;

    public cvf(String str, String str2, acf acfVar, String str3, String str4, Float f, x2g x2gVar) {
        this.a = str;
        this.b = str2;
        this.c = acfVar;
        this.d = str3;
        this.e = str4;
        this.f = f;
        this.h = x2gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && cvf.class == obj.getClass()) {
            cvf cvfVar = (cvf) obj;
            if (ewf.a(this.a, cvfVar.a) && ewf.a(this.b, cvfVar.b) && ewf.a(this.c, cvfVar.c) && ewf.a(this.d, cvfVar.d) && ewf.a(this.e, cvfVar.e) && ewf.a(this.f, cvfVar.f) && ewf.a(this.h, cvfVar.h)) {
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
        StringBuilder j = cyb.j("AppParcelable{title='", this.b, "', developerName='", this.d, "', formattedPrice='");
        j.append(this.e);
        j.append("', starRating=");
        j.append(this.f);
        j.append(", wearDetails=");
        ny6.v(j, valueOf, ", deepLinkUri='", this.a, "', icon=");
        return y40.k(j, valueOf2, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 1, this.a);
        hkf.l(parcel, 2, this.b);
        hkf.k(parcel, 3, this.c, i);
        hkf.l(parcel, 4, this.d);
        hkf.l(parcel, 5, this.e);
        hkf.e(parcel, 6, this.f);
        hkf.k(parcel, 7, this.h, i);
        hkf.s(parcel, r);
    }
}
