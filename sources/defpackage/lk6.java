package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class lk6 extends c4 implements km9 {
    public static final Parcelable.Creator<lk6> CREATOR = new f7g((byte) 3);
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
        int r = wwh.r(parcel, 20293);
        wwh.k(parcel, 1, this.a, i);
        wwh.k(parcel, 2, this.b, i);
        wwh.s(parcel, r);
    }
}
