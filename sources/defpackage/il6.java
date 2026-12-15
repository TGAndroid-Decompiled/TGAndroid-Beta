package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class il6 implements RequestDelegate {
    public final byte a;
    public final ko6 b;
    public final TLRPC.auth_SentCode c;
    public final Bundle d;
    public final boolean e;

    public il6(byte b, ko6 ko6Var, Bundle bundle, TLRPC.auth_SentCode auth_sentcode, boolean z) {
        this.a = b;
        this.b = ko6Var;
        this.c = auth_sentcode;
        this.d = bundle;
        this.e = z;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                boolean z = tLObject instanceof TLRPC.TL_boolTrue;
                final ko6 ko6Var = this.b;
                final TLRPC.auth_SentCode auth_sentcode = this.c;
                final Bundle bundle = this.d;
                if (z) {
                    ko6Var.z1(false, true);
                    ko6Var.t0 = false;
                    auth_sentcode.type.verifiedFirebase = true;
                    final boolean z2 = this.e;
                    bm.f3(new Runnable() {
                        @Override
                        public final void run() {
                            switch (r1) {
                                case 0:
                                    ko6Var.r1(bundle, auth_sentcode, z2);
                                    return;
                                default:
                                    ko6Var.r1(bundle, auth_sentcode, z2);
                                    return;
                            }
                        }
                    });
                    return;
                }
                ko6Var.getClass();
                bg4.b("{SAFETYNET_REQUESTFIREBASESMS_FALSE} Resend firebase sms because auth.requestFirebaseSms = false");
                ko6Var.J1(bundle, auth_sentcode, "SAFETYNET_REQUESTFIREBASESMS_FALSE");
                return;
            default:
                boolean z3 = tLObject instanceof TLRPC.TL_boolTrue;
                final ko6 ko6Var2 = this.b;
                final TLRPC.auth_SentCode auth_sentcode2 = this.c;
                final Bundle bundle2 = this.d;
                if (z3) {
                    ko6Var2.z1(false, true);
                    ko6Var2.t0 = false;
                    auth_sentcode2.type.verifiedFirebase = true;
                    final boolean z4 = this.e;
                    bm.f3(new Runnable() {
                        @Override
                        public final void run() {
                            switch (r1) {
                                case 0:
                                    ko6Var2.r1(bundle2, auth_sentcode2, z4);
                                    return;
                                default:
                                    ko6Var2.r1(bundle2, auth_sentcode2, z4);
                                    return;
                            }
                        }
                    });
                    return;
                }
                ko6Var2.getClass();
                bg4.b("{PLAYINTEGRITY_REQUESTFIREBASESMS_FALSE} Resend firebase sms because auth.requestFirebaseSms = false");
                ko6Var2.J1(bundle2, auth_sentcode2, "PLAYINTEGRITY_REQUESTFIREBASESMS_FALSE");
                return;
        }
    }
}
