package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class ebd extends e15 {
    public static final yn m = new yn("Auth.Api.Identity.SignIn.API", new rs5((byte) 8), new Object());
    public final String l;

    public ebd(Context context, ybd ybdVar) {
        super(context, m, ybdVar, d15.c);
        this.l = gbd.a();
    }

    public static kna f(Intent intent) {
        zu9 a;
        Status status = Status.h;
        if (intent != null) {
            Parcelable.Creator<Status> creator = Status.CREATOR;
            byte[] byteArrayExtra = intent.getByteArrayExtra("status");
            zu9 zu9Var = null;
            if (byteArrayExtra == null) {
                a = null;
            } else {
                a = b1f.a(byteArrayExtra, creator);
            }
            Status status2 = (Status) a;
            if (status2 != null) {
                if (status2.b()) {
                    Parcelable.Creator<kna> creator2 = kna.CREATOR;
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
                    if (byteArrayExtra2 != null) {
                        zu9Var = b1f.a(byteArrayExtra2, creator2);
                    }
                    kna knaVar = (kna) zu9Var;
                    if (knaVar != null) {
                        return knaVar;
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
