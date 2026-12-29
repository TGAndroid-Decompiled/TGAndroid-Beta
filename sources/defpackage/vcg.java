package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class vcg extends c4 {
    public static final Parcelable.Creator<vcg> CREATOR = new zag((byte) 18);
    public final String a;

    public vcg(String str) {
        ryh.h(str);
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vcg)) {
            return false;
        }
        return this.a.equals(((vcg) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 1, this.a);
        n0i.s(parcel, r);
    }
}
