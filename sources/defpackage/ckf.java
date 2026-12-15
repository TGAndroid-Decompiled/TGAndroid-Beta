package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class ckf extends c4 implements an9 {
    public static final Parcelable.Creator<ckf> CREATOR = new iff((byte) 12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.k(parcel, 1, this.a, i);
        c9f.p(parcel, 2, this.b);
        c9f.m(parcel, 3, this.c);
        c9f.s(parcel, r);
    }
}
