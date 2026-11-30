package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class agd extends c4 {
    public static final Parcelable.Creator<agd> CREATOR = new bed((byte) 18);
    public final String a;

    public agd(String str) {
        r0f.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof agd)) {
            return false;
        }
        return this.a.equals(((agd) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 1, this.a);
        u2f.s(parcel, r);
    }
}
