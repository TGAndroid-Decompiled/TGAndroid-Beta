package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class ple extends c4 implements en9 {
    public static final Parcelable.Creator<ple> CREATOR = new jee((byte) 20);
    public final Status a;

    public ple(Status status) {
        this.a = status;
    }

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.k(parcel, 1, this.a, i);
        o9f.s(parcel, r);
    }
}
