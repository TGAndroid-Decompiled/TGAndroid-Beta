package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class v4e extends c4 {
    public static final Parcelable.Creator<v4e> CREATOR = new a0e((byte) 21);
    public final int a;
    public final ConnectionConfiguration b;

    public v4e(int i, ConnectionConfiguration connectionConfiguration) {
        this.a = i;
        this.b = connectionConfiguration;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        y3f.k(parcel, 3, this.b, i);
        y3f.s(parcel, r);
    }
}
