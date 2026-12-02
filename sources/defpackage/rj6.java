package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rj6 implements Runnable {
    public final byte a = 0;
    public final uj6 b;
    public final TLRPC.TL_error c;
    public final Bundle d;
    public final TLObject e;

    public rj6(uj6 uj6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = uj6Var;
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
        uj6 uj6Var = this.b;
        switch (b) {
            case 0:
                sl6 sl6Var = uj6Var.b0;
                uj6Var.N = false;
                uj6Var.w.invalidate();
                if (tLObject != null) {
                    uj6Var.T = bundle;
                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject;
                    uj6Var.U = tL_auth_sentCode;
                    sl6Var.q1(bundle, tL_auth_sentCode, true);
                    return;
                } else if (tL_error != null && (str = tL_error.text) != null) {
                    if (str.contains("PHONE_NUMBER_INVALID")) {
                        sl6Var.z1(pf6.M0(2131745785, null), pf6.M0(2131748925, null));
                        return;
                    } else if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            uj6Var.c(true);
                            sl6Var.J1(0, true, null, true);
                            sl6Var.z1(pf6.M0(2131745785, null), pf6.M0(2131751978, null));
                            return;
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            sl6Var.z1(pf6.M0(2131745785, null), pf6.M0(2131750639, null));
                            return;
                        } else if (tL_error.code != -1000) {
                            String M0 = pf6.M0(2131745785, null);
                            sl6Var.z1(M0, pf6.M0(2131751062, null) + "\n" + tL_error.text);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        sl6Var.z1(pf6.M0(2131745785, null), pf6.M0(2131748929, null));
                        return;
                    }
                } else {
                    return;
                }
            default:
                sl6 sl6Var2 = uj6Var.b0;
                uj6Var.S = false;
                if (tL_error == null) {
                    sl6Var2.q1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            sl6Var2.z1(pf6.M0(2131745785, null), pf6.M0(2131748925, null));
                        } else if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                            if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                uj6Var.c(true);
                                sl6Var2.J1(0, true, null, true);
                                sl6Var2.z1(pf6.M0(2131745785, null), pf6.M0(2131751978, null));
                            } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                sl6Var2.z1(pf6.M0(2131745785, null), pf6.M0(2131750639, null));
                            } else if (tL_error.code != -1000) {
                                String M02 = pf6.M0(2131745785, null);
                                sl6Var2.z1(M02, pf6.M0(2131751062, null) + "\n" + tL_error.text);
                            }
                        } else {
                            sl6Var2.z1(pf6.M0(2131745785, null), pf6.M0(2131748929, null));
                        }
                    }
                }
                sl6Var2.y1(false, true);
                return;
        }
    }

    public rj6(uj6 uj6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = uj6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
