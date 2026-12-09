package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class nhd extends k55 {
    public static final zo m = new zo("Auth.Api.Identity.SignIn.API", new ex5((byte) 8), new Object());
    public final String l;

    public nhd(Context context, hid hidVar) {
        super(context, m, hidVar, j55.c);
        this.l = phd.a();
    }

    public static eta f(Intent intent) {
        n0a a;
        Status status = Status.h;
        if (intent != null) {
            Parcelable.Creator<Status> creator = Status.CREATOR;
            byte[] byteArrayExtra = intent.getByteArrayExtra("status");
            n0a n0aVar = null;
            if (byteArrayExtra == null) {
                a = null;
            } else {
                a = s7f.a(byteArrayExtra, creator);
            }
            Status status2 = (Status) a;
            if (status2 != null) {
                if (status2.b()) {
                    Parcelable.Creator<eta> creator2 = eta.CREATOR;
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
                    if (byteArrayExtra2 != null) {
                        n0aVar = s7f.a(byteArrayExtra2, creator2);
                    }
                    eta etaVar = (eta) n0aVar;
                    if (etaVar != null) {
                        return etaVar;
                    }
                    throw new ap(status);
                }
                throw new ap(status2);
            }
            throw new ap(Status.r);
        }
        throw new ap(status);
    }
}
