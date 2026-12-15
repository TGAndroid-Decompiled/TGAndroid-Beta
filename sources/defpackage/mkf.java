package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class mkf extends c4 implements dn9 {
    public static final Parcelable.Creator<mkf> CREATOR = new sff((byte) 12);
    public Status a;
    public ArrayList b;
    public String[] c;

    @Override
    public final Status a() {
        return this.a;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.k(parcel, 1, this.a, i);
        m9f.p(parcel, 2, this.b);
        m9f.m(parcel, 3, this.c);
        m9f.s(parcel, r);
    }
}
