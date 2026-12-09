package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class qgd extends c4 implements em9 {
    public static final Parcelable.Creator<qgd> CREATOR = new xed((byte) 10);
    public final ArrayList a;
    public final String b;

    public qgd(String str, ArrayList arrayList) {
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
        int r = r7f.r(parcel, 20293);
        r7f.n(parcel, 1, this.a);
        r7f.l(parcel, 2, this.b);
        r7f.s(parcel, r);
    }
}
