package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class jld extends c4 {
    public static final Parcelable.Creator<jld> CREATOR = new dkd((byte) 14);
    public final boolean a;

    public jld(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof jld) || this.a != ((jld) obj).a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        c9f.s(parcel, r);
    }
}
