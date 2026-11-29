package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qh6 implements Runnable {
    public final byte a = 0;
    public final th6 b;
    public final TLRPC.TL_error c;
    public final Bundle d;
    public final TLObject e;

    public qh6(th6 th6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = th6Var;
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
        th6 th6Var = this.b;
        switch (b) {
            case 0:
                rj6 rj6Var = th6Var.b0;
                th6Var.N = false;
                th6Var.w.invalidate();
                if (tLObject != null) {
                    th6Var.T = bundle;
                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject;
                    th6Var.U = tL_auth_sentCode;
                    rj6Var.q1(bundle, tL_auth_sentCode, true);
                    return;
                } else if (tL_error != null && (str = tL_error.text) != null) {
                    if (str.contains("PHONE_NUMBER_INVALID")) {
                        rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131748901, null));
                        return;
                    } else if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            th6Var.c(true);
                            rj6Var.J1(0, true, null, true);
                            rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131751954, null));
                            return;
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131750615, null));
                            return;
                        } else if (tL_error.code != -1000) {
                            String M0 = nd6.M0(2131745766, null);
                            rj6Var.z1(M0, nd6.M0(2131751038, null) + "\n" + tL_error.text);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        rj6Var.z1(nd6.M0(2131745766, null), nd6.M0(2131748905, null));
                        return;
                    }
                } else {
                    return;
                }
            default:
                rj6 rj6Var2 = th6Var.b0;
                th6Var.S = false;
                if (tL_error == null) {
                    rj6Var2.q1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            rj6Var2.z1(nd6.M0(2131745766, null), nd6.M0(2131748901, null));
                        } else if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                            if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                th6Var.c(true);
                                rj6Var2.J1(0, true, null, true);
                                rj6Var2.z1(nd6.M0(2131745766, null), nd6.M0(2131751954, null));
                            } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                rj6Var2.z1(nd6.M0(2131745766, null), nd6.M0(2131750615, null));
                            } else if (tL_error.code != -1000) {
                                String M02 = nd6.M0(2131745766, null);
                                rj6Var2.z1(M02, nd6.M0(2131751038, null) + "\n" + tL_error.text);
                            }
                        } else {
                            rj6Var2.z1(nd6.M0(2131745766, null), nd6.M0(2131748905, null));
                        }
                    }
                }
                rj6Var2.y1(false, true);
                return;
        }
    }

    public qh6(th6 th6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = th6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
