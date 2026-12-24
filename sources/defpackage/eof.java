package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class eof extends c4 {
    public static final Parcelable.Creator<eof> CREATOR = new fjf((byte) 14);
    public final String a;
    public final String b;
    public final c5f c;
    public final String d;
    public final String e;
    public final Float f;
    public final zvf h;

    public eof(String str, String str2, c5f c5fVar, String str3, String str4, Float f, zvf zvfVar) {
        this.a = str;
        this.b = str2;
        this.c = c5fVar;
        this.d = str3;
        this.e = str4;
        this.f = f;
        this.h = zvfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && eof.class == obj.getClass()) {
            eof eofVar = (eof) obj;
            if (lnf.a(this.a, eofVar.a) && lnf.a(this.b, eofVar.b) && lnf.a(this.c, eofVar.c) && lnf.a(this.d, eofVar.d) && lnf.a(this.e, eofVar.e) && lnf.a(this.f, eofVar.f) && lnf.a(this.h, eofVar.h)) {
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
        StringBuilder l = m0c.l("AppParcelable{title='", this.b, "', developerName='", this.d, "', formattedPrice='");
        l.append(this.e);
        l.append("', starRating=");
        l.append(this.f);
        l.append(", wearDetails=");
        j47.u(l, valueOf, ", deepLinkUri='", this.a, "', icon=");
        return o40.l(l, valueOf2, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = vcf.r(parcel, 20293);
        vcf.l(parcel, 1, this.a);
        vcf.l(parcel, 2, this.b);
        vcf.k(parcel, 3, this.c, i);
        vcf.l(parcel, 4, this.d);
        vcf.l(parcel, 5, this.e);
        vcf.e(parcel, 6, this.f);
        vcf.k(parcel, 7, this.h, i);
        vcf.s(parcel, r);
    }
}
