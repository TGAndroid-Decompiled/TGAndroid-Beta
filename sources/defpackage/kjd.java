package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class kjd extends d65 {
    public static final ap m = new ap("Auth.Api.Identity.SignIn.API", new by5((byte) 8), new Object());
    public final String l;

    public kjd(Context context, ekd ekdVar) {
        super(context, m, ekdVar, c65.c);
        this.l = mjd.a();
    }

    public static kua f(Intent intent) {
        o1a a;
        Status status = Status.h;
        if (intent != null) {
            Parcelable.Creator<Status> creator = Status.CREATOR;
            byte[] byteArrayExtra = intent.getByteArrayExtra("status");
            o1a o1aVar = null;
            if (byteArrayExtra == null) {
                a = null;
            } else {
                a = p9f.a(byteArrayExtra, creator);
            }
            Status status2 = (Status) a;
            if (status2 != null) {
                if (status2.b()) {
                    Parcelable.Creator<kua> creator2 = kua.CREATOR;
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
                    if (byteArrayExtra2 != null) {
                        o1aVar = p9f.a(byteArrayExtra2, creator2);
                    }
                    kua kuaVar = (kua) o1aVar;
                    if (kuaVar != null) {
                        return kuaVar;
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
