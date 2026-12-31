package defpackage;

import android.os.Bundle;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
public final class li6 implements OnSuccessListener {
    public final byte a = 0;
    public final tl6 b;
    public final String c;
    public final ngd d;
    public final Bundle e;
    public final boolean f;

    public li6(tl6 tl6Var, Bundle bundle, ngd ngdVar, String str, boolean z) {
        this.b = tl6Var;
        this.e = bundle;
        this.d = ngdVar;
        this.c = str;
        this.f = z;
    }

    @Override
    public final void onSuccess(Object obj) {
        switch (this.a) {
            case 0:
                this.b.J1(this.e, this.d, this.c, this.f, (IntegrityTokenResponse) obj);
                return;
            default:
                this.b.K1(this.c, this.d, this.e, this.f, (rw9) obj);
                return;
        }
    }

    public li6(tl6 tl6Var, String str, ngd ngdVar, Bundle bundle, boolean z) {
        this.b = tl6Var;
        this.c = str;
        this.d = ngdVar;
        this.e = bundle;
        this.f = z;
    }
}
