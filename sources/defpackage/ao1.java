package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import org.telegram.messenger.a;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ao1 implements RequestDelegate {
    public final byte a;
    public final cw1 b;

    public ao1(cw1 cw1Var, byte b) {
        this.a = b;
        this.b = cw1Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                cw1Var.n9(tLObject);
                                return;
                            case 1:
                                cw1 cw1Var2 = cw1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (c41.a(cw1Var2)) {
                                            c41 b0 = c41.b0(cw1Var2);
                                            if (!cw1Var2.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        ve4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                cw1 cw1Var3 = cw1Var;
                                TLObject tLObject3 = tLObject;
                                cw1Var3.G5 = 0;
                                if (tLObject3 == null && cw1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cw1Var3.Da, cw1Var3.getParentActivity());
                                    alertDialog$Builder.a.S = qf6.M0(2131689472, null);
                                    alertDialog$Builder.a.U = qf6.M0(2131751228, null);
                                    alertDialog$Builder.j(qf6.M0(2131747545, null), null);
                                    cw1Var3.showDialog(alertDialog$Builder.a);
                                    os1 os1Var = cw1Var3.a0;
                                    if (os1Var != null) {
                                        os1Var.M1(null, null, false);
                                        cw1Var3.D7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                cw1Var.t8(tLObject);
                                return;
                        }
                    }
                });
                return;
            case 1:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                cw1Var.n9(tLObject);
                                return;
                            case 1:
                                cw1 cw1Var2 = cw1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (c41.a(cw1Var2)) {
                                            c41 b0 = c41.b0(cw1Var2);
                                            if (!cw1Var2.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        ve4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                cw1 cw1Var3 = cw1Var;
                                TLObject tLObject3 = tLObject;
                                cw1Var3.G5 = 0;
                                if (tLObject3 == null && cw1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cw1Var3.Da, cw1Var3.getParentActivity());
                                    alertDialog$Builder.a.S = qf6.M0(2131689472, null);
                                    alertDialog$Builder.a.U = qf6.M0(2131751228, null);
                                    alertDialog$Builder.j(qf6.M0(2131747545, null), null);
                                    cw1Var3.showDialog(alertDialog$Builder.a);
                                    os1 os1Var = cw1Var3.a0;
                                    if (os1Var != null) {
                                        os1Var.M1(null, null, false);
                                        cw1Var3.D7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                cw1Var.t8(tLObject);
                                return;
                        }
                    }
                });
                return;
            case 2:
                if (tL_error != null) {
                    cw1Var.getClass();
                    return;
                } else {
                    cw1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
            case 3:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                cw1Var.n9(tLObject);
                                return;
                            case 1:
                                cw1 cw1Var2 = cw1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (c41.a(cw1Var2)) {
                                            c41 b0 = c41.b0(cw1Var2);
                                            if (!cw1Var2.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        ve4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                cw1 cw1Var3 = cw1Var;
                                TLObject tLObject3 = tLObject;
                                cw1Var3.G5 = 0;
                                if (tLObject3 == null && cw1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cw1Var3.Da, cw1Var3.getParentActivity());
                                    alertDialog$Builder.a.S = qf6.M0(2131689472, null);
                                    alertDialog$Builder.a.U = qf6.M0(2131751228, null);
                                    alertDialog$Builder.j(qf6.M0(2131747545, null), null);
                                    cw1Var3.showDialog(alertDialog$Builder.a);
                                    os1 os1Var = cw1Var3.a0;
                                    if (os1Var != null) {
                                        os1Var.M1(null, null, false);
                                        cw1Var3.D7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                cw1Var.t8(tLObject);
                                return;
                        }
                    }
                });
                return;
            case 4:
                cw1Var.D8(tLObject);
                return;
            default:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                cw1Var.n9(tLObject);
                                return;
                            case 1:
                                cw1 cw1Var2 = cw1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (c41.a(cw1Var2)) {
                                            c41 b0 = c41.b0(cw1Var2);
                                            if (!cw1Var2.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        ve4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                cw1 cw1Var3 = cw1Var;
                                TLObject tLObject3 = tLObject;
                                cw1Var3.G5 = 0;
                                if (tLObject3 == null && cw1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cw1Var3.Da, cw1Var3.getParentActivity());
                                    alertDialog$Builder.a.S = qf6.M0(2131689472, null);
                                    alertDialog$Builder.a.U = qf6.M0(2131751228, null);
                                    alertDialog$Builder.j(qf6.M0(2131747545, null), null);
                                    cw1Var3.showDialog(alertDialog$Builder.a);
                                    os1 os1Var = cw1Var3.a0;
                                    if (os1Var != null) {
                                        os1Var.M1(null, null, false);
                                        cw1Var3.D7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                cw1Var.t8(tLObject);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
