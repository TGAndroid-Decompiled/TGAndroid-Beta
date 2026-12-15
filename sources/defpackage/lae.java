package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class lae extends c4 {
    public static final Parcelable.Creator<lae> CREATOR = new i5e((byte) 22);
    public final int a;
    public final ConnectionConfiguration[] b;

    public lae(int i, ConnectionConfiguration[] connectionConfigurationArr) {
        this.a = i;
        this.b = connectionConfigurationArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m9f.o(parcel, 3, this.b, i);
        m9f.s(parcel, r);
    }
}
