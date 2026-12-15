package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class dle extends c4 implements an9 {
    public static final Parcelable.Creator<dle> CREATOR = new xde((byte) 20);
    public final Status a;

    public dle(Status status) {
        this.a = status;
    }

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.k(parcel, 1, this.a, i);
        c9f.s(parcel, r);
    }
}
