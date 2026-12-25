package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class fg1 extends c4 {
    public static final Parcelable.Creator<fg1> CREATOR = new xpe((byte) 10);
    public ArrayList a;
    public boolean b;
    public boolean c;
    public int d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.h(parcel, 1, this.a);
        boolean z = this.b;
        nlf.q(parcel, 2, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.c;
        nlf.q(parcel, 3, 4);
        parcel.writeInt(z2 ? 1 : 0);
        int i2 = this.d;
        nlf.q(parcel, 4, 4);
        parcel.writeInt(i2);
        nlf.s(parcel, r);
    }
}
