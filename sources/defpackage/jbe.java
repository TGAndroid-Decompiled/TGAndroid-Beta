package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jbe extends c4 {
    public static final Parcelable.Creator<jbe> CREATOR = new m5e((byte) 24);
    public final int a;
    public final f5e b;

    public jbe(int i, f5e f5eVar) {
        this.a = i;
        this.b = f5eVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q9f.k(parcel, 3, this.b, i);
        q9f.s(parcel, r);
    }
}
