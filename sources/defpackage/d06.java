package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class d06 extends c4 {
    public static final Parcelable.Creator<d06> CREATOR = new wff((byte) 16);
    public ArrayList a;
    public String b;
    public String c;
    public ArrayList d;
    public boolean e;
    public String f;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.h(parcel, 2, this.a);
        q9f.l(parcel, 4, this.b);
        q9f.l(parcel, 5, this.c);
        q9f.h(parcel, 6, this.d);
        boolean z = this.e;
        q9f.q(parcel, 7, 4);
        parcel.writeInt(z ? 1 : 0);
        q9f.l(parcel, 8, this.f);
        q9f.s(parcel, r);
    }
}
