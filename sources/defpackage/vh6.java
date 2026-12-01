package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class vh6 implements RequestDelegate {
    public final byte a;
    public final xk6 b;
    public final TLRPC.auth_SentCode c;
    public final Bundle d;
    public final boolean e;

    public vh6(byte b, xk6 xk6Var, Bundle bundle, TLRPC.auth_SentCode auth_sentcode, boolean z) {
        this.a = b;
        this.b = xk6Var;
        this.c = auth_sentcode;
        this.d = bundle;
        this.e = z;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                boolean z = tLObject instanceof TLRPC.TL_boolTrue;
                final xk6 xk6Var = this.b;
                final TLRPC.auth_SentCode auth_sentcode = this.c;
                final Bundle bundle = this.d;
                if (z) {
                    xk6Var.y1(false, true);
                    xk6Var.r0 = false;
                    auth_sentcode.type.verifiedFirebase = true;
                    final boolean z2 = this.e;
                    gl.d3(new Runnable() {
                        @Override
                        public final void run() {
                            switch (r1) {
                                case 0:
                                    xk6Var.q1(bundle, auth_sentcode, z2);
                                    return;
                                default:
                                    xk6Var.q1(bundle, auth_sentcode, z2);
                                    return;
                            }
                        }
                    });
                    return;
                }
                xk6Var.getClass();
                zd4.b("{SAFETYNET_REQUESTFIREBASESMS_FALSE} Resend firebase sms because auth.requestFirebaseSms = false");
                xk6Var.H1(bundle, auth_sentcode, "SAFETYNET_REQUESTFIREBASESMS_FALSE");
                return;
            default:
                boolean z3 = tLObject instanceof TLRPC.TL_boolTrue;
                final xk6 xk6Var2 = this.b;
                final TLRPC.auth_SentCode auth_sentcode2 = this.c;
                final Bundle bundle2 = this.d;
                if (z3) {
                    xk6Var2.y1(false, true);
                    xk6Var2.r0 = false;
                    auth_sentcode2.type.verifiedFirebase = true;
                    final boolean z4 = this.e;
                    gl.d3(new Runnable() {
                        @Override
                        public final void run() {
                            switch (r1) {
                                case 0:
                                    xk6Var2.q1(bundle2, auth_sentcode2, z4);
                                    return;
                                default:
                                    xk6Var2.q1(bundle2, auth_sentcode2, z4);
                                    return;
                            }
                        }
                    });
                    return;
                }
                xk6Var2.getClass();
                zd4.b("{PLAYINTEGRITY_REQUESTFIREBASESMS_FALSE} Resend firebase sms because auth.requestFirebaseSms = false");
                xk6Var2.H1(bundle2, auth_sentcode2, "PLAYINTEGRITY_REQUESTFIREBASESMS_FALSE");
                return;
        }
    }
}
