package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class ugd extends g45 {
    public static final so m = new so("Auth.Api.Identity.SignIn.API", new aw5((byte) 8), new Object());
    public final String l;

    public ugd(Context context, ohd ohdVar) {
        super(context, m, ohdVar, f45.c);
        this.l = wgd.a();
    }

    public static isa f(Intent intent) {
        sz9 a;
        Status status = Status.h;
        if (intent != null) {
            Parcelable.Creator<Status> creator = Status.CREATOR;
            byte[] byteArrayExtra = intent.getByteArrayExtra("status");
            sz9 sz9Var = null;
            if (byteArrayExtra == null) {
                a = null;
            } else {
                a = x6f.a(byteArrayExtra, creator);
            }
            Status status2 = (Status) a;
            if (status2 != null) {
                if (status2.b()) {
                    Parcelable.Creator<isa> creator2 = isa.CREATOR;
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
                    if (byteArrayExtra2 != null) {
                        sz9Var = x6f.a(byteArrayExtra2, creator2);
                    }
                    isa isaVar = (isa) sz9Var;
                    if (isaVar != null) {
                        return isaVar;
                    }
                    throw new to(status);
                }
                throw new to(status2);
            }
            throw new to(Status.r);
        }
        throw new to(status);
    }
}
