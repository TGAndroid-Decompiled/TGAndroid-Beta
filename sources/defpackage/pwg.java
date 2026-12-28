package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class pwg extends c4 {
    public static final Parcelable.Creator<pwg> CREATOR = new urg((byte) 21);
    public final int a;
    public final ConnectionConfiguration b;

    public pwg(int i, ConnectionConfiguration connectionConfiguration) {
        this.a = i;
        this.b = connectionConfiguration;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        wwh.k(parcel, 3, this.b, i);
        wwh.s(parcel, r);
    }
}
