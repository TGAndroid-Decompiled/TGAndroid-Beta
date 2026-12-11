package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class k0f extends c4 {
    public static final Parcelable.Creator<k0f> CREATOR = new eve((byte) 17);
    public Bundle a;
    public hb4[] b;
    public int c;
    public cv2 d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.b(parcel, 1, this.a);
        i7f.o(parcel, 2, this.b, i);
        int i2 = this.c;
        i7f.q(parcel, 3, 4);
        parcel.writeInt(i2);
        i7f.k(parcel, 4, this.d, i);
        i7f.s(parcel, r);
    }
}
