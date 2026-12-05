package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class rjd extends c4 {
    public static final Parcelable.Creator<rjd> CREATOR = new shd((byte) 18);
    public final String a;

    public rjd(String str) {
        n4f.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof rjd)) {
            return false;
        }
        return this.a.equals(((rjd) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 1, this.a);
        q6f.s(parcel, r);
    }
}
