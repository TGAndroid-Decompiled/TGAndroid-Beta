package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class a06 extends c4 {
    public static final Parcelable.Creator<a06> CREATOR = new sff((byte) 16);
    public ArrayList a;
    public String b;
    public String c;
    public ArrayList d;
    public boolean e;
    public String f;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.h(parcel, 2, this.a);
        m9f.l(parcel, 4, this.b);
        m9f.l(parcel, 5, this.c);
        m9f.h(parcel, 6, this.d);
        boolean z = this.e;
        m9f.q(parcel, 7, 4);
        parcel.writeInt(z ? 1 : 0);
        m9f.l(parcel, 8, this.f);
        m9f.s(parcel, r);
    }
}
