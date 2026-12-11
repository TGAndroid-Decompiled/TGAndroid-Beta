package defpackage;

import android.os.Bundle;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
import org.telegram.tgnet.TLRPC;
public final class hk6 implements OnSuccessListener {
    public final byte a = 0;
    public final nn6 b;
    public final String c;
    public final TLRPC.auth_SentCode d;
    public final Bundle e;
    public final boolean f;

    public hk6(nn6 nn6Var, Bundle bundle, TLRPC.auth_SentCode auth_sentcode, String str, boolean z) {
        this.b = nn6Var;
        this.e = bundle;
        this.d = auth_sentcode;
        this.c = str;
        this.f = z;
    }

    @Override
    public final void onSuccess(Object obj) {
        switch (this.a) {
            case 0:
                this.b.u1(this.e, this.d, this.c, this.f, (IntegrityTokenResponse) obj);
                return;
            default:
                this.b.v1(this.c, this.d, this.e, this.f, (h0a) obj);
                return;
        }
    }

    public hk6(nn6 nn6Var, String str, TLRPC.auth_SentCode auth_sentcode, Bundle bundle, boolean z) {
        this.b = nn6Var;
        this.c = str;
        this.d = auth_sentcode;
        this.e = bundle;
        this.f = z;
    }
}
