package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class h6g extends c4 {
    public static final Parcelable.Creator<h6g> CREATOR = new n1g((byte) 21);
    public final int a;
    public final ConnectionConfiguration b;

    public h6g(int i, ConnectionConfiguration connectionConfiguration) {
        this.a = i;
        this.b = connectionConfiguration;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        g6h.k(parcel, 3, this.b, i);
        g6h.s(parcel, r);
    }
}
