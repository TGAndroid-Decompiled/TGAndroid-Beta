package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class s9e extends c4 {
    public static final Parcelable.Creator<s9e> CREATOR = new y4e((byte) 21);
    public final int a;
    public final ConnectionConfiguration b;

    public s9e(int i, ConnectionConfiguration connectionConfiguration) {
        this.a = i;
        this.b = connectionConfiguration;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        c9f.k(parcel, 3, this.b, i);
        c9f.s(parcel, r);
    }
}
