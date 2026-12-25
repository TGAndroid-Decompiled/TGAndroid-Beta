package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class dxe extends c4 implements vu9 {
    public static final Parcelable.Creator<dxe> CREATOR = new xpe((byte) 20);
    public final Status a;

    public dxe(Status status) {
        this.a = status;
    }

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.k(parcel, 1, this.a, i);
        nlf.s(parcel, r);
    }
}
