package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class ogd extends a45 {
    public static final no m = new no("Auth.Api.Identity.SignIn.API", new vv5((byte) 8), new Object());
    public final String l;

    public ogd(Context context, ihd ihdVar) {
        super(context, m, ihdVar, z35.c);
        this.l = qgd.a();
    }

    public static vra f(Intent intent) {
        hz9 a;
        Status status = Status.h;
        if (intent != null) {
            Parcelable.Creator<Status> creator = Status.CREATOR;
            byte[] byteArrayExtra = intent.getByteArrayExtra("status");
            hz9 hz9Var = null;
            if (byteArrayExtra == null) {
                a = null;
            } else {
                a = t6f.a(byteArrayExtra, creator);
            }
            Status status2 = (Status) a;
            if (status2 != null) {
                if (status2.b()) {
                    Parcelable.Creator<vra> creator2 = vra.CREATOR;
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
                    if (byteArrayExtra2 != null) {
                        hz9Var = t6f.a(byteArrayExtra2, creator2);
                    }
                    vra vraVar = (vra) hz9Var;
                    if (vraVar != null) {
                        return vraVar;
                    }
                    throw new oo(status);
                }
                throw new oo(status2);
            }
            throw new oo(Status.r);
        }
        throw new oo(status);
    }
}
