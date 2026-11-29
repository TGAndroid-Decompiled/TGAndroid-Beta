package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class bed extends c4 {
    public static final Parcelable.Creator<bed> CREATOR = new vcd((byte) 14);
    public final boolean a;

    public bed(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bed) || this.a != ((bed) obj).a) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        m1f.s(parcel, r);
    }
}
