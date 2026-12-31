package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class eii extends e4 implements qi9 {
    public static final Parcelable.Creator<eii> CREATOR = new kdi((byte) 12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.k(parcel, 1, this.a, i);
        o8i.p(parcel, 2, this.b);
        o8i.m(parcel, 3, this.c);
        o8i.s(parcel, r);
    }
}
