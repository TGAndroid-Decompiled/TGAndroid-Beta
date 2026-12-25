package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class hud extends c4 {
    public static final Parcelable.Creator<hud> CREATOR = new msd((byte) 11);
    public final int a;
    public final wud b;

    public hud(int i, wud wudVar) {
        this.a = i;
        this.b = wudVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        nlf.k(parcel, 2, this.b, i);
        nlf.s(parcel, r);
    }
}
