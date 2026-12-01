package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class r4e extends c4 {
    public static final Parcelable.Creator<r4e> CREATOR = new wzd((byte) 21);
    public final int a;
    public final ConnectionConfiguration b;

    public r4e(int i, ConnectionConfiguration connectionConfiguration) {
        this.a = i;
        this.b = connectionConfiguration;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u3f.k(parcel, 3, this.b, i);
        u3f.s(parcel, r);
    }
}
