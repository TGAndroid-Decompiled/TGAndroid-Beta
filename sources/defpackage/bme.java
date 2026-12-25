package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class bme extends c4 {
    public static final Parcelable.Creator<bme> CREATOR = new yge((byte) 22);
    public final int a;
    public final ConnectionConfiguration[] b;

    public bme(int i, ConnectionConfiguration[] connectionConfigurationArr) {
        this.a = i;
        this.b = connectionConfigurationArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        nlf.o(parcel, 3, this.b, i);
        nlf.s(parcel, r);
    }
}
