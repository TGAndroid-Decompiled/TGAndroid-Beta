package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class nle extends c4 implements dn9 {
    public static final Parcelable.Creator<nle> CREATOR = new hee((byte) 20);
    public final Status a;

    public nle(Status status) {
        this.a = status;
    }

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.k(parcel, 1, this.a, i);
        m9f.s(parcel, r);
    }
}
