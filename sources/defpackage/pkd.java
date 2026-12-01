package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class pkd extends c4 {
    public static final Parcelable.Creator<pkd> CREATOR = new rjd((byte) 7);
    public final String a;

    public pkd(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pkd)) {
            return false;
        }
        return o0f.a(this.a, ((pkd) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.l(parcel, 1, this.a);
        u3f.s(parcel, r);
    }
}
