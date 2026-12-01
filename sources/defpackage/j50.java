package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class j50 extends c4 {
    public static final Parcelable.Creator<j50> CREATOR = new wzd((byte) 13);
    public final boolean a;

    public j50(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j50) || this.a != ((j50) obj).a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        u3f.s(parcel, r);
    }
}
