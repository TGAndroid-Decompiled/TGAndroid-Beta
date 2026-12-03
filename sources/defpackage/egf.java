package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class egf extends c4 implements tj9 {
    public static final Parcelable.Creator<egf> CREATOR = new kbf((byte) 12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.k(parcel, 1, this.a, i);
        v4f.p(parcel, 2, this.b);
        v4f.m(parcel, 3, this.c);
        v4f.s(parcel, r);
    }
}
