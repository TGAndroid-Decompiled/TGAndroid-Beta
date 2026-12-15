package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class nae extends c4 {
    public static final Parcelable.Creator<nae> CREATOR = new k5e((byte) 22);
    public final int a;
    public final ConnectionConfiguration[] b;

    public nae(int i, ConnectionConfiguration[] connectionConfigurationArr) {
        this.a = i;
        this.b = connectionConfigurationArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o9f.o(parcel, 3, this.b, i);
        o9f.s(parcel, r);
    }
}
