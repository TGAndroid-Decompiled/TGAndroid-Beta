package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ck6 implements Runnable {
    public final byte a = 0;
    public final fk6 b;
    public final TLRPC.TL_error c;
    public final Bundle d;
    public final TLObject e;

    public ck6(fk6 fk6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = fk6Var;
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
        fk6 fk6Var = this.b;
        switch (b) {
            case 0:
                dm6 dm6Var = fk6Var.b0;
                fk6Var.N = false;
                fk6Var.w.invalidate();
                if (tLObject != null) {
                    fk6Var.T = bundle;
                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject;
                    fk6Var.U = tL_auth_sentCode;
                    dm6Var.q1(bundle, tL_auth_sentCode, true);
                    return;
                } else if (tL_error != null && (str = tL_error.text) != null) {
                    if (str.contains("PHONE_NUMBER_INVALID")) {
                        dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131748925, null));
                        return;
                    } else if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            fk6Var.c(true);
                            dm6Var.J1(0, true, null, true);
                            dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131751978, null));
                            return;
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131750639, null));
                            return;
                        } else if (tL_error.code != -1000) {
                            String M0 = ag6.M0(2131745742, null);
                            dm6Var.z1(M0, ag6.M0(2131751062, null) + "\n" + tL_error.text);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        dm6Var.z1(ag6.M0(2131745742, null), ag6.M0(2131748929, null));
                        return;
                    }
                } else {
                    return;
                }
            default:
                dm6 dm6Var2 = fk6Var.b0;
                fk6Var.S = false;
                if (tL_error == null) {
                    dm6Var2.q1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            dm6Var2.z1(ag6.M0(2131745742, null), ag6.M0(2131748925, null));
                        } else if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                            if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                fk6Var.c(true);
                                dm6Var2.J1(0, true, null, true);
                                dm6Var2.z1(ag6.M0(2131745742, null), ag6.M0(2131751978, null));
                            } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                dm6Var2.z1(ag6.M0(2131745742, null), ag6.M0(2131750639, null));
                            } else if (tL_error.code != -1000) {
                                String M02 = ag6.M0(2131745742, null);
                                dm6Var2.z1(M02, ag6.M0(2131751062, null) + "\n" + tL_error.text);
                            }
                        } else {
                            dm6Var2.z1(ag6.M0(2131745742, null), ag6.M0(2131748929, null));
                        }
                    }
                }
                dm6Var2.y1(false, true);
                return;
        }
    }

    public ck6(fk6 fk6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = fk6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
