package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class u5e extends c4 {
    public static final Parcelable.Creator<u5e> CREATOR = new a1e((byte) 21);
    public final int a;
    public final ConnectionConfiguration b;

    public u5e(int i, ConnectionConfiguration connectionConfiguration) {
        this.a = i;
        this.b = connectionConfiguration;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        w4f.k(parcel, 3, this.b, i);
        w4f.s(parcel, r);
    }
}
