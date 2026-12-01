package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class vg6 extends c4 implements dj9 {
    public static final Parcelable.Creator<vg6> CREATOR = new ffd((byte) 3);
    public final Status a;
    public final wg6 b;

    public vg6(Status status, wg6 wg6Var) {
        this.a = status;
        this.b = wg6Var;
    }

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.k(parcel, 1, this.a, i);
        y3f.k(parcel, 2, this.b, i);
        y3f.s(parcel, r);
    }
}
