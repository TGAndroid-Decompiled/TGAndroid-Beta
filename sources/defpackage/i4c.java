package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class i4c extends c4 {
    public static final Parcelable.Creator<i4c> CREATOR = new dpd((byte) 9);
    public final g4c a;
    public final String b;

    static {
        new i4c("supported", null);
        new i4c("not-supported", null);
    }

    public i4c(String str, String str2) {
        j7f.h(str);
        try {
            this.a = g4c.a(str);
            this.b = str2;
        } catch (h4c e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i4c)) {
            return false;
        }
        i4c i4cVar = (i4c) obj;
        if (!igf.a(this.a, i4cVar.a) || !igf.a(this.b, i4cVar.b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 2, this.a.a);
        m9f.l(parcel, 3, this.b);
        m9f.s(parcel, r);
    }
}
