package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class dof extends c4 {
    public static final Parcelable.Creator<dof> CREATOR = new ejf((byte) 14);
    public final String a;
    public final String b;
    public final b5f c;
    public final String d;
    public final String e;
    public final Float f;
    public final zvf h;

    public dof(String str, String str2, b5f b5fVar, String str3, String str4, Float f, zvf zvfVar) {
        this.a = str;
        this.b = str2;
        this.c = b5fVar;
        this.d = str3;
        this.e = str4;
        this.f = f;
        this.h = zvfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && dof.class == obj.getClass()) {
            dof dofVar = (dof) obj;
            if (knf.a(this.a, dofVar.a) && knf.a(this.b, dofVar.b) && knf.a(this.c, dofVar.c) && knf.a(this.d, dofVar.d) && knf.a(this.e, dofVar.e) && knf.a(this.f, dofVar.f) && knf.a(this.h, dofVar.h)) {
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
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 1, this.a);
        ucf.l(parcel, 2, this.b);
        ucf.k(parcel, 3, this.c, i);
        ucf.l(parcel, 4, this.d);
        ucf.l(parcel, 5, this.e);
        ucf.e(parcel, 6, this.f);
        ucf.k(parcel, 7, this.h, i);
        ucf.s(parcel, r);
    }
}
