package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class aed extends w25 {
    public static final yn m = new yn("Auth.Api.Identity.SignIn.API", new ru5((byte) 8), new Object());
    public final String l;

    public aed(Context context, ued uedVar) {
        super(context, m, uedVar, v25.c);
        this.l = ced.a();
    }

    public static zpa f(Intent intent) {
        kx9 a;
        Status status = Status.h;
        if (intent != null) {
            Parcelable.Creator<Status> creator = Status.CREATOR;
            byte[] byteArrayExtra = intent.getByteArrayExtra("status");
            kx9 kx9Var = null;
            if (byteArrayExtra == null) {
                a = null;
            } else {
                a = b4f.a(byteArrayExtra, creator);
            }
            Status status2 = (Status) a;
            if (status2 != null) {
                if (status2.b()) {
                    Parcelable.Creator<zpa> creator2 = zpa.CREATOR;
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
                    if (byteArrayExtra2 != null) {
                        kx9Var = b4f.a(byteArrayExtra2, creator2);
                    }
                    zpa zpaVar = (zpa) kx9Var;
                    if (zpaVar != null) {
                        return zpaVar;
                    }
                    throw new zn(status);
                }
                throw new zn(status2);
            }
            throw new zn(Status.r);
        }
        throw new zn(status);
    }
}
