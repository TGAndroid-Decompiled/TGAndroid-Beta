package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import org.telegram.messenger.a;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class an1 implements RequestDelegate {
    public final byte a;
    public final cv1 b;

    public an1(cv1 cv1Var, byte b) {
        this.a = b;
        this.b = cv1Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                cv1Var.n9(tLObject);
                                return;
                            case 1:
                                cv1 cv1Var2 = cv1Var;
                                TLObject tLObject2 = tLObject;
                                cv1Var2.G5 = 0;
                                if (tLObject2 == null && cv1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cv1Var2.Ca, cv1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = sc6.M0(2131689472, null);
                                    alertDialog$Builder.a.U = sc6.M0(2131751228, null);
                                    alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                                    cv1Var2.showDialog(alertDialog$Builder.a);
                                    pr1 pr1Var = cv1Var2.a0;
                                    if (pr1Var != null) {
                                        pr1Var.N1(null, null, false);
                                        cv1Var2.D7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 2:
                                cv1 cv1Var3 = cv1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (e31.a(cv1Var3)) {
                                            e31 b0 = e31.b0(cv1Var3);
                                            if (!cv1Var3.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        yc4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            default:
                                cv1Var.t8(tLObject);
                                return;
                        }
                    }
                });
                return;
            case 1:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                cv1Var.n9(tLObject);
                                return;
                            case 1:
                                cv1 cv1Var2 = cv1Var;
                                TLObject tLObject2 = tLObject;
                                cv1Var2.G5 = 0;
                                if (tLObject2 == null && cv1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cv1Var2.Ca, cv1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = sc6.M0(2131689472, null);
                                    alertDialog$Builder.a.U = sc6.M0(2131751228, null);
                                    alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                                    cv1Var2.showDialog(alertDialog$Builder.a);
                                    pr1 pr1Var = cv1Var2.a0;
                                    if (pr1Var != null) {
                                        pr1Var.N1(null, null, false);
                                        cv1Var2.D7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 2:
                                cv1 cv1Var3 = cv1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (e31.a(cv1Var3)) {
                                            e31 b0 = e31.b0(cv1Var3);
                                            if (!cv1Var3.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        yc4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            default:
                                cv1Var.t8(tLObject);
                                return;
                        }
                    }
                });
                return;
            case 2:
                if (tL_error != null) {
                    cv1Var.getClass();
                    return;
                } else {
                    cv1Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    return;
                }
            case 3:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                cv1Var.n9(tLObject);
                                return;
                            case 1:
                                cv1 cv1Var2 = cv1Var;
                                TLObject tLObject2 = tLObject;
                                cv1Var2.G5 = 0;
                                if (tLObject2 == null && cv1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cv1Var2.Ca, cv1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = sc6.M0(2131689472, null);
                                    alertDialog$Builder.a.U = sc6.M0(2131751228, null);
                                    alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                                    cv1Var2.showDialog(alertDialog$Builder.a);
                                    pr1 pr1Var = cv1Var2.a0;
                                    if (pr1Var != null) {
                                        pr1Var.N1(null, null, false);
                                        cv1Var2.D7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 2:
                                cv1 cv1Var3 = cv1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (e31.a(cv1Var3)) {
                                            e31 b0 = e31.b0(cv1Var3);
                                            if (!cv1Var3.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        yc4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            default:
                                cv1Var.t8(tLObject);
                                return;
                        }
                    }
                });
                return;
            case 4:
                cv1Var.D8(tLObject);
                return;
            default:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                cv1Var.n9(tLObject);
                                return;
                            case 1:
                                cv1 cv1Var2 = cv1Var;
                                TLObject tLObject2 = tLObject;
                                cv1Var2.G5 = 0;
                                if (tLObject2 == null && cv1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cv1Var2.Ca, cv1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = sc6.M0(2131689472, null);
                                    alertDialog$Builder.a.U = sc6.M0(2131751228, null);
                                    alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                                    cv1Var2.showDialog(alertDialog$Builder.a);
                                    pr1 pr1Var = cv1Var2.a0;
                                    if (pr1Var != null) {
                                        pr1Var.N1(null, null, false);
                                        cv1Var2.D7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 2:
                                cv1 cv1Var3 = cv1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (e31.a(cv1Var3)) {
                                            e31 b0 = e31.b0(cv1Var3);
                                            if (!cv1Var3.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        yc4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            default:
                                cv1Var.t8(tLObject);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
