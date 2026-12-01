package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class kff extends c4 {
    public static final Parcelable.Creator<kff> CREATOR = new laf((byte) 14);
    public final String a;
    public final String b;
    public final jwe c;
    public final String d;
    public final String e;
    public final Float f;
    public final fnf h;

    public kff(String str, String str2, jwe jweVar, String str3, String str4, Float f, fnf fnfVar) {
        this.a = str;
        this.b = str2;
        this.c = jweVar;
        this.d = str3;
        this.e = str4;
        this.f = f;
        this.h = fnfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && kff.class == obj.getClass()) {
            kff kffVar = (kff) obj;
            if (nef.a(this.a, kffVar.a) && nef.a(this.b, kffVar.b) && nef.a(this.c, kffVar.c) && nef.a(this.d, kffVar.d) && nef.a(this.e, kffVar.e) && nef.a(this.f, kffVar.f) && nef.a(this.h, kffVar.h)) {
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
        StringBuilder m = psb.m("AppParcelable{title='", this.b, "', developerName='", this.d, "', formattedPrice='");
        m.append(this.e);
        m.append("', starRating=");
        m.append(this.f);
        m.append(", wearDetails=");
        rw6.v(m, valueOf, ", deepLinkUri='", this.a, "', icon=");
        return m00.k(m, valueOf2, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 1, this.a);
        y3f.l(parcel, 2, this.b);
        y3f.k(parcel, 3, this.c, i);
        y3f.l(parcel, 4, this.d);
        y3f.l(parcel, 5, this.e);
        y3f.e(parcel, 6, this.f);
        y3f.k(parcel, 7, this.h, i);
        y3f.s(parcel, r);
    }
}
