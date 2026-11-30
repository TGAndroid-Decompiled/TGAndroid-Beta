package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class h2e extends c4 {
    public static final Parcelable.Creator<h2e> CREATOR = new exd((byte) 22);
    public final int a;
    public final ConnectionConfiguration[] b;

    public h2e(int i, ConnectionConfiguration[] connectionConfigurationArr) {
        this.a = i;
        this.b = connectionConfigurationArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        a1f.o(parcel, 3, this.b, i);
        a1f.s(parcel, r);
    }
}
