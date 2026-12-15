package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class pl6 implements RequestDelegate {
    public final byte a;
    public final xl6 b;
    public final Bundle c;
    public final TLRPC.TL_auth_resetLoginEmail d;

    public pl6(xl6 xl6Var, Bundle bundle, TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail, byte b) {
        this.a = b;
        this.b = xl6Var;
        this.c = bundle;
        this.d = tL_auth_resetLoginEmail;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final xl6 xl6Var = this.b;
                final Bundle bundle = this.c;
                final TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = this.d;
                bm.f3(new Runnable() {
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
                        xl6 xl6Var2 = xl6Var;
                        switch (b) {
                            case 0:
                                ko6 ko6Var = xl6Var2.a0;
                                if (ko6Var.getParentActivity() != null) {
                                    xl6Var2.W = false;
                                    if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                        ko6Var.r1(bundle2, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        return;
                                    } else if (tL_error2 != null && (str = tL_error2.text) != null) {
                                        if (str.contains("TASK_ALREADY_EXISTS")) {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xl6Var2.getContext());
                                            String M0 = hi6.M0(2131748447, null);
                                            de deVar = alertDialog$Builder.a;
                                            deVar.S = M0;
                                            vf8 g = vf8.g();
                                            deVar.U = bm.V2(hi6.a0(null, null, 2131748448, hi6.a(g.f("+" + xl6Var2.M))));
                                            o40.v(null, 2131747473, alertDialog$Builder, null);
                                            return;
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                            i = ((e) ko6Var).currentAccount;
                                            dk.c0(i, tL_error2, ko6Var, tL_auth_resetLoginEmail2, new Object[0]);
                                            return;
                                        } else {
                                            ko6Var.L1(0, true, null, true);
                                            ko6Var.A1(hi6.M0(2131745710, null), hi6.M0(2131751980, "CodeExpired"));
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                ko6 ko6Var2 = xl6Var2.a0;
                                if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = xl6Var2.E.getString("emailPattern");
                                        xl6Var2.y = true;
                                    }
                                    ko6Var2.r1(bundle2, tL_auth_sentCode, true);
                                    return;
                                } else if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                    if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                        i2 = ((e) ko6Var2).currentAccount;
                                        dk.c0(i2, tL_error2, ko6Var2, tL_auth_resetLoginEmail2, new Object[0]);
                                        return;
                                    }
                                    ko6Var2.L1(0, true, null, true);
                                    ko6Var2.A1(hi6.M0(2131745710, null), hi6.M0(2131751980, "CodeExpired"));
                                    return;
                                } else {
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                final xl6 xl6Var2 = this.b;
                final Bundle bundle2 = this.c;
                final TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail2 = this.d;
                bm.f3(new Runnable() {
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
                        xl6 xl6Var22 = xl6Var2;
                        switch (b) {
                            case 0:
                                ko6 ko6Var = xl6Var22.a0;
                                if (ko6Var.getParentActivity() != null) {
                                    xl6Var22.W = false;
                                    if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                        ko6Var.r1(bundle22, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        return;
                                    } else if (tL_error2 != null && (str = tL_error2.text) != null) {
                                        if (str.contains("TASK_ALREADY_EXISTS")) {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xl6Var22.getContext());
                                            String M0 = hi6.M0(2131748447, null);
                                            de deVar = alertDialog$Builder.a;
                                            deVar.S = M0;
                                            vf8 g = vf8.g();
                                            deVar.U = bm.V2(hi6.a0(null, null, 2131748448, hi6.a(g.f("+" + xl6Var22.M))));
                                            o40.v(null, 2131747473, alertDialog$Builder, null);
                                            return;
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                            i = ((e) ko6Var).currentAccount;
                                            dk.c0(i, tL_error2, ko6Var, tL_auth_resetLoginEmail22, new Object[0]);
                                            return;
                                        } else {
                                            ko6Var.L1(0, true, null, true);
                                            ko6Var.A1(hi6.M0(2131745710, null), hi6.M0(2131751980, "CodeExpired"));
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                ko6 ko6Var2 = xl6Var22.a0;
                                if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = xl6Var22.E.getString("emailPattern");
                                        xl6Var22.y = true;
                                    }
                                    ko6Var2.r1(bundle22, tL_auth_sentCode, true);
                                    return;
                                } else if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                    if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                        i2 = ((e) ko6Var2).currentAccount;
                                        dk.c0(i2, tL_error2, ko6Var2, tL_auth_resetLoginEmail22, new Object[0]);
                                        return;
                                    }
                                    ko6Var2.L1(0, true, null, true);
                                    ko6Var2.A1(hi6.M0(2131745710, null), hi6.M0(2131751980, "CodeExpired"));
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
