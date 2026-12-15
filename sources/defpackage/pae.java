package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class pae extends c4 {
    public static final Parcelable.Creator<pae> CREATOR = new m5e((byte) 22);
    public final int a;
    public final ConnectionConfiguration[] b;

    public pae(int i, ConnectionConfiguration[] connectionConfigurationArr) {
        this.a = i;
        this.b = connectionConfigurationArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q9f.o(parcel, 3, this.b, i);
        q9f.s(parcel, r);
    }
}
