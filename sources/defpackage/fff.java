package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class fff extends c4 implements dj9 {
    public static final Parcelable.Creator<fff> CREATOR = new laf((byte) 12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.k(parcel, 1, this.a, i);
        y3f.p(parcel, 2, this.b);
        y3f.m(parcel, 3, this.c);
        y3f.s(parcel, r);
    }
}
