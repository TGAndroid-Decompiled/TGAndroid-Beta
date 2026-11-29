package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class rbd extends z15 {
    public static final ap m = new ap("Auth.Api.Identity.SignIn.API", new mt5((byte) 8), new Object());
    public final String l;

    public rbd(Context context, lcd lcdVar) {
        super(context, m, lcdVar, y15.c);
        this.l = tbd.a();
    }

    public static tna f(Intent intent) {
        jv9 a;
        Status status = Status.h;
        if (intent != null) {
            Parcelable.Creator<Status> creator = Status.CREATOR;
            byte[] byteArrayExtra = intent.getByteArrayExtra("status");
            jv9 jv9Var = null;
            if (byteArrayExtra == null) {
                a = null;
            } else {
                a = n1f.a(byteArrayExtra, creator);
            }
            Status status2 = (Status) a;
            if (status2 != null) {
                if (status2.b()) {
                    Parcelable.Creator<tna> creator2 = tna.CREATOR;
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
                    if (byteArrayExtra2 != null) {
                        jv9Var = n1f.a(byteArrayExtra2, creator2);
                    }
                    tna tnaVar = (tna) jv9Var;
                    if (tnaVar != null) {
                        return tnaVar;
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
