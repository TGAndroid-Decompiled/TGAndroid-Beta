package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class bae extends c4 {
    public static final Parcelable.Creator<bae> CREATOR = new y4e((byte) 22);
    public final int a;
    public final ConnectionConfiguration[] b;

    public bae(int i, ConnectionConfiguration[] connectionConfigurationArr) {
        this.a = i;
        this.b = connectionConfigurationArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        c9f.o(parcel, 3, this.b, i);
        c9f.s(parcel, r);
    }
}
