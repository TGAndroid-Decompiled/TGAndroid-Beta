package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class ijh extends e4 implements qi9 {
    public static final Parcelable.Creator<ijh> CREATOR = new cch((byte) 20);
    public final Status a;

    public ijh(Status status) {
        this.a = status;
    }

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.k(parcel, 1, this.a, i);
        o8i.s(parcel, r);
    }
}
