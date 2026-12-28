package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class qcg extends c4 {
    public static final Parcelable.Creator<qcg> CREATOR = new sbg((byte) 7);
    public final String a;

    public qcg(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof qcg)) {
            return false;
        }
        return tth.a(this.a, ((qcg) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 1, this.a);
        wwh.s(parcel, r);
    }
}
