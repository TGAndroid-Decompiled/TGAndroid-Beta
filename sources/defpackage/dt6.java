package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class dt6 implements Runnable {
    public final byte a = 0;
    public final ft6 b;
    public final TLRPC.TL_error c;
    public final Bundle d;
    public final TLObject e;

    public dt6(ft6 ft6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = ft6Var;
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
        ft6 ft6Var = this.b;
        switch (b) {
            case 0:
                ev6 ev6Var = ft6Var.e0;
                ft6Var.Q = false;
                ft6Var.w.invalidate();
                if (tLObject != null) {
                    ft6Var.W = bundle;
                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject;
                    ft6Var.a0 = tL_auth_sentCode;
                    ev6Var.F1(bundle, tL_auth_sentCode, true);
                    return;
                } else if (tL_error != null && (str = tL_error.text) != null) {
                    if (str.contains("PHONE_NUMBER_INVALID")) {
                        ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131748818, null));
                        return;
                    } else if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            ft6Var.c(true);
                            ev6Var.a2(0, true, null, true);
                            ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131751944, null));
                            return;
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131750605, null));
                            return;
                        } else if (tL_error.code != -1000) {
                            String M0 = xo6.M0(2131745629, null);
                            ev6Var.P1(M0, xo6.M0(2131751028, null) + "\n" + tL_error.text);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        ev6Var.P1(xo6.M0(2131745629, null), xo6.M0(2131748822, null));
                        return;
                    }
                } else {
                    return;
                }
            default:
                ev6 ev6Var2 = ft6Var.e0;
                ft6Var.V = false;
                if (tL_error == null) {
                    ev6Var2.F1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            ev6Var2.P1(xo6.M0(2131745629, null), xo6.M0(2131748818, null));
                        } else if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                            if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                ft6Var.c(true);
                                ev6Var2.a2(0, true, null, true);
                                ev6Var2.P1(xo6.M0(2131745629, null), xo6.M0(2131751944, null));
                            } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                ev6Var2.P1(xo6.M0(2131745629, null), xo6.M0(2131750605, null));
                            } else if (tL_error.code != -1000) {
                                String M02 = xo6.M0(2131745629, null);
                                ev6Var2.P1(M02, xo6.M0(2131751028, null) + "\n" + tL_error.text);
                            }
                        } else {
                            ev6Var2.P1(xo6.M0(2131745629, null), xo6.M0(2131748822, null));
                        }
                    }
                }
                ev6Var2.O1(false, true);
                return;
        }
    }

    public dt6(ft6 ft6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = ft6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
