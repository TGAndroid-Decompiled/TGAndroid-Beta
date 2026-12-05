package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class uie extends c4 implements zk9 {
    public static final Parcelable.Creator<uie> CREATOR = new obe((byte) 20);
    public final Status a;

    public uie(Status status) {
        this.a = status;
    }

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.k(parcel, 1, this.a, i);
        q6f.s(parcel, r);
    }
}
