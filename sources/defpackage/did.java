package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class did extends c4 {
    public static final Parcelable.Creator<did> CREATOR = new lhd((byte) 6);
    public final ohd a;
    public final ohd b;

    public did(ohd ohdVar, ohd ohdVar2) {
        this.a = ohdVar;
        this.b = ohdVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof did)) {
            return false;
        }
        did didVar = (did) obj;
        if (re1.d(this.a, didVar.a) && re1.d(this.b, didVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.k(parcel, 2, this.a, i);
        m1f.k(parcel, 3, this.b, i);
        m1f.s(parcel, r);
    }
}
