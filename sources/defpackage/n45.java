package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class n45 extends c4 {
    public static final Parcelable.Creator<n45> CREATOR = new i17((byte) 27);
    public final int a;
    public final int b;
    public final Bundle c;

    public n45(int i, int i2, Bundle bundle) {
        this.a = i;
        this.b = i2;
        this.c = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        v4f.b(parcel, 3, this.c);
        v4f.s(parcel, r);
    }
}
