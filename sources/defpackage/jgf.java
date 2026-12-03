package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class jgf extends c4 {
    public static final Parcelable.Creator<jgf> CREATOR = new kbf((byte) 14);
    public final String a;
    public final String b;
    public final gxe c;
    public final String d;
    public final String e;
    public final Float f;
    public final eof h;

    public jgf(String str, String str2, gxe gxeVar, String str3, String str4, Float f, eof eofVar) {
        this.a = str;
        this.b = str2;
        this.c = gxeVar;
        this.d = str3;
        this.e = str4;
        this.f = f;
        this.h = eofVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && jgf.class == obj.getClass()) {
            jgf jgfVar = (jgf) obj;
            if (mff.a(this.a, jgfVar.a) && mff.a(this.b, jgfVar.b) && mff.a(this.c, jgfVar.c) && mff.a(this.d, jgfVar.d) && mff.a(this.e, jgfVar.e) && mff.a(this.f, jgfVar.f) && mff.a(this.h, jgfVar.h)) {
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
        StringBuilder l = ttb.l("AppParcelable{title='", this.b, "', developerName='", this.d, "', formattedPrice='");
        l.append(this.e);
        l.append("', starRating=");
        l.append(this.f);
        l.append(", wearDetails=");
        my6.u(l, valueOf, ", deepLinkUri='", this.a, "', icon=");
        return z00.k(l, valueOf2, "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 1, this.a);
        v4f.l(parcel, 2, this.b);
        v4f.k(parcel, 3, this.c, i);
        v4f.l(parcel, 4, this.d);
        v4f.l(parcel, 5, this.e);
        v4f.e(parcel, 6, this.f);
        v4f.k(parcel, 7, this.h, i);
        v4f.s(parcel, r);
    }
}
