package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ahd extends c4 {
    public static final Parcelable.Creator<ahd> CREATOR = new bfd((byte) 18);
    public final String a;

    public ahd(String str) {
        t1f.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ahd)) {
            return false;
        }
        return this.a.equals(((ahd) obj).a);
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
