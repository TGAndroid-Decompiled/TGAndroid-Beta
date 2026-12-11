package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class kif extends c4 implements wl9 {
    public static final Parcelable.Creator<kif> CREATOR = new qdf((byte) 12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.k(parcel, 1, this.a, i);
        i7f.p(parcel, 2, this.b);
        i7f.m(parcel, 3, this.c);
        i7f.s(parcel, r);
    }
}
