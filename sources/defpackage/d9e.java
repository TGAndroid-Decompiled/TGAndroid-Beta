package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class d9e extends c4 {
    public static final Parcelable.Creator<d9e> CREATOR = new g3e((byte) 24);
    public final int a;
    public final z2e b;

    public d9e(int i, z2e z2eVar) {
        this.a = i;
        this.b = z2eVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        i7f.k(parcel, 3, this.b, i);
        i7f.s(parcel, r);
    }
}
