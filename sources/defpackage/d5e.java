package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class d5e extends c4 {
    public static final Parcelable.Creator<d5e> CREATOR = new zzd((byte) 22);
    public final int a;
    public final ConnectionConfiguration[] b;

    public d5e(int i, ConnectionConfiguration[] connectionConfigurationArr) {
        this.a = i;
        this.b = connectionConfigurationArr;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        x3f.o(parcel, 3, this.b, i);
        x3f.s(parcel, r);
    }
}
