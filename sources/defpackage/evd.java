package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class evd extends yb5 {
    public static final bq m = new bq("Auth.Api.Identity.SignIn.API", new k46((byte) 8), new Object());
    public final String l;

    public evd(Context context, yvd yvdVar) {
        super(context, m, yvdVar, xb5.c);
        this.l = gvd.a();
    }

    public static u2b f(Intent intent) {
        q9a a;
        Status status = Status.h;
        if (intent != null) {
            Parcelable.Creator<Status> creator = Status.CREATOR;
            byte[] byteArrayExtra = intent.getByteArrayExtra("status");
            q9a q9aVar = null;
            if (byteArrayExtra == null) {
                a = null;
            } else {
                a = olf.a(byteArrayExtra, creator);
            }
            Status status2 = (Status) a;
            if (status2 != null) {
                if (status2.b()) {
                    Parcelable.Creator<u2b> creator2 = u2b.CREATOR;
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
                    if (byteArrayExtra2 != null) {
                        q9aVar = olf.a(byteArrayExtra2, creator2);
                    }
                    u2b u2bVar = (u2b) q9aVar;
                    if (u2bVar != null) {
                        return u2bVar;
                    }
                    throw new cq(status);
                }
                throw new cq(status2);
            }
            throw new cq(Status.r);
        }
        throw new cq(status);
    }
}
