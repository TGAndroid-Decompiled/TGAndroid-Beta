package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class jkc extends c4 {
    public static final Parcelable.Creator<jkc> CREATOR = new ind((byte) 20);
    public final boolean a;

    public jkc(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof jkc) || this.a != ((jkc) obj).a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        r7f.s(parcel, r);
    }
}
