package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;
public final class lhg extends z45 {
    public static final op m = new op("Auth.Api.Identity.SignIn.API", new iv5((byte) 8), new Object());
    public final String l;

    public lhg(Context context, fig figVar) {
        super(context, m, figVar, y45.c);
        this.l = nhg.a();
    }

    public static qna f(Intent intent) {
        ow9 a;
        Status status = Status.h;
        if (intent != null) {
            Parcelable.Creator<Status> creator = Status.CREATOR;
            byte[] byteArrayExtra = intent.getByteArrayExtra("status");
            ow9 ow9Var = null;
            if (byteArrayExtra == null) {
                a = null;
            } else {
                a = q8i.a(byteArrayExtra, creator);
            }
            Status status2 = (Status) a;
            if (status2 != null) {
                if (status2.b()) {
                    Parcelable.Creator<qna> creator2 = qna.CREATOR;
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra("sign_in_credential");
                    if (byteArrayExtra2 != null) {
                        ow9Var = q8i.a(byteArrayExtra2, creator2);
                    }
                    qna qnaVar = (qna) ow9Var;
                    if (qnaVar != null) {
                        return qnaVar;
                    }
                    throw new pp(status);
                }
                throw new pp(status2);
            }
            throw new pp(Status.r);
        }
        throw new pp(status);
    }
}
