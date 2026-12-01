package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class mfd extends c4 {
    public static final Parcelable.Creator<mfd> CREATOR = new vjd((byte) 16);
    public final String a;

    public mfd(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mfd)) {
            return false;
        }
        return ee1.d(this.a, ((mfd) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 2, this.a);
        y3f.s(parcel, r);
    }
}
