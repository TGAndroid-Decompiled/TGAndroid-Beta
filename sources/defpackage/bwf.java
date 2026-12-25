package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class bwf extends c4 implements vu9 {
    public static final Parcelable.Creator<bwf> CREATOR = new grf((byte) 12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.k(parcel, 1, this.a, i);
        nlf.p(parcel, 2, this.b);
        nlf.m(parcel, 3, this.c);
        nlf.s(parcel, r);
    }
}
