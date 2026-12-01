package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class gff extends c4 {
    public static final Parcelable.Creator<gff> CREATOR = new haf((byte) 14);
    public final String a;
    public final String b;
    public final fwe c;
    public final String d;
    public final String e;
    public final Float f;
    public final bnf h;

    public gff(String str, String str2, fwe fweVar, String str3, String str4, Float f, bnf bnfVar) {
        this.a = str;
        this.b = str2;
        this.c = fweVar;
        this.d = str3;
        this.e = str4;
        this.f = f;
        this.h = bnfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && gff.class == obj.getClass()) {
            gff gffVar = (gff) obj;
            if (jef.a(this.a, gffVar.a) && jef.a(this.b, gffVar.b) && jef.a(this.c, gffVar.c) && jef.a(this.d, gffVar.d) && jef.a(this.e, gffVar.e) && jef.a(this.f, gffVar.f) && jef.a(this.h, gffVar.h)) {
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
        StringBuilder m = ksb.m("AppParcelable{title='", this.b, "', developerName='", this.d, "', formattedPrice='");
        m.append(this.e);
        m.append("', starRating=");
        m.append(this.f);
        m.append(", wearDetails=");
        rw6.v(m, valueOf, ", deepLinkUri='", this.a, "', icon=");
        return m00.k(m, valueOf2, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.l(parcel, 1, this.a);
        u3f.l(parcel, 2, this.b);
        u3f.k(parcel, 3, this.c, i);
        u3f.l(parcel, 4, this.d);
        u3f.l(parcel, 5, this.e);
        u3f.e(parcel, 6, this.f);
        u3f.k(parcel, 7, this.h, i);
        u3f.s(parcel, r);
    }
}
