package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class di6 implements RequestDelegate {
    public final byte a;
    public final li6 b;
    public final Bundle c;
    public final TLRPC.TL_auth_resetLoginEmail d;

    public di6(li6 li6Var, Bundle bundle, TLRPC.TL_auth_resetLoginEmail tL_auth_resetLoginEmail, byte b) {
        this.a = b;
        this.b = li6Var;
        this.c = bundle;
        this.d = tL_auth_resetLoginEmail;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final li6 li6Var = this.b;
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
                        li6 li6Var2 = li6Var;
                        switch (b) {
                            case 0:
                                yk6 yk6Var = li6Var2.a0;
                                if (yk6Var.getParentActivity() != null) {
                                    li6Var2.W = false;
                                    if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                        yk6Var.p1(bundle2, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        return;
                                    } else if (tL_error2 != null && (str = tL_error2.text) != null) {
                                        if (str.contains("TASK_ALREADY_EXISTS")) {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(li6Var2.getContext());
                                            String M0 = ve6.M0(2131748475, null);
                                            hd hdVar = alertDialog$Builder.a;
                                            hdVar.S = M0;
                                            ob8 f = ob8.f();
                                            hdVar.U = gl.T2(ve6.a0(null, null, 2131748476, ve6.a(f.e("+" + li6Var2.M))));
                                            m00.u(null, 2131747550, alertDialog$Builder, null);
                                            return;
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                            i = ((e) yk6Var).currentAccount;
                                            ij.c0(i, tL_error2, yk6Var, tL_auth_resetLoginEmail2, new Object[0]);
                                            return;
                                        } else {
                                            yk6Var.I1(0, true, null, true);
                                            yk6Var.y1(ve6.M0(2131745790, null), ve6.M0(2131751978, "CodeExpired"));
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                yk6 yk6Var2 = li6Var2.a0;
                                if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = li6Var2.E.getString("emailPattern");
                                        li6Var2.y = true;
                                    }
                                    yk6Var2.p1(bundle2, tL_auth_sentCode, true);
                                    return;
                                } else if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                    if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                        i2 = ((e) yk6Var2).currentAccount;
                                        ij.c0(i2, tL_error2, yk6Var2, tL_auth_resetLoginEmail2, new Object[0]);
                                        return;
                                    }
                                    yk6Var2.I1(0, true, null, true);
                                    yk6Var2.y1(ve6.M0(2131745790, null), ve6.M0(2131751978, "CodeExpired"));
                                    return;
                                } else {
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                final li6 li6Var2 = this.b;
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
                        li6 li6Var22 = li6Var2;
                        switch (b) {
                            case 0:
                                yk6 yk6Var = li6Var22.a0;
                                if (yk6Var.getParentActivity() != null) {
                                    li6Var22.W = false;
                                    if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                        yk6Var.p1(bundle22, (TLRPC.TL_auth_sentCode) tLObject2, true);
                                        return;
                                    } else if (tL_error2 != null && (str = tL_error2.text) != null) {
                                        if (str.contains("TASK_ALREADY_EXISTS")) {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(li6Var22.getContext());
                                            String M0 = ve6.M0(2131748475, null);
                                            hd hdVar = alertDialog$Builder.a;
                                            hdVar.S = M0;
                                            ob8 f = ob8.f();
                                            hdVar.U = gl.T2(ve6.a0(null, null, 2131748476, ve6.a(f.e("+" + li6Var22.M))));
                                            m00.u(null, 2131747550, alertDialog$Builder, null);
                                            return;
                                        } else if (!tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                                            i = ((e) yk6Var).currentAccount;
                                            ij.c0(i, tL_error2, yk6Var, tL_auth_resetLoginEmail22, new Object[0]);
                                            return;
                                        } else {
                                            yk6Var.I1(0, true, null, true);
                                            yk6Var.y1(ve6.M0(2131745790, null), ve6.M0(2131751978, "CodeExpired"));
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                }
                                return;
                            default:
                                yk6 yk6Var2 = li6Var22.a0;
                                if (tLObject2 instanceof TLRPC.TL_auth_sentCode) {
                                    TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject2;
                                    TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                                    if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeEmailCode) {
                                        auth_sentcodetype.email_pattern = li6Var22.E.getString("emailPattern");
                                        li6Var22.y = true;
                                    }
                                    yk6Var2.p1(bundle22, tL_auth_sentCode, true);
                                    return;
                                } else if (tL_error2 != null && (str2 = tL_error2.text) != null) {
                                    if (!str2.contains("PHONE_CODE_EXPIRED")) {
                                        i2 = ((e) yk6Var2).currentAccount;
                                        ij.c0(i2, tL_error2, yk6Var2, tL_auth_resetLoginEmail22, new Object[0]);
                                        return;
                                    }
                                    yk6Var2.I1(0, true, null, true);
                                    yk6Var2.y1(ve6.M0(2131745790, null), ve6.M0(2131751978, "CodeExpired"));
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
