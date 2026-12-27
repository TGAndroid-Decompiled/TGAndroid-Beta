package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class o53 extends c4 {
    public static final Parcelable.Creator<o53> CREATOR = new a61((byte) 10);
    public final PendingIntent a;
    public final u53 b;

    public o53(PendingIntent pendingIntent, u53 u53Var) {
        this.a = pendingIntent;
        this.b = u53Var;
        if (pendingIntent == null && u53Var == null) {
            po6.j("pendingIntent or createCredentialResponse must be specified.");
            throw null;
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = g6h.r(parcel, 20293);
        g6h.k(parcel, 1, this.a, i);
        g6h.k(parcel, 2, this.b, i);
        g6h.s(parcel, r);
    }
}
