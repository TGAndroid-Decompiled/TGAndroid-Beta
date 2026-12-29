package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class fbg extends c4 {
    public static final Parcelable.Creator<fbg> CREATOR = new mfg((byte) 16);
    public final String a;

    public fbg(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fbg)) {
            return false;
        }
        return hf1.d(this.a, ((fbg) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 2, this.a);
        n0i.s(parcel, r);
    }
}
