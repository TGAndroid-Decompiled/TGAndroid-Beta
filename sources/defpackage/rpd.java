package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class rpd extends c4 {
    public static final Parcelable.Creator<rpd> CREATOR = new tod((byte) 7);
    public final String a;

    public rpd(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof rpd)) {
            return false;
        }
        return x5f.a(this.a, ((rpd) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 1, this.a);
        c9f.s(parcel, r);
    }
}
