package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class uff extends vb5 {
    public static final zp m = new zp("Auth.Api.Identity.SignIn.API", new f46((byte) 8), new Object());
    public final String l;

    public uff(Context context, ogf ogfVar) {
        super(context, m, ogfVar, ub5.c);
        this.l = wff.a();
    }

    public static m3b f(Intent intent) {
        iaa a;
        Status status = Status.h;
        if (intent != null) {
            Parcelable.Creator<Status> creator = Status.CREATOR;
            byte[] byteArrayExtra = intent.getByteArrayExtra("status");
            iaa iaaVar = null;
            if (byteArrayExtra == null) {
                a = null;
            } else {
                a = h6h.a(byteArrayExtra, creator);
            }
            Status status2 = (Status) a;
            if (status2 != null) {
                if (status2.b()) {
                    Parcelable.Creator<m3b> creator2 = m3b.CREATOR;
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
                    if (byteArrayExtra2 != null) {
                        iaaVar = h6h.a(byteArrayExtra2, creator2);
                    }
                    m3b m3bVar = (m3b) iaaVar;
                    if (m3bVar != null) {
                        return m3bVar;
                    }
                    throw new aq(status);
                }
                throw new aq(status2);
            }
            throw new aq(Status.r);
        }
        throw new aq(status);
    }
}
