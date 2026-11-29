package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class u2e extends c4 {
    public static final Parcelable.Creator<u2e> CREATOR = new rxd((byte) 22);
    public final int a;
    public final ConnectionConfiguration[] b;

    public u2e(int i, ConnectionConfiguration[] connectionConfigurationArr) {
        this.a = i;
        this.b = connectionConfigurationArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m1f.o(parcel, 3, this.b, i);
        m1f.s(parcel, r);
    }
}
