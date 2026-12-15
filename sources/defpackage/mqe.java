package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mqe extends c4 {
    public static final Parcelable.Creator<mqe> CREATOR = new hee((byte) 17);
    public final int a;
    public final b5e b;

    public mqe(int i, b5e b5eVar) {
        this.a = i;
        this.b = b5eVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m9f.k(parcel, 3, this.b, i);
        m9f.s(parcel, r);
    }
}
