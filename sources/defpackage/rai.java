package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class rai extends c4 implements do9 {
    public static final Parcelable.Creator<rai> CREATOR = new w5i((byte) 12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.k(parcel, 1, this.a, i);
        n0i.p(parcel, 2, this.b);
        n0i.m(parcel, 3, this.c);
        n0i.s(parcel, r);
    }
}
