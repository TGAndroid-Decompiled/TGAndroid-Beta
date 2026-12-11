package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class fhd extends k55 {
    public static final zo m = new zo("Auth.Api.Identity.SignIn.API", new cx5((byte) 8), new Object());
    public final String l;

    public fhd(Context context, zhd zhdVar) {
        super(context, m, zhdVar, j55.c);
        this.l = hhd.a();
    }

    public static xsa f(Intent intent) {
        e0a a;
        Status status = Status.h;
        if (intent != null) {
            Parcelable.Creator<Status> creator = Status.CREATOR;
            byte[] byteArrayExtra = intent.getByteArrayExtra("status");
            e0a e0aVar = null;
            if (byteArrayExtra == null) {
                a = null;
            } else {
                a = j7f.a(byteArrayExtra, creator);
            }
            Status status2 = (Status) a;
            if (status2 != null) {
                if (status2.b()) {
                    Parcelable.Creator<xsa> creator2 = xsa.CREATOR;
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
                    if (byteArrayExtra2 != null) {
                        e0aVar = j7f.a(byteArrayExtra2, creator2);
                    }
                    xsa xsaVar = (xsa) e0aVar;
                    if (xsaVar != null) {
                        return xsaVar;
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
