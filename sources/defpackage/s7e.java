package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class s7e extends c4 {
    public static final Parcelable.Creator<s7e> CREATOR = new p2e((byte) 22);
    public final int a;
    public final ConnectionConfiguration[] b;

    public s7e(int i, ConnectionConfiguration[] connectionConfigurationArr) {
        this.a = i;
        this.b = connectionConfigurationArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q6f.o(parcel, 3, this.b, i);
        q6f.s(parcel, r);
    }
}
