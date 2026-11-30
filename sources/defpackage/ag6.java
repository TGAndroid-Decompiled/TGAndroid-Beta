package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class ag6 implements RequestDelegate {
    public final byte a;
    public final ig6 b;
    public final Bundle c;
    public final TLRPC.TL_auth_resetLoginEmail d;

    public ag6(ig6 ig6Var, Bundle bundle, TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail, byte b) {
        this.a = b;
        this.b = ig6Var;
        this.c = bundle;
        this.d = tL_auth_resetLoginEmail;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final ig6 ig6Var = this.b;
                final Bundle bundle = this.c;
                final TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = this.d;
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        String str;
                        int i;
                        String str2;
                        int i2;
                        byte b = r6;
                        TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail2 = tL_auth_resetLoginEmail;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Bundle bundle2 = bundle;
                        TLObject tLObject2 = tLObject;
                        ig6 ig6Var2 = ig6Var;
                        switch (b) {
                            case 0:
                                vi6 vi6Var = ig6Var2.a0;
                                if (vi6Var.getParentActivity() != null) {
                                    ig6Var2.W = false;
                                    if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                        vi6Var.p1(bundle2, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        return;
                                    } else if (tL_error2 != null && (str = tL_error2.text) != null) {
                                        if (str.contains("TASK_ALREADY_EXISTS")) {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ig6Var2.getContext());
                                            String M0 = sc6.M0(2131748475, null);
                                            hd hdVar = alertDialog$Builder.a;
                                            hdVar.S = M0;
                                            d98 f = d98.f();
                                            hdVar.U = gl.T2(sc6.a0(null, null, 2131748476, sc6.a(f.e("+" + ig6Var2.M))));
                                            b00.u(null, 2131747550, alertDialog$Builder, null);
                                            return;
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                            i = ((e) vi6Var).currentAccount;
                                            ij.c0(i, tL_error2, vi6Var, tL_auth_resetLoginEmail2, new Object[0]);
                                            return;
                                        } else {
                                            vi6Var.I1(0, true, null, true);
                                            vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131751978, "CodeExpired"));
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                vi6 vi6Var2 = ig6Var2.a0;
                                if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = ig6Var2.E.getString("emailPattern");
                                        ig6Var2.y = true;
                                    }
                                    vi6Var2.p1(bundle2, tL_auth_sentCode, true);
                                    return;
                                } else if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                    if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                        i2 = ((e) vi6Var2).currentAccount;
                                        ij.c0(i2, tL_error2, vi6Var2, tL_auth_resetLoginEmail2, new Object[0]);
                                        return;
                                    }
                                    vi6Var2.I1(0, true, null, true);
                                    vi6Var2.y1(sc6.M0(2131745790, null), sc6.M0(2131751978, "CodeExpired"));
                                    return;
                                } else {
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                final ig6 ig6Var2 = this.b;
                final Bundle bundle2 = this.c;
                final TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail2 = this.d;
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        String str;
                        int i;
                        String str2;
                        int i2;
                        byte b = r6;
                        TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail22 = tL_auth_resetLoginEmail2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Bundle bundle22 = bundle2;
                        TLObject tLObject2 = tLObject;
                        ig6 ig6Var22 = ig6Var2;
                        switch (b) {
                            case 0:
                                vi6 vi6Var = ig6Var22.a0;
                                if (vi6Var.getParentActivity() != null) {
                                    ig6Var22.W = false;
                                    if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                        vi6Var.p1(bundle22, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        return;
                                    } else if (tL_error2 != null && (str = tL_error2.text) != null) {
                                        if (str.contains("TASK_ALREADY_EXISTS")) {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ig6Var22.getContext());
                                            String M0 = sc6.M0(2131748475, null);
                                            hd hdVar = alertDialog$Builder.a;
                                            hdVar.S = M0;
                                            d98 f = d98.f();
                                            hdVar.U = gl.T2(sc6.a0(null, null, 2131748476, sc6.a(f.e("+" + ig6Var22.M))));
                                            b00.u(null, 2131747550, alertDialog$Builder, null);
                                            return;
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                            i = ((e) vi6Var).currentAccount;
                                            ij.c0(i, tL_error2, vi6Var, tL_auth_resetLoginEmail22, new Object[0]);
                                            return;
                                        } else {
                                            vi6Var.I1(0, true, null, true);
                                            vi6Var.y1(sc6.M0(2131745790, null), sc6.M0(2131751978, "CodeExpired"));
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                vi6 vi6Var2 = ig6Var22.a0;
                                if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = ig6Var22.E.getString("emailPattern");
                                        ig6Var22.y = true;
                                    }
                                    vi6Var2.p1(bundle22, tL_auth_sentCode, true);
                                    return;
                                } else if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                    if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                        i2 = ((e) vi6Var2).currentAccount;
                                        ij.c0(i2, tL_error2, vi6Var2, tL_auth_resetLoginEmail22, new Object[0]);
                                        return;
                                    }
                                    vi6Var2.I1(0, true, null, true);
                                    vi6Var2.y1(sc6.M0(2131745790, null), sc6.M0(2131751978, "CodeExpired"));
                                    return;
                                } else {
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
