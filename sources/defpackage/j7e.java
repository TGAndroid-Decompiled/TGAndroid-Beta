package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class j7e extends c4 {
    public static final Parcelable.Creator<j7e> CREATOR = new p2e((byte) 21);
    public final int a;
    public final ConnectionConfiguration b;

    public j7e(int i, ConnectionConfiguration connectionConfiguration) {
        this.a = i;
        this.b = connectionConfiguration;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q6f.k(parcel, 3, this.b, i);
        q6f.s(parcel, r);
    }
}
