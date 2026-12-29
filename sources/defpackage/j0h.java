package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class j0h extends c4 {
    public static final Parcelable.Creator<j0h> CREATOR = new pvg((byte) 21);
    public final int a;
    public final ConnectionConfiguration b;

    public j0h(int i, ConnectionConfiguration connectionConfiguration) {
        this.a = i;
        this.b = connectionConfiguration;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        n0i.k(parcel, 3, this.b, i);
        n0i.s(parcel, r);
    }
}
