package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class eff extends c4 implements dj9 {
    public static final Parcelable.Creator<eff> CREATOR = new kaf((byte) 12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.k(parcel, 1, this.a, i);
        x3f.p(parcel, 2, this.b);
        x3f.m(parcel, 3, this.c);
        x3f.s(parcel, r);
    }
}
