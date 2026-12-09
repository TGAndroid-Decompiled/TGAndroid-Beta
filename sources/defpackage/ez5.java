package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class ez5 extends c4 {
    public static final Parcelable.Creator<ez5> CREATOR = new ydf((byte) 16);
    public ArrayList a;
    public String b;
    public String c;
    public ArrayList d;
    public boolean e;
    public String f;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.h(parcel, 2, this.a);
        r7f.l(parcel, 4, this.b);
        r7f.l(parcel, 5, this.c);
        r7f.h(parcel, 6, this.d);
        boolean z = this.e;
        r7f.q(parcel, 7, 4);
        parcel.writeInt(z ? 1 : 0);
        r7f.l(parcel, 8, this.f);
        r7f.s(parcel, r);
    }
}
