package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class rkf extends c4 {
    public static final Parcelable.Creator<rkf> CREATOR = new sff((byte) 14);
    public final String a;
    public final String b;
    public final p1f c;
    public final String d;
    public final String e;
    public final Float f;
    public final nsf h;

    public rkf(String str, String str2, p1f p1fVar, String str3, String str4, Float f, nsf nsfVar) {
        this.a = str;
        this.b = str2;
        this.c = p1fVar;
        this.d = str3;
        this.e = str4;
        this.f = f;
        this.h = nsfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && rkf.class == obj.getClass()) {
            rkf rkfVar = (rkf) obj;
            if (ckf.a(this.a, rkfVar.a) && ckf.a(this.b, rkfVar.b) && ckf.a(this.c, rkfVar.c) && ckf.a(this.d, rkfVar.d) && ckf.a(this.e, rkfVar.e) && ckf.a(this.f, rkfVar.f) && ckf.a(this.h, rkfVar.h)) {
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
        StringBuilder l = j4c.l("AppParcelable{title='", this.b, "', developerName='", this.d, "', formattedPrice='");
        l.append(this.e);
        l.append("', starRating=");
        l.append(this.f);
        l.append(", wearDetails=");
        d37.u(l, valueOf, ", deepLinkUri='", this.a, "', icon=");
        return o40.l(l, valueOf2, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 1, this.a);
        m9f.l(parcel, 2, this.b);
        m9f.k(parcel, 3, this.c, i);
        m9f.l(parcel, 4, this.d);
        m9f.l(parcel, 5, this.e);
        m9f.e(parcel, 6, this.f);
        m9f.k(parcel, 7, this.h, i);
        m9f.s(parcel, r);
    }
}
