package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class o45 extends c4 {
    public static final Parcelable.Creator<o45> CREATOR = new j17((byte) 27);
    public final int a;
    public final int b;
    public final Bundle c;

    public o45(int i, int i2, Bundle bundle) {
        this.a = i;
        this.b = i2;
        this.c = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        w4f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        w4f.b(parcel, 3, this.c);
        w4f.s(parcel, r);
    }
}
