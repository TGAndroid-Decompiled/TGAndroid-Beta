package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class vae extends c4 {
    public static final Parcelable.Creator<vae> CREATOR = new y4e((byte) 24);
    public final int a;
    public final r4e b;

    public vae(int i, r4e r4eVar) {
        this.a = i;
        this.b = r4eVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        c9f.k(parcel, 3, this.b, i);
        c9f.s(parcel, r);
    }
}
