package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class vkf extends c4 {
    public static final Parcelable.Creator<vkf> CREATOR = new wff((byte) 14);
    public final String a;
    public final String b;
    public final t1f c;
    public final String d;
    public final String e;
    public final Float f;
    public final rsf h;

    public vkf(String str, String str2, t1f t1fVar, String str3, String str4, Float f, rsf rsfVar) {
        this.a = str;
        this.b = str2;
        this.c = t1fVar;
        this.d = str3;
        this.e = str4;
        this.f = f;
        this.h = rsfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && vkf.class == obj.getClass()) {
            vkf vkfVar = (vkf) obj;
            if (gkf.a(this.a, vkfVar.a) && gkf.a(this.b, vkfVar.b) && gkf.a(this.c, vkfVar.c) && gkf.a(this.d, vkfVar.d) && gkf.a(this.e, vkfVar.e) && gkf.a(this.f, vkfVar.f) && gkf.a(this.h, vkfVar.h)) {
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
        StringBuilder l = n4c.l("AppParcelable{title='", this.b, "', developerName='", this.d, "', formattedPrice='");
        l.append(this.e);
        l.append("', starRating=");
        l.append(this.f);
        l.append(", wearDetails=");
        g37.u(l, valueOf, ", deepLinkUri='", this.a, "', icon=");
        return o40.l(l, valueOf2, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 1, this.a);
        q9f.l(parcel, 2, this.b);
        q9f.k(parcel, 3, this.c, i);
        q9f.l(parcel, 4, this.d);
        q9f.l(parcel, 5, this.e);
        q9f.e(parcel, 6, this.f);
        q9f.k(parcel, 7, this.h, i);
        q9f.s(parcel, r);
    }
}
