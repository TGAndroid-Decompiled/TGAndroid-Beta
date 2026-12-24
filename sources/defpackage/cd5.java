package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class cd5 extends c4 {
    public static final Parcelable.Creator<cd5> CREATOR = new sxd((byte) 16);
    public final boolean a;

    public cd5(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cd5) || this.a != ((cd5) obj).a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        umf.s(parcel, r);
    }
}
