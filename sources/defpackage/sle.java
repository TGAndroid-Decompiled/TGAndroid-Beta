package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class sle extends c4 {
    public static final Parcelable.Creator<sle> CREATOR = new yge((byte) 21);
    public final int a;
    public final ConnectionConfiguration b;

    public sle(int i, ConnectionConfiguration connectionConfiguration) {
        this.a = i;
        this.b = connectionConfiguration;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        nlf.k(parcel, 3, this.b, i);
        nlf.s(parcel, r);
    }
}
