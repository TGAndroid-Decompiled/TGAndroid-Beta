package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rr6 implements Runnable {
    public final byte a = 0;
    public final ur6 b;
    public final TLRPC.TL_error c;
    public final Bundle d;
    public final TLObject e;

    public rr6(ur6 ur6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = ur6Var;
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
        ur6 ur6Var = this.b;
        switch (b) {
            case 0:
                ut6 ut6Var = ur6Var.e0;
                ur6Var.Q = false;
                ur6Var.w.invalidate();
                if (tLObject != null) {
                    ur6Var.W = bundle;
                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject;
                    ur6Var.a0 = tL_auth_sentCode;
                    ut6Var.y1(bundle, tL_auth_sentCode, true);
                    return;
                } else if (tL_error != null && (str = tL_error.text) != null) {
                    if (str.contains("PHONE_NUMBER_INVALID")) {
                        ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131748864, null));
                        return;
                    } else if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            ur6Var.c(true);
                            ut6Var.S1(0, true, null, true);
                            ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131751980, null));
                            return;
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131750641, null));
                            return;
                        } else if (tL_error.code != -1000) {
                            String M0 = on6.M0(2131745674, null);
                            ut6Var.H1(M0, on6.M0(2131751064, null) + "\n" + tL_error.text);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        ut6Var.H1(on6.M0(2131745674, null), on6.M0(2131748868, null));
                        return;
                    }
                } else {
                    return;
                }
            default:
                ut6 ut6Var2 = ur6Var.e0;
                ur6Var.V = false;
                if (tL_error == null) {
                    ut6Var2.y1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            ut6Var2.H1(on6.M0(2131745674, null), on6.M0(2131748864, null));
                        } else if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                            if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                ur6Var.c(true);
                                ut6Var2.S1(0, true, null, true);
                                ut6Var2.H1(on6.M0(2131745674, null), on6.M0(2131751980, null));
                            } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                ut6Var2.H1(on6.M0(2131745674, null), on6.M0(2131750641, null));
                            } else if (tL_error.code != -1000) {
                                String M02 = on6.M0(2131745674, null);
                                ut6Var2.H1(M02, on6.M0(2131751064, null) + "\n" + tL_error.text);
                            }
                        } else {
                            ut6Var2.H1(on6.M0(2131745674, null), on6.M0(2131748868, null));
                        }
                    }
                }
                ut6Var2.G1(false, true);
                return;
        }
    }

    public rr6(ur6 ur6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = ur6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
