package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class god extends c4 {
    public static final Parcelable.Creator<god> CREATOR = new ind((byte) 7);
    public final String a;

    public god(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof god)) {
            return false;
        }
        return m4f.a(this.a, ((god) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 1, this.a);
        r7f.s(parcel, r);
    }
}
