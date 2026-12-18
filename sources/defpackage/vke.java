package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class vke extends c4 {
    public static final Parcelable.Creator<vke> CREATOR = new rfe((byte) 22);
    public final int a;
    public final ConnectionConfiguration[] b;

    public vke(int i, ConnectionConfiguration[] connectionConfigurationArr) {
        this.a = i;
        this.b = connectionConfigurationArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        hkf.o(parcel, 3, this.b, i);
        hkf.s(parcel, r);
    }
}
