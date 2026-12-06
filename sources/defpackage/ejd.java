package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ejd extends c4 {
    public static final Parcelable.Creator<ejd> CREATOR = new yhd((byte) 14);
    public final boolean a;

    public ejd(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ejd) || this.a != ((ejd) obj).a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        u6f.s(parcel, r);
    }
}
