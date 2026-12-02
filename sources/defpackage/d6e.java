package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class d6e extends c4 {
    public static final Parcelable.Creator<d6e> CREATOR = new a1e((byte) 22);
    public final int a;
    public final ConnectionConfiguration[] b;

    public d6e(int i, ConnectionConfiguration[] connectionConfigurationArr) {
        this.a = i;
        this.b = connectionConfigurationArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        w4f.o(parcel, 3, this.b, i);
        w4f.s(parcel, r);
    }
}
