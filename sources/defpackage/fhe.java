package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class fhe extends c4 implements tj9 {
    public static final Parcelable.Creator<fhe> CREATOR = new z9e((byte) 20);
    public final Status a;

    public fhe(Status status) {
        this.a = status;
    }

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.k(parcel, 1, this.a, i);
        w4f.s(parcel, r);
    }
}
