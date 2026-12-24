package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class nwd extends bc5 {
    public static final bq m = new bq("Auth.Api.Identity.SignIn.API", new n46((byte) 8), new Object());
    public final String l;

    public nwd(Context context, hxd hxdVar) {
        super(context, m, hxdVar, ac5.c);
        this.l = pwd.a();
    }

    public static u3b f(Intent intent) {
        qaa a;
        Status status = Status.h;
        if (intent != null) {
            Parcelable.Creator<Status> creator = Status.CREATOR;
            byte[] byteArrayExtra = intent.getByteArrayExtra("status");
            qaa qaaVar = null;
            if (byteArrayExtra == null) {
                a = null;
            } else {
                a = wmf.a(byteArrayExtra, creator);
            }
            Status status2 = (Status) a;
            if (status2 != null) {
                if (status2.b()) {
                    Parcelable.Creator<u3b> creator2 = u3b.CREATOR;
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
                    if (byteArrayExtra2 != null) {
                        qaaVar = wmf.a(byteArrayExtra2, creator2);
                    }
                    u3b u3bVar = (u3b) qaaVar;
                    if (u3bVar != null) {
                        return u3bVar;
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
