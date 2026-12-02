package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class uhc extends c4 {
    public static final Parcelable.Creator<uhc> CREATOR = new vkd((byte) 20);
    public final boolean a;

    public uhc(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof uhc) || this.a != ((uhc) obj).a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        w4f.s(parcel, r);
    }
}
