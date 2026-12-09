package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mae extends c4 {
    public static final Parcelable.Creator<mae> CREATOR = new n3e((byte) 27);
    public final int a;
    public final vme b;

    public mae(int i, vme vmeVar) {
        this.a = i;
        this.b = vmeVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        r7f.k(parcel, 3, this.b, i);
        r7f.s(parcel, r);
    }
}
