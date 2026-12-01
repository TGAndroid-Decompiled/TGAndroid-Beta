package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rje extends c4 {
    public static final Parcelable.Creator<rje> CREATOR = new w8e((byte) 14);
    public final int a;
    public final vod b;

    public rje(int i, vod vodVar) {
        this.a = i;
        this.b = vodVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u3f.k(parcel, 3, this.b, i);
        u3f.s(parcel, r);
    }
}
