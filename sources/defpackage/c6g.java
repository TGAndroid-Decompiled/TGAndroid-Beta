package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class c6g extends t75 {
    public static final mp m = new mp("Auth.Api.Identity.SignIn.API", new ry5((byte) 8), new Object());
    public final String l;

    public c6g(Context context, w6g w6gVar) {
        super(context, m, w6gVar, s75.c);
        this.l = e6g.a();
    }

    public static osa f(Intent intent) {
        t0a a;
        Status status = Status.h;
        if (intent != null) {
            Parcelable.Creator<Status> creator = Status.CREATOR;
            byte[] byteArrayExtra = intent.getByteArrayExtra("status");
            t0a t0aVar = null;
            if (byteArrayExtra == null) {
                a = null;
            } else {
                a = xwh.a(byteArrayExtra, creator);
            }
            Status status2 = (Status) a;
            if (status2 != null) {
                if (status2.b()) {
                    Parcelable.Creator<osa> creator2 = osa.CREATOR;
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
                    if (byteArrayExtra2 != null) {
                        t0aVar = xwh.a(byteArrayExtra2, creator2);
                    }
                    osa osaVar = (osa) t0aVar;
                    if (osaVar != null) {
                        return osaVar;
                    }
                    throw new np(status);
                }
                throw new np(status2);
            }
            throw new np(Status.r);
        }
        throw new np(status);
    }
}
