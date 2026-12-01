package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class skd extends c4 {
    public static final Parcelable.Creator<skd> CREATOR = new ujd((byte) 7);
    public final String a;

    public skd(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof skd)) {
            return false;
        }
        return r0f.a(this.a, ((skd) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 1, this.a);
        x3f.s(parcel, r);
    }
}
