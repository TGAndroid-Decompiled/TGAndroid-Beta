package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class vkd extends c4 {
    public static final Parcelable.Creator<vkd> CREATOR = new fpd((byte) 16);
    public final String a;

    public vkd(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vkd)) {
            return false;
        }
        return ef1.d(this.a, ((vkd) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 2, this.a);
        o9f.s(parcel, r);
    }
}
