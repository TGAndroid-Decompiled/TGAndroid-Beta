package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class ijd extends c65 {
    public static final ap m = new ap("Auth.Api.Identity.SignIn.API", new ay5((byte) 8), new Object());
    public final String l;

    public ijd(Context context, ckd ckdVar) {
        super(context, m, ckdVar, b65.c);
        this.l = kjd.a();
    }

    public static jua f(Intent intent) {
        n1a a;
        Status status = Status.h;
        if (intent != null) {
            Parcelable.Creator<Status> creator = Status.CREATOR;
            byte[] byteArrayExtra = intent.getByteArrayExtra("status");
            n1a n1aVar = null;
            if (byteArrayExtra == null) {
                a = null;
            } else {
                a = n9f.a(byteArrayExtra, creator);
            }
            Status status2 = (Status) a;
            if (status2 != null) {
                if (status2.b()) {
                    Parcelable.Creator<jua> creator2 = jua.CREATOR;
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
                    if (byteArrayExtra2 != null) {
                        n1aVar = n9f.a(byteArrayExtra2, creator2);
                    }
                    jua juaVar = (jua) n1aVar;
                    if (juaVar != null) {
                        return juaVar;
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
