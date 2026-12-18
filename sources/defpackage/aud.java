package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class aud extends ta5 {
    public static final bp m = new bp("Auth.Api.Identity.SignIn.API", new g36((byte) 8), new Object());
    public final String l;

    public aud(Context context, uud uudVar) {
        super(context, m, uudVar, sa5.c);
        this.l = cud.a();
    }

    public static g2b f(Intent intent) {
        c9a a;
        Status status = Status.h;
        if (intent != null) {
            Parcelable.Creator<Status> creator = Status.CREATOR;
            byte[] byteArrayExtra = intent.getByteArrayExtra("status");
            c9a c9aVar = null;
            if (byteArrayExtra == null) {
                a = null;
            } else {
                a = jkf.a(byteArrayExtra, creator);
            }
            Status status2 = (Status) a;
            if (status2 != null) {
                if (status2.b()) {
                    Parcelable.Creator<g2b> creator2 = g2b.CREATOR;
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
                    if (byteArrayExtra2 != null) {
                        c9aVar = jkf.a(byteArrayExtra2, creator2);
                    }
                    g2b g2bVar = (g2b) c9aVar;
                    if (g2bVar != null) {
                        return g2bVar;
                    }
                    throw new cp(status);
                }
                throw new cp(status2);
            }
            throw new cp(Status.r);
        }
        throw new cp(status);
    }
}
