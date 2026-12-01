package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class vfd extends c4 {
    public static final Parcelable.Creator<vfd> CREATOR = new bfd((byte) 11);
    public final long a;

    public vfd(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vfd) || this.a != ((vfd) obj).a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 1, 8);
        parcel.writeLong(this.a);
        u3f.s(parcel, r);
    }
}
