package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_auth_resetLoginEmail;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class fm6 implements RequestDelegate {
    public final byte a;
    public final nm6 b;
    public final Bundle c;
    public final TLMethod_auth_resetLoginEmail d;

    public fm6(nm6 nm6Var, Bundle bundle, TLMethod_auth_resetLoginEmail tLMethod_auth_resetLoginEmail, byte b) {
        this.a = b;
        this.b = nm6Var;
        this.c = bundle;
        this.d = tLMethod_auth_resetLoginEmail;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final nm6 nm6Var = this.b;
                final Bundle bundle = this.c;
                final TLMethod_auth_resetLoginEmail tLMethod_auth_resetLoginEmail = this.d;
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        String str;
                        int i;
                        String str2;
                        int i2;
                        byte b = r6;
                        TLMethod_auth_resetLoginEmail tLMethod_auth_resetLoginEmail2 = tLMethod_auth_resetLoginEmail;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Bundle bundle2 = bundle;
                        TLObject tLObject2 = tLObject;
                        nm6 nm6Var2 = nm6Var;
                        switch (b) {
                            case 0:
                                cp6 cp6Var = nm6Var2.a0;
                                if (cp6Var.getParentActivity() != null) {
                                    nm6Var2.W = false;
                                    if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                        cp6Var.y1(bundle2, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        return;
                                    } else if (tL_error2 != null && (str = tL_error2.text) != null) {
                                        if (str.contains("TASK_ALREADY_EXISTS")) {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nm6Var2.getContext());
                                            String M0 = wi6.M0(2131748398, null);
                                            de deVar = alertDialog$Builder.a;
                                            deVar.S = M0;
                                            mh8 g = mh8.g();
                                            deVar.U = bm.W2(wi6.a0(null, null, 2131748399, wi6.a(g.f("+" + nm6Var2.M))));
                                            o40.v(null, 2131747424, alertDialog$Builder, null);
                                            return;
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                            i = ((e) cp6Var).currentAccount;
                                            dk.c0(i, tL_error2, cp6Var, tLMethod_auth_resetLoginEmail2, new Object[0]);
                                            return;
                                        } else {
                                            cp6Var.T1(0, true, null, true);
                                            cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131751977, "CodeExpired"));
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                cp6 cp6Var2 = nm6Var2.a0;
                                if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = nm6Var2.E.getString("emailPattern");
                                        nm6Var2.y = true;
                                    }
                                    cp6Var2.y1(bundle2, tL_auth_sentCode, true);
                                    return;
                                } else if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                    if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                        i2 = ((e) cp6Var2).currentAccount;
                                        dk.c0(i2, tL_error2, cp6Var2, tLMethod_auth_resetLoginEmail2, new Object[0]);
                                        return;
                                    }
                                    cp6Var2.T1(0, true, null, true);
                                    cp6Var2.I1(wi6.M0(2131745660, null), wi6.M0(2131751977, "CodeExpired"));
                                    return;
                                } else {
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                final nm6 nm6Var2 = this.b;
                final Bundle bundle2 = this.c;
                final TLMethod_auth_resetLoginEmail tLMethod_auth_resetLoginEmail2 = this.d;
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        String str;
                        int i;
                        String str2;
                        int i2;
                        byte b = r6;
                        TLMethod_auth_resetLoginEmail tLMethod_auth_resetLoginEmail22 = tLMethod_auth_resetLoginEmail2;
                        TLRPC.TL_error tL_error2 = tL_error;
                        Bundle bundle22 = bundle2;
                        TLObject tLObject2 = tLObject;
                        nm6 nm6Var22 = nm6Var2;
                        switch (b) {
                            case 0:
                                cp6 cp6Var = nm6Var22.a0;
                                if (cp6Var.getParentActivity() != null) {
                                    nm6Var22.W = false;
                                    if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                        cp6Var.y1(bundle22, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        return;
                                    } else if (tL_error2 != null && (str = tL_error2.text) != null) {
                                        if (str.contains("TASK_ALREADY_EXISTS")) {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nm6Var22.getContext());
                                            String M0 = wi6.M0(2131748398, null);
                                            de deVar = alertDialog$Builder.a;
                                            deVar.S = M0;
                                            mh8 g = mh8.g();
                                            deVar.U = bm.W2(wi6.a0(null, null, 2131748399, wi6.a(g.f("+" + nm6Var22.M))));
                                            o40.v(null, 2131747424, alertDialog$Builder, null);
                                            return;
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                            i = ((e) cp6Var).currentAccount;
                                            dk.c0(i, tL_error2, cp6Var, tLMethod_auth_resetLoginEmail22, new Object[0]);
                                            return;
                                        } else {
                                            cp6Var.T1(0, true, null, true);
                                            cp6Var.I1(wi6.M0(2131745660, null), wi6.M0(2131751977, "CodeExpired"));
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                cp6 cp6Var2 = nm6Var22.a0;
                                if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = nm6Var22.E.getString("emailPattern");
                                        nm6Var22.y = true;
                                    }
                                    cp6Var2.y1(bundle22, tL_auth_sentCode, true);
                                    return;
                                } else if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                    if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                        i2 = ((e) cp6Var2).currentAccount;
                                        dk.c0(i2, tL_error2, cp6Var2, tLMethod_auth_resetLoginEmail22, new Object[0]);
                                        return;
                                    }
                                    cp6Var2.T1(0, true, null, true);
                                    cp6Var2.I1(wi6.M0(2131745660, null), wi6.M0(2131751977, "CodeExpired"));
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
