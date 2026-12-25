package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class pwd extends c4 {
    public static final Parcelable.Creator<pwd> CREATOR = new u0e((byte) 16);
    public final String a;

    public pwd(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof pwd)) {
            return false;
        }
        return tg1.d(this.a, ((pwd) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 2, this.a);
        nlf.s(parcel, r);
    }
}
