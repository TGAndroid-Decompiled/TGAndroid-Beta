package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class rh6 extends c4 implements tj9 {
    public static final Parcelable.Creator<rh6> CREATOR = new dgd((byte) 3);
    public final Status a;
    public final sh6 b;

    public rh6(Status status, sh6 sh6Var) {
        this.a = status;
        this.b = sh6Var;
    }

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.k(parcel, 1, this.a, i);
        v4f.k(parcel, 2, this.b, i);
        v4f.s(parcel, r);
    }
}
