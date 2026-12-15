package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class c75 extends c4 {
    public static final Parcelable.Creator<c75> CREATOR = new t37((byte) 27);
    public final int a;
    public final int b;
    public final Bundle c;

    public c75(int i, int i2, Bundle bundle) {
        this.a = i;
        this.b = i2;
        this.c = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        q9f.b(parcel, 3, this.c);
        q9f.s(parcel, r);
    }
}
