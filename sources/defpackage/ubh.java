package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class ubh extends c4 implements do9 {
    public static final Parcelable.Creator<ubh> CREATOR = new o4h((byte) 20);
    public final Status a;

    public ubh(Status status) {
        this.a = status;
    }

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.k(parcel, 1, this.a, i);
        n0i.s(parcel, r);
    }
}
