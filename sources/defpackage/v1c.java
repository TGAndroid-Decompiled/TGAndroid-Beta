package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class v1c extends c4 {
    public static final Parcelable.Creator<v1c> CREATOR = new pmd((byte) 9);
    public final t1c a;
    public final String b;

    static {
        new v1c("supported", null);
        new v1c("not-supported", null);
    }

    public v1c(String str, String str2) {
        r4f.h(str);
        try {
            this.a = t1c.a(str);
            this.b = str2;
        } catch (u1c e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof v1c)) {
            return false;
        }
        v1c v1cVar = (v1c) obj;
        if (!rdf.a(this.a, v1cVar.a) || !rdf.a(this.b, v1cVar.b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 2, this.a.a);
        u6f.l(parcel, 3, this.b);
        u6f.s(parcel, r);
    }
}
