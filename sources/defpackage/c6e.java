package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class c6e extends c4 {
    public static final Parcelable.Creator<c6e> CREATOR = new z0e((byte) 22);
    public final int a;
    public final ConnectionConfiguration[] b;

    public c6e(int i, ConnectionConfiguration[] connectionConfigurationArr) {
        this.a = i;
        this.b = connectionConfigurationArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        v4f.o(parcel, 3, this.b, i);
        v4f.s(parcel, r);
    }
}
