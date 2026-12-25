package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
public final class u53 extends c4 {
    public static final Parcelable.Creator<u53> CREATOR = new e61((byte) 10);
    public final PendingIntent a;
    public final a63 b;

    public u53(PendingIntent pendingIntent, a63 a63Var) {
        this.a = pendingIntent;
        this.b = a63Var;
        if (pendingIntent == null && a63Var == null) {
            to6.k("pendingIntent or createCredentialResponse must be specified.");
            throw null;
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = nlf.r(parcel, 20293);
        nlf.k(parcel, 1, this.a, i);
        nlf.k(parcel, 2, this.b, i);
        nlf.s(parcel, r);
    }
}
