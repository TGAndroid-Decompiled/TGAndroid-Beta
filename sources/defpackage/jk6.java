package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class jk6 extends c4 implements en9 {
    public static final Parcelable.Creator<jk6> CREATOR = new okd((byte) 3);
    public final Status a;
    public final kk6 b;

    public jk6(Status status, kk6 kk6Var) {
        this.a = status;
        this.b = kk6Var;
    }

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.k(parcel, 1, this.a, i);
        o9f.k(parcel, 2, this.b, i);
        o9f.s(parcel, r);
    }
}
