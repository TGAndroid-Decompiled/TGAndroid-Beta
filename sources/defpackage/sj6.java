package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sj6 implements Runnable {
    public final byte a = 0;
    public final vj6 b;
    public final TLRPC.TL_error c;
    public final Bundle d;
    public final TLObject e;

    public sj6(vj6 vj6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = vj6Var;
        this.e = tLObject;
        this.d = bundle;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        TLObject tLObject = this.e;
        Bundle bundle = this.d;
        TLRPC.TL_error tL_error = this.c;
        vj6 vj6Var = this.b;
        switch (b) {
            case 0:
                tl6 tl6Var = vj6Var.b0;
                vj6Var.N = false;
                vj6Var.w.invalidate();
                if (tLObject != null) {
                    vj6Var.T = bundle;
                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject;
                    vj6Var.U = tL_auth_sentCode;
                    tl6Var.q1(bundle, tL_auth_sentCode, true);
                    return;
                } else if (tL_error != null && (str = tL_error.text) != null) {
                    if (str.contains("PHONE_NUMBER_INVALID")) {
                        tl6Var.z1(qf6.M0(2131745783, null), qf6.M0(2131748925, null));
                        return;
                    } else if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            vj6Var.c(true);
                            tl6Var.J1(0, true, null, true);
                            tl6Var.z1(qf6.M0(2131745783, null), qf6.M0(2131751978, null));
                            return;
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            tl6Var.z1(qf6.M0(2131745783, null), qf6.M0(2131750639, null));
                            return;
                        } else if (tL_error.code != -1000) {
                            String M0 = qf6.M0(2131745783, null);
                            tl6Var.z1(M0, qf6.M0(2131751062, null) + "\n" + tL_error.text);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        tl6Var.z1(qf6.M0(2131745783, null), qf6.M0(2131748929, null));
                        return;
                    }
                } else {
                    return;
                }
            default:
                tl6 tl6Var2 = vj6Var.b0;
                vj6Var.S = false;
                if (tL_error == null) {
                    tl6Var2.q1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            tl6Var2.z1(qf6.M0(2131745783, null), qf6.M0(2131748925, null));
                        } else if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                            if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                vj6Var.c(true);
                                tl6Var2.J1(0, true, null, true);
                                tl6Var2.z1(qf6.M0(2131745783, null), qf6.M0(2131751978, null));
                            } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                tl6Var2.z1(qf6.M0(2131745783, null), qf6.M0(2131750639, null));
                            } else if (tL_error.code != -1000) {
                                String M02 = qf6.M0(2131745783, null);
                                tl6Var2.z1(M02, qf6.M0(2131751062, null) + "\n" + tL_error.text);
                            }
                        } else {
                            tl6Var2.z1(qf6.M0(2131745783, null), qf6.M0(2131748929, null));
                        }
                    }
                }
                tl6Var2.y1(false, true);
                return;
        }
    }

    public sj6(vj6 vj6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = vj6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
