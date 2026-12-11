package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class j8e extends c4 {
    public static final Parcelable.Creator<j8e> CREATOR = new g3e((byte) 22);
    public final int a;
    public final ConnectionConfiguration[] b;

    public j8e(int i, ConnectionConfiguration[] connectionConfigurationArr) {
        this.a = i;
        this.b = connectionConfigurationArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        i7f.o(parcel, 3, this.b, i);
        i7f.s(parcel, r);
    }
}
