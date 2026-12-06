package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import org.telegram.messenger.a;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class eo1 implements RequestDelegate {
    public final byte a;
    public final gw1 b;

    public eo1(gw1 gw1Var, byte b) {
        this.a = b;
        this.b = gw1Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                gw1Var.n9(tLObject);
                                return;
                            case 1:
                                gw1 gw1Var2 = gw1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (h41.a(gw1Var2)) {
                                            h41 b0 = h41.b0(gw1Var2);
                                            if (!gw1Var2.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        if4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                gw1 gw1Var3 = gw1Var;
                                TLObject tLObject3 = tLObject;
                                gw1Var3.G5 = 0;
                                if (tLObject3 == null && gw1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gw1Var3.Da, gw1Var3.getParentActivity());
                                    alertDialog$Builder.a.S = fg6.M0(2131689472, null);
                                    alertDialog$Builder.a.U = fg6.M0(2131751229, null);
                                    alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                                    gw1Var3.showDialog(alertDialog$Builder.a);
                                    ts1 ts1Var = gw1Var3.a0;
                                    if (ts1Var != null) {
                                        ts1Var.M1(null, null, false);
                                        gw1Var3.D7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                gw1Var.t8(tLObject);
                                return;
                        }
                    }
                });
                return;
            case 1:
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                gw1Var.n9(tLObject);
                                return;
                            case 1:
                                gw1 gw1Var2 = gw1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (h41.a(gw1Var2)) {
                                            h41 b0 = h41.b0(gw1Var2);
                                            if (!gw1Var2.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        if4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                gw1 gw1Var3 = gw1Var;
                                TLObject tLObject3 = tLObject;
                                gw1Var3.G5 = 0;
                                if (tLObject3 == null && gw1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gw1Var3.Da, gw1Var3.getParentActivity());
                                    alertDialog$Builder.a.S = fg6.M0(2131689472, null);
                                    alertDialog$Builder.a.U = fg6.M0(2131751229, null);
                                    alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                                    gw1Var3.showDialog(alertDialog$Builder.a);
                                    ts1 ts1Var = gw1Var3.a0;
                                    if (ts1Var != null) {
                                        ts1Var.M1(null, null, false);
                                        gw1Var3.D7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                gw1Var.t8(tLObject);
                                return;
                        }
                    }
                });
                return;
            case 2:
                if (tL_error != null) {
                    gw1Var.getClass();
                    return;
                } else {
                    gw1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
            case 3:
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                gw1Var.n9(tLObject);
                                return;
                            case 1:
                                gw1 gw1Var2 = gw1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (h41.a(gw1Var2)) {
                                            h41 b0 = h41.b0(gw1Var2);
                                            if (!gw1Var2.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        if4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                gw1 gw1Var3 = gw1Var;
                                TLObject tLObject3 = tLObject;
                                gw1Var3.G5 = 0;
                                if (tLObject3 == null && gw1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gw1Var3.Da, gw1Var3.getParentActivity());
                                    alertDialog$Builder.a.S = fg6.M0(2131689472, null);
                                    alertDialog$Builder.a.U = fg6.M0(2131751229, null);
                                    alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                                    gw1Var3.showDialog(alertDialog$Builder.a);
                                    ts1 ts1Var = gw1Var3.a0;
                                    if (ts1Var != null) {
                                        ts1Var.M1(null, null, false);
                                        gw1Var3.D7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                gw1Var.t8(tLObject);
                                return;
                        }
                    }
                });
                return;
            case 4:
                gw1Var.D8(tLObject);
                return;
            default:
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                gw1Var.n9(tLObject);
                                return;
                            case 1:
                                gw1 gw1Var2 = gw1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (h41.a(gw1Var2)) {
                                            h41 b0 = h41.b0(gw1Var2);
                                            if (!gw1Var2.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        if4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                gw1 gw1Var3 = gw1Var;
                                TLObject tLObject3 = tLObject;
                                gw1Var3.G5 = 0;
                                if (tLObject3 == null && gw1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gw1Var3.Da, gw1Var3.getParentActivity());
                                    alertDialog$Builder.a.S = fg6.M0(2131689472, null);
                                    alertDialog$Builder.a.U = fg6.M0(2131751229, null);
                                    alertDialog$Builder.j(fg6.M0(2131747506, null), null);
                                    gw1Var3.showDialog(alertDialog$Builder.a);
                                    ts1 ts1Var = gw1Var3.a0;
                                    if (ts1Var != null) {
                                        ts1Var.M1(null, null, false);
                                        gw1Var3.D7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                gw1Var.t8(tLObject);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
