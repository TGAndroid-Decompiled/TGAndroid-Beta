package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class q6g extends c4 {
    public static final Parcelable.Creator<q6g> CREATOR = new n1g((byte) 22);
    public final int a;
    public final ConnectionConfiguration[] b;

    public q6g(int i, ConnectionConfiguration[] connectionConfigurationArr) {
        this.a = i;
        this.b = connectionConfigurationArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        g6h.o(parcel, 3, this.b, i);
        g6h.s(parcel, r);
    }
}
