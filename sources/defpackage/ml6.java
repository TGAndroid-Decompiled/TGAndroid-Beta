package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ml6 implements Runnable {
    public final byte a = 0;
    public final pl6 b;
    public final TLRPC.TL_error c;
    public final Bundle d;
    public final TLObject e;

    public ml6(pl6 pl6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = pl6Var;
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
        pl6 pl6Var = this.b;
        switch (b) {
            case 0:
                nn6 nn6Var = pl6Var.b0;
                pl6Var.N = false;
                pl6Var.w.invalidate();
                if (tLObject != null) {
                    pl6Var.T = bundle;
                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject;
                    pl6Var.U = tL_auth_sentCode;
                    nn6Var.q1(bundle, tL_auth_sentCode, true);
                    return;
                } else if (tL_error != null && (str = tL_error.text) != null) {
                    if (str.contains("PHONE_NUMBER_INVALID")) {
                        nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131748917, null));
                        return;
                    } else if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            pl6Var.c(true);
                            nn6Var.K1(0, true, null, true);
                            nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131751979, null));
                            return;
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131750640, null));
                            return;
                        } else if (tL_error.code != -1000) {
                            String M0 = kh6.M0(2131745734, null);
                            nn6Var.z1(M0, kh6.M0(2131751063, null) + "\n" + tL_error.text);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131748921, null));
                        return;
                    }
                } else {
                    return;
                }
            default:
                nn6 nn6Var2 = pl6Var.b0;
                pl6Var.S = false;
                if (tL_error == null) {
                    nn6Var2.q1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            nn6Var2.z1(kh6.M0(2131745734, null), kh6.M0(2131748917, null));
                        } else if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                            if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                pl6Var.c(true);
                                nn6Var2.K1(0, true, null, true);
                                nn6Var2.z1(kh6.M0(2131745734, null), kh6.M0(2131751979, null));
                            } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                nn6Var2.z1(kh6.M0(2131745734, null), kh6.M0(2131750640, null));
                            } else if (tL_error.code != -1000) {
                                String M02 = kh6.M0(2131745734, null);
                                nn6Var2.z1(M02, kh6.M0(2131751063, null) + "\n" + tL_error.text);
                            }
                        } else {
                            nn6Var2.z1(kh6.M0(2131745734, null), kh6.M0(2131748921, null));
                        }
                    }
                }
                nn6Var2.y1(false, true);
                return;
        }
    }

    public ml6(pl6 pl6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = pl6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
