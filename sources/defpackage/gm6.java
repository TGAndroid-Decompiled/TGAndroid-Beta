package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gm6 implements RequestDelegate {
    public final byte a;
    public final kp6 b;
    public final l8d c;
    public final Bundle d;
    public final boolean e;

    public gm6(byte b, kp6 kp6Var, l8d l8dVar, Bundle bundle, boolean z) {
        this.a = b;
        this.b = kp6Var;
        this.c = l8dVar;
        this.d = bundle;
        this.e = z;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        psb psbVar = psb.boolTrue;
        switch (b) {
            case 0:
                boolean d = mob.d(psbVar, tLObject);
                final kp6 kp6Var = this.b;
                final l8d l8dVar = this.c;
                final Bundle bundle = this.d;
                if (d) {
                    kp6Var.O1(false, true);
                    kp6Var.x0 = false;
                    l8dVar.type.verifiedFirebase = true;
                    final boolean z = this.e;
                    nm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            switch (r1) {
                                case 0:
                                    kp6Var.F1(bundle, l8dVar, z);
                                    return;
                                default:
                                    kp6Var.F1(bundle, l8dVar, z);
                                    return;
                            }
                        }
                    });
                    return;
                }
                kp6Var.getClass();
                ug4.b("{PLAYINTEGRITY_REQUESTFIREBASESMS_FALSE} Resend firebase sms because auth.requestFirebaseSms = false");
                kp6Var.Y1(bundle, l8dVar, "PLAYINTEGRITY_REQUESTFIREBASESMS_FALSE");
                return;
            default:
                boolean d2 = mob.d(psbVar, tLObject);
                final kp6 kp6Var2 = this.b;
                final l8d l8dVar2 = this.c;
                final Bundle bundle2 = this.d;
                if (d2) {
                    kp6Var2.O1(false, true);
                    kp6Var2.x0 = false;
                    l8dVar2.type.verifiedFirebase = true;
                    final boolean z2 = this.e;
                    nm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            switch (r1) {
                                case 0:
                                    kp6Var2.F1(bundle2, l8dVar2, z2);
                                    return;
                                default:
                                    kp6Var2.F1(bundle2, l8dVar2, z2);
                                    return;
                            }
                        }
                    });
                    return;
                }
                kp6Var2.getClass();
                ug4.b("{SAFETYNET_REQUESTFIREBASESMS_FALSE} Resend firebase sms because auth.requestFirebaseSms = false");
                kp6Var2.Y1(bundle2, l8dVar2, "SAFETYNET_REQUESTFIREBASESMS_FALSE");
                return;
        }
    }
}
