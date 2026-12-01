package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class a5e extends c4 {
    public static final Parcelable.Creator<a5e> CREATOR = new wzd((byte) 22);
    public final int a;
    public final ConnectionConfiguration[] b;

    public a5e(int i, ConnectionConfiguration[] connectionConfigurationArr) {
        this.a = i;
        this.b = connectionConfigurationArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u3f.o(parcel, 3, this.b, i);
        u3f.s(parcel, r);
    }
}
