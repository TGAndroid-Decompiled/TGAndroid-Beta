package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class eae extends c4 {
    public static final Parcelable.Creator<eae> CREATOR = new k5e((byte) 21);
    public final int a;
    public final ConnectionConfiguration b;

    public eae(int i, ConnectionConfiguration connectionConfiguration) {
        this.a = i;
        this.b = connectionConfiguration;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o9f.k(parcel, 3, this.b, i);
        o9f.s(parcel, r);
    }
}
