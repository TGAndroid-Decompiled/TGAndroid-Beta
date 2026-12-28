package defpackage;

import android.os.Bundle;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
public final class hl6 implements OnSuccessListener {
    public final byte a = 0;
    public final po6 b;
    public final String c;
    public final r5d d;
    public final Bundle e;
    public final boolean f;

    public hl6(po6 po6Var, Bundle bundle, r5d r5dVar, String str, boolean z) {
        this.b = po6Var;
        this.e = bundle;
        this.d = r5dVar;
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
                this.b.K1(this.c, this.d, this.e, this.f, (w0a) obj);
                return;
        }
    }

    public hl6(po6 po6Var, String str, r5d r5dVar, Bundle bundle, boolean z) {
        this.b = po6Var;
        this.c = str;
        this.d = r5dVar;
        this.e = bundle;
        this.f = z;
    }
}
