package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class thf extends c4 implements zk9 {
    public static final Parcelable.Creator<thf> CREATOR = new zcf((byte) 12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.k(parcel, 1, this.a, i);
        q6f.p(parcel, 2, this.b);
        q6f.m(parcel, 3, this.c);
        q6f.s(parcel, r);
    }
}
