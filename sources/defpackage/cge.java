package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class cge extends c4 implements aj9 {
    public static final Parcelable.Creator<cge> CREATOR = new w8e((byte) 20);
    public final Status a;

    public cge(Status status) {
        this.a = status;
    }

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.k(parcel, 1, this.a, i);
        u3f.s(parcel, r);
    }
}
