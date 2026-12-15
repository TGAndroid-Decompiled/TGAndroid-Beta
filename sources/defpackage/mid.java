package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
public final class mid extends c4 implements en9 {
    public static final Parcelable.Creator<mid> CREATOR = new tgd((byte) 10);
    public final ArrayList a;
    public final String b;

    public mid(String str, ArrayList arrayList) {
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
        int r = o9f.r(parcel, 20293);
        o9f.n(parcel, 1, this.a);
        o9f.l(parcel, 2, this.b);
        o9f.s(parcel, r);
    }
}
