package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class gge extends c4 implements dj9 {
    public static final Parcelable.Creator<gge> CREATOR = new a9e((byte) 20);
    public final Status a;

    public gge(Status status) {
        this.a = status;
    }

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.k(parcel, 1, this.a, i);
        y3f.s(parcel, r);
    }
}
