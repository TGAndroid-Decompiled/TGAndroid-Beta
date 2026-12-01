package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class jff extends c4 {
    public static final Parcelable.Creator<jff> CREATOR = new kaf((byte) 14);
    public final String a;
    public final String b;
    public final iwe c;
    public final String d;
    public final String e;
    public final Float f;
    public final enf h;

    public jff(String str, String str2, iwe iweVar, String str3, String str4, Float f, enf enfVar) {
        this.a = str;
        this.b = str2;
        this.c = iweVar;
        this.d = str3;
        this.e = str4;
        this.f = f;
        this.h = enfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && jff.class == obj.getClass()) {
            jff jffVar = (jff) obj;
            if (mef.a(this.a, jffVar.a) && mef.a(this.b, jffVar.b) && mef.a(this.c, jffVar.c) && mef.a(this.d, jffVar.d) && mef.a(this.e, jffVar.e) && mef.a(this.f, jffVar.f) && mef.a(this.h, jffVar.h)) {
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
        StringBuilder m = nsb.m("AppParcelable{title='", this.b, "', developerName='", this.d, "', formattedPrice='");
        m.append(this.e);
        m.append("', starRating=");
        m.append(this.f);
        m.append(", wearDetails=");
        sw6.v(m, valueOf, ", deepLinkUri='", this.a, "', icon=");
        return m00.k(m, valueOf2, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 1, this.a);
        x3f.l(parcel, 2, this.b);
        x3f.k(parcel, 3, this.c, i);
        x3f.l(parcel, 4, this.d);
        x3f.l(parcel, 5, this.e);
        x3f.e(parcel, 6, this.f);
        x3f.k(parcel, 7, this.h, i);
        x3f.s(parcel, r);
    }
}
