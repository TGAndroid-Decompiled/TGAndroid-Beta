package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class mx5 extends c4 {
    public static final Parcelable.Creator<mx5> CREATOR = new kbf((byte) 16);
    public ArrayList a;
    public String b;
    public String c;
    public ArrayList d;
    public boolean e;
    public String f;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.h(parcel, 2, this.a);
        v4f.l(parcel, 4, this.b);
        v4f.l(parcel, 5, this.c);
        v4f.h(parcel, 6, this.d);
        boolean z = this.e;
        v4f.q(parcel, 7, 4);
        parcel.writeInt(z ? 1 : 0);
        v4f.l(parcel, 8, this.f);
        v4f.s(parcel, r);
    }
}
