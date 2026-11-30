package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ug6 implements Runnable {
    public final byte a = 0;
    public final xg6 b;
    public final TLRPC.TL_error c;
    public final Bundle d;
    public final TLObject e;

    public ug6(xg6 xg6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = xg6Var;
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
        xg6 xg6Var = this.b;
        switch (b) {
            case 0:
                vi6 vi6Var = xg6Var.b0;
                xg6Var.N = false;
                xg6Var.w.invalidate();
                if (tLObject != null) {
                    xg6Var.T = bundle;
                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject;
                    xg6Var.U = tL_auth_sentCode;
                    vi6Var.p1(bundle, tL_auth_sentCode, true);
                    return;
                } else if (tL_error != null && (str = tL_error.text) != null) {
                    if (str.contains("PHONE_NUMBER_INVALID")) {
                        vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131748925, null));
                        return;
                    } else if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            xg6Var.c(true);
                            vi6Var.I1(0, true, null, true);
                            vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131751978, null));
                            return;
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131750639, null));
                            return;
                        } else if (tL_error.code != -1000) {
                            String M0 = sc6.M0(2131745790, null);
                            vi6Var.y1(M0, sc6.M0(2131751062, null) + "\n" + tL_error.text);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131748929, null));
                        return;
                    }
                } else {
                    return;
                }
            default:
                vi6 vi6Var2 = xg6Var.b0;
                xg6Var.S = false;
                if (tL_error == null) {
                    vi6Var2.p1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            vi6Var2.y1(sc6.M0(2131745790, null), sc6.M0(2131748925, null));
                        } else if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                            if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                xg6Var.c(true);
                                vi6Var2.I1(0, true, null, true);
                                vi6Var2.y1(sc6.M0(2131745790, null), sc6.M0(2131751978, null));
                            } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                vi6Var2.y1(sc6.M0(2131745790, null), sc6.M0(2131750639, null));
                            } else if (tL_error.code != -1000) {
                                String M02 = sc6.M0(2131745790, null);
                                vi6Var2.y1(M02, sc6.M0(2131751062, null) + "\n" + tL_error.text);
                            }
                        } else {
                            vi6Var2.y1(sc6.M0(2131745790, null), sc6.M0(2131748929, null));
                        }
                    }
                }
                vi6Var2.x1(false, true);
                return;
        }
    }

    public ug6(xg6 xg6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = xg6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
