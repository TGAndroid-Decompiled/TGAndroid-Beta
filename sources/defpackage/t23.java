package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class t23 extends c4 {
    public static final Parcelable.Creator<t23> CREATOR = new x41((byte) 10);
    public final PendingIntent a;
    public final y23 b;

    public t23(PendingIntent pendingIntent, y23 y23Var) {
        this.a = pendingIntent;
        this.b = y23Var;
        if (pendingIntent == null && y23Var == null) {
            ji6.l("pendingIntent or createCredentialResponse must be specified.");
            throw null;
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = wwh.r(parcel, 20293);
        wwh.k(parcel, 1, this.a, i);
        wwh.k(parcel, 2, this.b, i);
        wwh.s(parcel, r);
    }
}
