package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class kkg extends e4 {
    public static final Parcelable.Creator<kkg> CREATOR = new pig((byte) 18);
    public final String a;

    public kkg(String str) {
        z6i.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kkg)) {
            return false;
        }
        return this.a.equals(((kkg) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 1, this.a);
        o8i.s(parcel, r);
    }
}
