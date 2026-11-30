package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class b06 extends c4 {
    public static final Parcelable.Creator<b06> CREATOR = new d6e((byte) 3);
    public String a;
    public String b;
    public ArrayList c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a);
        a1f.l(parcel, 3, this.b);
        a1f.p(parcel, 4, this.c);
        a1f.s(parcel, r);
    }
}
