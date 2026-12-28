package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ll6 implements RequestDelegate {
    public final byte a;
    public final po6 b;
    public final r5d c;
    public final Bundle d;
    public final boolean e;

    public ll6(byte b, po6 po6Var, r5d r5dVar, Bundle bundle, boolean z) {
        this.a = b;
        this.b = po6Var;
        this.c = r5dVar;
        this.d = bundle;
        this.e = z;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        hqb hqbVar = hqb.boolTrue;
        switch (b) {
            case 0:
                boolean d = emb.d(hqbVar, tLObject);
                final po6 po6Var = this.b;
                final r5d r5dVar = this.c;
                final Bundle bundle = this.d;
                if (d) {
                    po6Var.O1(false, true);
                    po6Var.x0 = false;
                    r5dVar.type.verifiedFirebase = true;
                    final boolean z = this.e;
                    nm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            switch (r1) {
                                case 0:
                                    po6Var.F1(bundle, r5dVar, z);
                                    return;
                                default:
                                    po6Var.F1(bundle, r5dVar, z);
                                    return;
                            }
                        }
                    });
                    return;
                }
                po6Var.getClass();
                tg4.b("{PLAYINTEGRITY_REQUESTFIREBASESMS_FALSE} Resend firebase sms because auth.requestFirebaseSms = false");
                po6Var.Y1(bundle, r5dVar, "PLAYINTEGRITY_REQUESTFIREBASESMS_FALSE");
                return;
            default:
                boolean d2 = emb.d(hqbVar, tLObject);
                final po6 po6Var2 = this.b;
                final r5d r5dVar2 = this.c;
                final Bundle bundle2 = this.d;
                if (d2) {
                    po6Var2.O1(false, true);
                    po6Var2.x0 = false;
                    r5dVar2.type.verifiedFirebase = true;
                    final boolean z2 = this.e;
                    nm.h3(new Runnable() {
                        @Override
                        public final void run() {
                            switch (r1) {
                                case 0:
                                    po6Var2.F1(bundle2, r5dVar2, z2);
                                    return;
                                default:
                                    po6Var2.F1(bundle2, r5dVar2, z2);
                                    return;
                            }
                        }
                    });
                    return;
                }
                po6Var2.getClass();
                tg4.b("{SAFETYNET_REQUESTFIREBASESMS_FALSE} Resend firebase sms because auth.requestFirebaseSms = false");
                po6Var2.Y1(bundle2, r5dVar2, "SAFETYNET_REQUESTFIREBASESMS_FALSE");
                return;
        }
    }
}
