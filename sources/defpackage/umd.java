package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class umd extends n65 {
    public static final ap m = new ap("Auth.Api.Identity.SignIn.API", new oy5((byte) 8), new Object());
    public final String l;

    public umd(Context context, ond ondVar) {
        super(context, m, ondVar, m65.c);
        this.l = wmd.a();
    }

    public static dwa f(Intent intent) {
        j3a a;
        Status status = Status.h;
        if (intent != null) {
            Parcelable.Creator<Status> creator = Status.CREATOR;
            byte[] byteArrayExtra = intent.getByteArrayExtra("status");
            j3a j3aVar = null;
            if (byteArrayExtra == null) {
                a = null;
            } else {
                a = xcf.a(byteArrayExtra, creator);
            }
            Status status2 = (Status) a;
            if (status2 != null) {
                if (status2.b()) {
                    Parcelable.Creator<dwa> creator2 = dwa.CREATOR;
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
                    if (byteArrayExtra2 != null) {
                        j3aVar = xcf.a(byteArrayExtra2, creator2);
                    }
                    dwa dwaVar = (dwa) j3aVar;
                    if (dwaVar != null) {
                        return dwaVar;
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
