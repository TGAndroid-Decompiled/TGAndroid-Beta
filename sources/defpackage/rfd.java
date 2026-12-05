package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class rfd extends c4 implements zk9 {
    public static final Parcelable.Creator<rfd> CREATOR = new ydd((byte) 10);
    public final ArrayList a;
    public final String b;

    public rfd(String str, ArrayList arrayList) {
        this.a = arrayList;
        this.b = str;
    }

    @Override
    public final Status a() {
        if (this.b != null) {
            return Status.e;
        }
        return Status.r;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.n(parcel, 1, this.a);
        q6f.l(parcel, 2, this.b);
        q6f.s(parcel, r);
    }
}
