package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class sk6 implements RequestDelegate {
    public final byte a;
    public final al6 b;
    public final Bundle c;
    public final TLRPC.TL_auth_resetLoginEmail d;

    public sk6(al6 al6Var, Bundle bundle, TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail, byte b) {
        this.a = b;
        this.b = al6Var;
        this.c = bundle;
        this.d = tL_auth_resetLoginEmail;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final al6 al6Var = this.b;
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
                        al6 al6Var2 = al6Var;
                        switch (b) {
                            case 0:
                                nn6 nn6Var = al6Var2.a0;
                                if (nn6Var.getParentActivity() != null) {
                                    al6Var2.W = false;
                                    if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                        nn6Var.q1(bundle2, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        return;
                                    } else if (tL_error2 != null && (str = tL_error2.text) != null) {
                                        if (str.contains("TASK_ALREADY_EXISTS")) {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(al6Var2.getContext());
                                            String M0 = kh6.M0(2131748464, null);
                                            de deVar = alertDialog$Builder.a;
                                            deVar.S = M0;
                                            ze8 g = ze8.g();
                                            deVar.U = bm.V2(kh6.a0(null, null, 2131748465, kh6.a(g.f("+" + al6Var2.M))));
                                            k10.u(null, 2131747497, alertDialog$Builder, null);
                                            return;
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                            i = ((e) nn6Var).currentAccount;
                                            dk.c0(i, tL_error2, nn6Var, tL_auth_resetLoginEmail2, new Object[0]);
                                            return;
                                        } else {
                                            nn6Var.K1(0, true, null, true);
                                            nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131751979, "CodeExpired"));
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                nn6 nn6Var2 = al6Var2.a0;
                                if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = al6Var2.E.getString("emailPattern");
                                        al6Var2.y = true;
                                    }
                                    nn6Var2.q1(bundle2, tL_auth_sentCode, true);
                                    return;
                                } else if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                    if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                        i2 = ((e) nn6Var2).currentAccount;
                                        dk.c0(i2, tL_error2, nn6Var2, tL_auth_resetLoginEmail2, new Object[0]);
                                        return;
                                    }
                                    nn6Var2.K1(0, true, null, true);
                                    nn6Var2.z1(kh6.M0(2131745734, null), kh6.M0(2131751979, "CodeExpired"));
                                    return;
                                } else {
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                final al6 al6Var2 = this.b;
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
                        al6 al6Var22 = al6Var2;
                        switch (b) {
                            case 0:
                                nn6 nn6Var = al6Var22.a0;
                                if (nn6Var.getParentActivity() != null) {
                                    al6Var22.W = false;
                                    if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                        nn6Var.q1(bundle22, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        return;
                                    } else if (tL_error2 != null && (str = tL_error2.text) != null) {
                                        if (str.contains("TASK_ALREADY_EXISTS")) {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(al6Var22.getContext());
                                            String M0 = kh6.M0(2131748464, null);
                                            de deVar = alertDialog$Builder.a;
                                            deVar.S = M0;
                                            ze8 g = ze8.g();
                                            deVar.U = bm.V2(kh6.a0(null, null, 2131748465, kh6.a(g.f("+" + al6Var22.M))));
                                            k10.u(null, 2131747497, alertDialog$Builder, null);
                                            return;
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                            i = ((e) nn6Var).currentAccount;
                                            dk.c0(i, tL_error2, nn6Var, tL_auth_resetLoginEmail22, new Object[0]);
                                            return;
                                        } else {
                                            nn6Var.K1(0, true, null, true);
                                            nn6Var.z1(kh6.M0(2131745734, null), kh6.M0(2131751979, "CodeExpired"));
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                nn6 nn6Var2 = al6Var22.a0;
                                if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = al6Var22.E.getString("emailPattern");
                                        al6Var22.y = true;
                                    }
                                    nn6Var2.q1(bundle22, tL_auth_sentCode, true);
                                    return;
                                } else if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                    if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                        i2 = ((e) nn6Var2).currentAccount;
                                        dk.c0(i2, tL_error2, nn6Var2, tL_auth_resetLoginEmail22, new Object[0]);
                                        return;
                                    }
                                    nn6Var2.K1(0, true, null, true);
                                    nn6Var2.z1(kh6.M0(2131745734, null), kh6.M0(2131751979, "CodeExpired"));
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
