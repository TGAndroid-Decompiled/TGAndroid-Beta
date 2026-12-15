package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hm6 implements Runnable {
    public final byte a = 0;
    public final km6 b;
    public final TLRPC.TL_error c;
    public final Bundle d;
    public final TLObject e;

    public hm6(km6 km6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = km6Var;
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
        km6 km6Var = this.b;
        switch (b) {
            case 0:
                io6 io6Var = km6Var.b0;
                km6Var.N = false;
                km6Var.w.invalidate();
                if (tLObject != null) {
                    km6Var.T = bundle;
                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject;
                    km6Var.U = tL_auth_sentCode;
                    io6Var.r1(bundle, tL_auth_sentCode, true);
                    return;
                } else if (tL_error != null && (str = tL_error.text) != null) {
                    if (str.contains("PHONE_NUMBER_INVALID")) {
                        io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131748900, null));
                        return;
                    } else if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            km6Var.c(true);
                            io6Var.L1(0, true, null, true);
                            io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131751980, null));
                            return;
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131750641, null));
                            return;
                        } else if (tL_error.code != -1000) {
                            String M0 = fi6.M0(2131745710, null);
                            io6Var.A1(M0, fi6.M0(2131751064, null) + "\n" + tL_error.text);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        io6Var.A1(fi6.M0(2131745710, null), fi6.M0(2131748904, null));
                        return;
                    }
                } else {
                    return;
                }
            default:
                io6 io6Var2 = km6Var.b0;
                km6Var.S = false;
                if (tL_error == null) {
                    io6Var2.r1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            io6Var2.A1(fi6.M0(2131745710, null), fi6.M0(2131748900, null));
                        } else if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                            if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                km6Var.c(true);
                                io6Var2.L1(0, true, null, true);
                                io6Var2.A1(fi6.M0(2131745710, null), fi6.M0(2131751980, null));
                            } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                io6Var2.A1(fi6.M0(2131745710, null), fi6.M0(2131750641, null));
                            } else if (tL_error.code != -1000) {
                                String M02 = fi6.M0(2131745710, null);
                                io6Var2.A1(M02, fi6.M0(2131751064, null) + "\n" + tL_error.text);
                            }
                        } else {
                            io6Var2.A1(fi6.M0(2131745710, null), fi6.M0(2131748904, null));
                        }
                    }
                }
                io6Var2.z1(false, true);
                return;
        }
    }

    public hm6(km6 km6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = km6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
