package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class q8e extends c4 {
    public static final Parcelable.Creator<q8e> CREATOR = new n3e((byte) 22);
    public final int a;
    public final ConnectionConfiguration[] b;

    public q8e(int i, ConnectionConfiguration[] connectionConfigurationArr) {
        this.a = i;
        this.b = connectionConfigurationArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        r7f.o(parcel, 3, this.b, i);
        r7f.s(parcel, r);
    }
}
