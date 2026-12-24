package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class an6 implements Runnable {
    public final byte a = 0;
    public final cn6 b;
    public final TLRPC.TL_error c;
    public final Bundle d;
    public final TLObject e;

    public an6(cn6 cn6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = cn6Var;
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
        cn6 cn6Var = this.b;
        switch (b) {
            case 0:
                cp6 cp6Var = cn6Var.b0;
                cn6Var.N = false;
                cn6Var.w.invalidate();
                if (tLObject != null) {
                    cn6Var.T = bundle;
                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject;
                    cn6Var.U = tL_auth_sentCode;
                    cp6Var.y1(bundle, tL_auth_sentCode, true);
                    return;
                } else if (tL_error != null && (str = tL_error.text) != null) {
                    if (str.contains("PHONE_NUMBER_INVALID")) {
                        cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131748851, null));
                        return;
                    } else if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            cn6Var.c(true);
                            cp6Var.T1(0, true, null, true);
                            cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131751977, null));
                            return;
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131750638, null));
                            return;
                        } else if (tL_error.code != -1000) {
                            String M0 = wi6.M0(2131745660, null);
                            cp6Var.I1(M0, wi6.M0(2131751061, null) + "\n" + tL_error.text);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131748855, null));
                        return;
                    }
                } else {
                    return;
                }
            default:
                cp6 cp6Var2 = cn6Var.b0;
                cn6Var.S = false;
                if (tL_error == null) {
                    cp6Var2.y1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            cp6Var2.I1(wi6.M0(2131745660, null), wi6.M0(2131748851, null));
                        } else if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                            if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                cn6Var.c(true);
                                cp6Var2.T1(0, true, null, true);
                                cp6Var2.I1(wi6.M0(2131745660, null), wi6.M0(2131751977, null));
                            } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                cp6Var2.I1(wi6.M0(2131745660, null), wi6.M0(2131750638, null));
                            } else if (tL_error.code != -1000) {
                                String M02 = wi6.M0(2131745660, null);
                                cp6Var2.I1(M02, wi6.M0(2131751061, null) + "\n" + tL_error.text);
                            }
                        } else {
                            cp6Var2.I1(wi6.M0(2131745660, null), wi6.M0(2131748855, null));
                        }
                    }
                }
                cp6Var2.H1(false, true);
                return;
        }
    }

    public an6(cn6 cn6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = cn6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
