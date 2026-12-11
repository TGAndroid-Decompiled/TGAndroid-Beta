package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ll6 implements Runnable {
    public final byte a = 0;
    public final ol6 b;
    public final TLRPC.TL_error c;
    public final Bundle d;
    public final TLObject e;

    public ll6(ol6 ol6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = ol6Var;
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
        ol6 ol6Var = this.b;
        switch (b) {
            case 0:
                nn6 nn6Var = ol6Var.b0;
                ol6Var.N = false;
                ol6Var.w.invalidate();
                if (tLObject != null) {
                    ol6Var.T = bundle;
                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject;
                    ol6Var.U = tL_auth_sentCode;
                    nn6Var.r1(bundle, tL_auth_sentCode, true);
                    return;
                } else if (tL_error != null && (str = tL_error.text) != null) {
                    if (str.contains("PHONE_NUMBER_INVALID")) {
                        nn6Var.A1(jh6.M0(2131745726, null), jh6.M0(2131748909, null));
                        return;
                    } else if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            ol6Var.c(true);
                            nn6Var.L1(0, true, null, true);
                            nn6Var.A1(jh6.M0(2131745726, null), jh6.M0(2131751980, null));
                            return;
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            nn6Var.A1(jh6.M0(2131745726, null), jh6.M0(2131750641, null));
                            return;
                        } else if (tL_error.code != -1000) {
                            String M0 = jh6.M0(2131745726, null);
                            nn6Var.A1(M0, jh6.M0(2131751064, null) + "\n" + tL_error.text);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        nn6Var.A1(jh6.M0(2131745726, null), jh6.M0(2131748913, null));
                        return;
                    }
                } else {
                    return;
                }
            default:
                nn6 nn6Var2 = ol6Var.b0;
                ol6Var.S = false;
                if (tL_error == null) {
                    nn6Var2.r1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            nn6Var2.A1(jh6.M0(2131745726, null), jh6.M0(2131748909, null));
                        } else if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                            if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                ol6Var.c(true);
                                nn6Var2.L1(0, true, null, true);
                                nn6Var2.A1(jh6.M0(2131745726, null), jh6.M0(2131751980, null));
                            } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                nn6Var2.A1(jh6.M0(2131745726, null), jh6.M0(2131750641, null));
                            } else if (tL_error.code != -1000) {
                                String M02 = jh6.M0(2131745726, null);
                                nn6Var2.A1(M02, jh6.M0(2131751064, null) + "\n" + tL_error.text);
                            }
                        } else {
                            nn6Var2.A1(jh6.M0(2131745726, null), jh6.M0(2131748913, null));
                        }
                    }
                }
                nn6Var2.z1(false, true);
                return;
        }
    }

    public ll6(ol6 ol6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = ol6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
