package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class afd extends r35 {
    public static final mo m = new mo("Auth.Api.Identity.SignIn.API", new mv5((byte) 8), new Object());
    public final String l;

    public afd(Context context, ufd ufdVar) {
        super(context, m, ufdVar, q35.c);
        this.l = cfd.a();
    }

    public static pqa f(Intent intent) {
        ay9 a;
        Status status = Status.h;
        if (intent != null) {
            Parcelable.Creator<Status> creator = Status.CREATOR;
            byte[] byteArrayExtra = intent.getByteArrayExtra("status");
            ay9 ay9Var = null;
            if (byteArrayExtra == null) {
                a = null;
            } else {
                a = z4f.a(byteArrayExtra, creator);
            }
            Status status2 = (Status) a;
            if (status2 != null) {
                if (status2.b()) {
                    Parcelable.Creator<pqa> creator2 = pqa.CREATOR;
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
                    if (byteArrayExtra2 != null) {
                        ay9Var = z4f.a(byteArrayExtra2, creator2);
                    }
                    pqa pqaVar = (pqa) ay9Var;
                    if (pqaVar != null) {
                        return pqaVar;
                    }
                    throw new no(status);
                }
                throw new no(status2);
            }
            throw new no(Status.r);
        }
        throw new no(status);
    }
}
