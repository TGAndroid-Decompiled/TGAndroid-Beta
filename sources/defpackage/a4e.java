package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class a4e extends c4 {
    public static final Parcelable.Creator<a4e> CREATOR = new xyd((byte) 22);
    public final int a;
    public final ConnectionConfiguration[] b;

    public a4e(int i, ConnectionConfiguration[] connectionConfigurationArr) {
        this.a = i;
        this.b = connectionConfigurationArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u2f.o(parcel, 3, this.b, i);
        u2f.s(parcel, r);
    }
}
