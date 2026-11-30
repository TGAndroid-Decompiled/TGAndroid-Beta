package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class te6 extends c4 implements sg9 {
    public static final Parcelable.Creator<te6> CREATOR = new jcd((byte) 3);
    public final Status a;
    public final ue6 b;

    public te6(Status status, ue6 ue6Var) {
        this.a = status;
        this.b = ue6Var;
    }

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.k(parcel, 1, this.a, i);
        a1f.k(parcel, 2, this.b, i);
        a1f.s(parcel, r);
    }
}
