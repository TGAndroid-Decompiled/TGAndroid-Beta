package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class kne extends c4 {
    public static final Parcelable.Creator<kne> CREATOR = new hie((byte) 22);
    public final int a;
    public final ConnectionConfiguration[] b;

    public kne(int i, ConnectionConfiguration[] connectionConfigurationArr) {
        this.a = i;
        this.b = connectionConfigurationArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        umf.o(parcel, 3, this.b, i);
        umf.s(parcel, r);
    }
}
