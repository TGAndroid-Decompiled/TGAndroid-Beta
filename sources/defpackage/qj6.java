package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qj6 implements Runnable {
    public final byte a = 0;
    public final tj6 b;
    public final TLRPC.TL_error c;
    public final Bundle d;
    public final TLObject e;

    public qj6(tj6 tj6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = tj6Var;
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
        tj6 tj6Var = this.b;
        switch (b) {
            case 0:
                rl6 rl6Var = tj6Var.b0;
                tj6Var.N = false;
                tj6Var.w.invalidate();
                if (tLObject != null) {
                    tj6Var.T = bundle;
                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject;
                    tj6Var.U = tL_auth_sentCode;
                    rl6Var.q1(bundle, tL_auth_sentCode, true);
                    return;
                } else if (tL_error != null && (str = tL_error.text) != null) {
                    if (str.contains("PHONE_NUMBER_INVALID")) {
                        rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131748925, null));
                        return;
                    } else if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            tj6Var.c(true);
                            rl6Var.J1(0, true, null, true);
                            rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131751978, null));
                            return;
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131750639, null));
                            return;
                        } else if (tL_error.code != -1000) {
                            String M0 = of6.M0(2131745785, null);
                            rl6Var.z1(M0, of6.M0(2131751062, null) + "\n" + tL_error.text);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        rl6Var.z1(of6.M0(2131745785, null), of6.M0(2131748929, null));
                        return;
                    }
                } else {
                    return;
                }
            default:
                rl6 rl6Var2 = tj6Var.b0;
                tj6Var.S = false;
                if (tL_error == null) {
                    rl6Var2.q1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            rl6Var2.z1(of6.M0(2131745785, null), of6.M0(2131748925, null));
                        } else if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                            if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                tj6Var.c(true);
                                rl6Var2.J1(0, true, null, true);
                                rl6Var2.z1(of6.M0(2131745785, null), of6.M0(2131751978, null));
                            } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                rl6Var2.z1(of6.M0(2131745785, null), of6.M0(2131750639, null));
                            } else if (tL_error.code != -1000) {
                                String M02 = of6.M0(2131745785, null);
                                rl6Var2.z1(M02, of6.M0(2131751062, null) + "\n" + tL_error.text);
                            }
                        } else {
                            rl6Var2.z1(of6.M0(2131745785, null), of6.M0(2131748929, null));
                        }
                    }
                }
                rl6Var2.y1(false, true);
                return;
        }
    }

    public qj6(tj6 tj6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = tj6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
