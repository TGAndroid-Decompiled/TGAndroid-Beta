package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class l2e extends c4 {
    public static final Parcelable.Creator<l2e> CREATOR = new rxd((byte) 21);
    public final int a;
    public final ConnectionConfiguration b;

    public l2e(int i, ConnectionConfiguration connectionConfiguration) {
        this.a = i;
        this.b = connectionConfiguration;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m1f.k(parcel, 3, this.b, i);
        m1f.s(parcel, r);
    }
}
