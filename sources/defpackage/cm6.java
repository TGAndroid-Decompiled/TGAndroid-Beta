package defpackage;

import android.os.Bundle;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
public final class cm6 implements OnSuccessListener {
    public final byte a = 0;
    public final kp6 b;
    public final String c;
    public final l8d d;
    public final Bundle e;
    public final boolean f;

    public cm6(kp6 kp6Var, Bundle bundle, l8d l8dVar, String str, boolean z) {
        this.b = kp6Var;
        this.e = bundle;
        this.d = l8dVar;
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
                this.b.K1(this.c, this.d, this.e, this.f, (p2a) obj);
                return;
        }
    }

    public cm6(kp6 kp6Var, String str, l8d l8dVar, Bundle bundle, boolean z) {
        this.b = kp6Var;
        this.c = str;
        this.d = l8dVar;
        this.e = bundle;
        this.f = z;
    }
}
