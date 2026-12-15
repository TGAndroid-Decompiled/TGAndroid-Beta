package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class mjd extends f65 {
    public static final ap m = new ap("Auth.Api.Identity.SignIn.API", new dy5((byte) 8), new Object());
    public final String l;

    public mjd(Context context, gkd gkdVar) {
        super(context, m, gkdVar, e65.c);
        this.l = ojd.a();
    }

    public static mua f(Intent intent) {
        q1a a;
        Status status = Status.h;
        if (intent != null) {
            Parcelable.Creator<Status> creator = Status.CREATOR;
            byte[] byteArrayExtra = intent.getByteArrayExtra("status");
            q1a q1aVar = null;
            if (byteArrayExtra == null) {
                a = null;
            } else {
                a = r9f.a(byteArrayExtra, creator);
            }
            Status status2 = (Status) a;
            if (status2 != null) {
                if (status2.b()) {
                    Parcelable.Creator<mua> creator2 = mua.CREATOR;
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
                    if (byteArrayExtra2 != null) {
                        q1aVar = r9f.a(byteArrayExtra2, creator2);
                    }
                    mua muaVar = (mua) q1aVar;
                    if (muaVar != null) {
                        return muaVar;
                    }
                    throw new bp(status);
                }
                throw new bp(status2);
            }
            throw new bp(Status.r);
        }
        throw new bp(status);
    }
}
