package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class om6 implements Runnable {
    public final byte a = 0;
    public final qm6 b;
    public final TLRPC.TL_error c;
    public final Bundle d;
    public final TLObject e;

    public om6(qm6 qm6Var, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error) {
        this.b = qm6Var;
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
        qm6 qm6Var = this.b;
        switch (b) {
            case 0:
                po6 po6Var = qm6Var.e0;
                qm6Var.Q = false;
                qm6Var.w.invalidate();
                if (tLObject != null) {
                    qm6Var.W = bundle;
                    e6d e6dVar = (e6d) tLObject;
                    qm6Var.a0 = e6dVar;
                    po6Var.F1(bundle, e6dVar, true);
                    return;
                } else if (tL_error != null && (str = tL_error.text) != null) {
                    if (str.contains("PHONE_NUMBER_INVALID")) {
                        po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131748821, null));
                        return;
                    } else if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                        if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                            qm6Var.c(true);
                            po6Var.a2(0, true, null, true);
                            po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131751944, null));
                            return;
                        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                            po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131750605, null));
                            return;
                        } else if (tL_error.code != -1000) {
                            String M0 = ki6.M0(2131745632, null);
                            po6Var.P1(M0, ki6.M0(2131751028, null) + "\n" + tL_error.text);
                            return;
                        } else {
                            return;
                        }
                    } else {
                        po6Var.P1(ki6.M0(2131745632, null), ki6.M0(2131748825, null));
                        return;
                    }
                } else {
                    return;
                }
            default:
                po6 po6Var2 = qm6Var.e0;
                qm6Var.V = false;
                if (tL_error == null) {
                    po6Var2.F1(bundle, (e6d) tLObject, true);
                } else {
                    String str2 = tL_error.text;
                    if (str2 != null) {
                        if (str2.contains("PHONE_NUMBER_INVALID")) {
                            po6Var2.P1(ki6.M0(2131745632, null), ki6.M0(2131748821, null));
                        } else if (!tL_error.text.contains("PHONE_CODE_EMPTY") && !tL_error.text.contains("PHONE_CODE_INVALID")) {
                            if (tL_error.text.contains("PHONE_CODE_EXPIRED")) {
                                qm6Var.c(true);
                                po6Var2.a2(0, true, null, true);
                                po6Var2.P1(ki6.M0(2131745632, null), ki6.M0(2131751944, null));
                            } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                                po6Var2.P1(ki6.M0(2131745632, null), ki6.M0(2131750605, null));
                            } else if (tL_error.code != -1000) {
                                String M02 = ki6.M0(2131745632, null);
                                po6Var2.P1(M02, ki6.M0(2131751028, null) + "\n" + tL_error.text);
                            }
                        } else {
                            po6Var2.P1(ki6.M0(2131745632, null), ki6.M0(2131748825, null));
                        }
                    }
                }
                po6Var2.O1(false, true);
                return;
        }
    }

    public om6(qm6 qm6Var, TLRPC.TL_error tL_error, Bundle bundle, TLObject tLObject) {
        this.b = qm6Var;
        this.c = tL_error;
        this.d = bundle;
        this.e = tLObject;
    }
}
