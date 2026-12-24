package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class bne extends c4 {
    public static final Parcelable.Creator<bne> CREATOR = new hie((byte) 21);
    public final int a;
    public final ConnectionConfiguration b;

    public bne(int i, ConnectionConfiguration connectionConfiguration) {
        this.a = i;
        this.b = connectionConfiguration;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        umf.k(parcel, 3, this.b, i);
        umf.s(parcel, r);
    }
}
