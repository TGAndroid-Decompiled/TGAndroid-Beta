package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class u4e extends c4 {
    public static final Parcelable.Creator<u4e> CREATOR = new zzd((byte) 21);
    public final int a;
    public final ConnectionConfiguration b;

    public u4e(int i, ConnectionConfiguration connectionConfiguration) {
        this.a = i;
        this.b = connectionConfiguration;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        x3f.k(parcel, 3, this.b, i);
        x3f.s(parcel, r);
    }
}
