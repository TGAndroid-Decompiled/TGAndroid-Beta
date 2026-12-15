package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class oid extends c4 implements gn9 {
    public static final Parcelable.Creator<oid> CREATOR = new vgd((byte) 10);
    public final ArrayList a;
    public final String b;

    public oid(String str, ArrayList arrayList) {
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
        int r = q9f.r(parcel, 20293);
        q9f.n(parcel, 1, this.a);
        q9f.l(parcel, 2, this.b);
        q9f.s(parcel, r);
    }
}
