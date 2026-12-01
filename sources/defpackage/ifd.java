package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ifd extends c4 {
    public static final Parcelable.Creator<ifd> CREATOR = new rjd((byte) 16);
    public final String a;

    public ifd(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ifd)) {
            return false;
        }
        return ee1.d(this.a, ((ifd) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.l(parcel, 2, this.a);
        u3f.s(parcel, r);
    }
}
