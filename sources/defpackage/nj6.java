package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class nj6 implements RequestDelegate {
    public final byte a;
    public final vj6 b;
    public final Bundle c;
    public final TLRPC.TL_auth_resetLoginEmail d;

    public nj6(vj6 vj6Var, Bundle bundle, TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail, byte b) {
        this.a = b;
        this.b = vj6Var;
        this.c = bundle;
        this.d = tL_auth_resetLoginEmail;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final vj6 vj6Var = this.b;
                final Bundle bundle = this.c;
                final TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail = this.d;
                ul.e3(new Runnable() {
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
                        vj6 vj6Var2 = vj6Var;
                        switch (b) {
                            case 0:
                                im6 im6Var = vj6Var2.a0;
                                if (im6Var.getParentActivity() != null) {
                                    vj6Var2.W = false;
                                    if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                        im6Var.q1(bundle2, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        return;
                                    } else if (tL_error2 != null && (str = tL_error2.text) != null) {
                                        if (str.contains("TASK_ALREADY_EXISTS")) {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vj6Var2.getContext());
                                            String M0 = fg6.M0(2131748473, null);
                                            wd wdVar = alertDialog$Builder.a;
                                            wdVar.S = M0;
                                            ud8 g = ud8.g();
                                            wdVar.U = ul.U2(fg6.a0(null, null, 2131748474, fg6.a(g.f("+" + vj6Var2.M))));
                                            f10.u(null, 2131747506, alertDialog$Builder, null);
                                            return;
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                            i = ((e) im6Var).currentAccount;
                                            xj.c0(i, tL_error2, im6Var, tL_auth_resetLoginEmail2, new Object[0]);
                                            return;
                                        } else {
                                            im6Var.J1(0, true, null, true);
                                            im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131751979, "CodeExpired"));
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                im6 im6Var2 = vj6Var2.a0;
                                if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = vj6Var2.E.getString("emailPattern");
                                        vj6Var2.y = true;
                                    }
                                    im6Var2.q1(bundle2, tL_auth_sentCode, true);
                                    return;
                                } else if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                    if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                        i2 = ((e) im6Var2).currentAccount;
                                        xj.c0(i2, tL_error2, im6Var2, tL_auth_resetLoginEmail2, new Object[0]);
                                        return;
                                    }
                                    im6Var2.J1(0, true, null, true);
                                    im6Var2.z1(fg6.M0(2131745743, null), fg6.M0(2131751979, "CodeExpired"));
                                    return;
                                } else {
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                final vj6 vj6Var2 = this.b;
                final Bundle bundle2 = this.c;
                final TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail2 = this.d;
                ul.e3(new Runnable() {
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
                        vj6 vj6Var22 = vj6Var2;
                        switch (b) {
                            case 0:
                                im6 im6Var = vj6Var22.a0;
                                if (im6Var.getParentActivity() != null) {
                                    vj6Var22.W = false;
                                    if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                        im6Var.q1(bundle22, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        return;
                                    } else if (tL_error2 != null && (str = tL_error2.text) != null) {
                                        if (str.contains("TASK_ALREADY_EXISTS")) {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vj6Var22.getContext());
                                            String M0 = fg6.M0(2131748473, null);
                                            wd wdVar = alertDialog$Builder.a;
                                            wdVar.S = M0;
                                            ud8 g = ud8.g();
                                            wdVar.U = ul.U2(fg6.a0(null, null, 2131748474, fg6.a(g.f("+" + vj6Var22.M))));
                                            f10.u(null, 2131747506, alertDialog$Builder, null);
                                            return;
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                            i = ((e) im6Var).currentAccount;
                                            xj.c0(i, tL_error2, im6Var, tL_auth_resetLoginEmail22, new Object[0]);
                                            return;
                                        } else {
                                            im6Var.J1(0, true, null, true);
                                            im6Var.z1(fg6.M0(2131745743, null), fg6.M0(2131751979, "CodeExpired"));
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                im6 im6Var2 = vj6Var22.a0;
                                if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = vj6Var22.E.getString("emailPattern");
                                        vj6Var22.y = true;
                                    }
                                    im6Var2.q1(bundle22, tL_auth_sentCode, true);
                                    return;
                                } else if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                    if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                        i2 = ((e) im6Var2).currentAccount;
                                        xj.c0(i2, tL_error2, im6Var2, tL_auth_resetLoginEmail22, new Object[0]);
                                        return;
                                    }
                                    im6Var2.J1(0, true, null, true);
                                    im6Var2.z1(fg6.M0(2131745743, null), fg6.M0(2131751979, "CodeExpired"));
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
