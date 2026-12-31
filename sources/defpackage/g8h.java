package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class g8h extends e4 {
    public static final Parcelable.Creator<g8h> CREATOR = new d3h((byte) 22);
    public final int a;
    public final ConnectionConfiguration[] b;

    public g8h(int i, ConnectionConfiguration[] connectionConfigurationArr) {
        this.a = i;
        this.b = connectionConfigurationArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o8i.o(parcel, 3, this.b, i);
        o8i.s(parcel, r);
    }
}
