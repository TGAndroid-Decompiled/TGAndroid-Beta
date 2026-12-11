package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class c33 extends c4 {
    public static final Parcelable.Creator<c33> CREATOR = new p41((byte) 10);
    public final PendingIntent a;
    public final i33 b;

    public c33(PendingIntent pendingIntent, i33 i33Var) {
        this.a = pendingIntent;
        this.b = i33Var;
        if (pendingIntent == null && i33Var == null) {
            ih6.i("pendingIntent or createCredentialResponse must be specified.");
            throw null;
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = i7f.r(parcel, 20293);
        i7f.k(parcel, 1, this.a, i);
        i7f.k(parcel, 2, this.b, i);
        i7f.s(parcel, r);
    }
}
