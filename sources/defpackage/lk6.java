package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class lk6 extends c4 implements gn9 {
    public static final Parcelable.Creator<lk6> CREATOR = new qkd((byte) 3);
    public final Status a;
    public final mk6 b;

    public lk6(Status status, mk6 mk6Var) {
        this.a = status;
        this.b = mk6Var;
    }

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.k(parcel, 1, this.a, i);
        q9f.k(parcel, 2, this.b, i);
        q9f.s(parcel, r);
    }
}
