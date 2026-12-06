package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class o7e extends c4 {
    public static final Parcelable.Creator<o7e> CREATOR = new u2e((byte) 21);
    public final int a;
    public final ConnectionConfiguration b;

    public o7e(int i, ConnectionConfiguration connectionConfiguration) {
        this.a = i;
        this.b = connectionConfiguration;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u6f.k(parcel, 3, this.b, i);
        u6f.s(parcel, r);
    }
}
