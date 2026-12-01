package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class pad extends c4 {
    public static final Parcelable.Creator<pad> CREATOR = new p07((byte) 25);
    public final String a;

    public pad(String str) {
        str.getClass();
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = u3f.r(parcel, 20293);
        u3f.l(parcel, 1, this.a);
        u3f.s(parcel, r);
    }
}
