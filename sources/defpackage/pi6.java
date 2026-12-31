package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class pi6 implements RequestDelegate {
    public final byte a;
    public final tl6 b;
    public final ngd c;
    public final Bundle d;
    public final boolean e;

    public pi6(byte b, tl6 tl6Var, ngd ngdVar, Bundle bundle, boolean z) {
        this.a = b;
        this.b = tl6Var;
        this.c = ngdVar;
        this.d = bundle;
        this.e = z;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        flb flbVar = flb.boolTrue;
        switch (b) {
            case 0:
                boolean d = loa.d(flbVar, tLObject);
                final tl6 tl6Var = this.b;
                final ngd ngdVar = this.c;
                final Bundle bundle = this.d;
                if (d) {
                    tl6Var.O1(false, true);
                    tl6Var.x0 = false;
                    ngdVar.type.verifiedFirebase = true;
                    final boolean z = this.e;
                    pm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            switch (r1) {
                                case 0:
                                    tl6Var.F1(bundle, ngdVar, z);
                                    return;
                                default:
                                    tl6Var.F1(bundle, ngdVar, z);
                                    return;
                            }
                        }
                    });
                    return;
                }
                tl6Var.getClass();
                qe4.b("{PLAYINTEGRITY_REQUESTFIREBASESMS_FALSE} Resend firebase sms because auth.requestFirebaseSms = false");
                tl6Var.Y1(bundle, ngdVar, "PLAYINTEGRITY_REQUESTFIREBASESMS_FALSE");
                return;
            default:
                boolean d2 = loa.d(flbVar, tLObject);
                final tl6 tl6Var2 = this.b;
                final ngd ngdVar2 = this.c;
                final Bundle bundle2 = this.d;
                if (d2) {
                    tl6Var2.O1(false, true);
                    tl6Var2.x0 = false;
                    ngdVar2.type.verifiedFirebase = true;
                    final boolean z2 = this.e;
                    pm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            switch (r1) {
                                case 0:
                                    tl6Var2.F1(bundle2, ngdVar2, z2);
                                    return;
                                default:
                                    tl6Var2.F1(bundle2, ngdVar2, z2);
                                    return;
                            }
                        }
                    });
                    return;
                }
                tl6Var2.getClass();
                qe4.b("{SAFETYNET_REQUESTFIREBASESMS_FALSE} Resend firebase sms because auth.requestFirebaseSms = false");
                tl6Var2.Y1(bundle2, ngdVar2, "SAFETYNET_REQUESTFIREBASESMS_FALSE");
                return;
        }
    }
}
