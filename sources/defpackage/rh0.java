package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class rh0 extends c4 {
    public static final Parcelable.Creator<rh0> CREATOR = new kbd((byte) 22);
    public final boolean a;

    public rh0(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof rh0) || this.a != ((rh0) obj).a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        x3f.s(parcel, r);
    }
}
