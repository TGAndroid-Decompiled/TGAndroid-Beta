package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class tkd extends c4 {
    public static final Parcelable.Creator<tkd> CREATOR = new vjd((byte) 7);
    public final String a;

    public tkd(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof tkd)) {
            return false;
        }
        return s0f.a(this.a, ((tkd) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 1, this.a);
        y3f.s(parcel, r);
    }
}
