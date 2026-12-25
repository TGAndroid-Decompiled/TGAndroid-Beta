package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class eyd extends c4 {
    public static final Parcelable.Creator<eyd> CREATOR = new jwd((byte) 18);
    public final String a;

    public eyd(String str) {
        rjf.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof eyd)) {
            return false;
        }
        return this.a.equals(((eyd) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 1, this.a);
        nlf.s(parcel, r);
    }
}
