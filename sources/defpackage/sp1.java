package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import org.telegram.messenger.a;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class sp1 implements RequestDelegate {
    public final byte a;
    public final rx1 b;

    public sp1(rx1 rx1Var, byte b) {
        this.a = b;
        this.b = rx1Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                rx1 rx1Var2 = rx1Var;
                                TLObject tLObject2 = tLObject;
                                rx1Var2.L5 = 0;
                                if (tLObject2 == null && rx1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rx1Var2.Na, rx1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = qo6.M0(2131689472, null);
                                    alertDialog$Builder.a.X = qo6.M0(2131751194, null);
                                    alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                                    rx1Var2.showDialog(alertDialog$Builder.a);
                                    eu1 eu1Var = rx1Var2.e0;
                                    if (eu1Var != null) {
                                        eu1Var.T1(null, null, false);
                                        rx1Var2.M7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                rx1 rx1Var3 = rx1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (x51.a(rx1Var3)) {
                                            x51 b0 = x51.b0(rx1Var3);
                                            if (!rx1Var3.u8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        mk4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                rx1Var.E8(tLObject);
                                return;
                            default:
                                rx1Var.y9(tLObject);
                                return;
                        }
                    }
                });
                return;
            case 1:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                rx1 rx1Var2 = rx1Var;
                                TLObject tLObject2 = tLObject;
                                rx1Var2.L5 = 0;
                                if (tLObject2 == null && rx1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rx1Var2.Na, rx1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = qo6.M0(2131689472, null);
                                    alertDialog$Builder.a.X = qo6.M0(2131751194, null);
                                    alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                                    rx1Var2.showDialog(alertDialog$Builder.a);
                                    eu1 eu1Var = rx1Var2.e0;
                                    if (eu1Var != null) {
                                        eu1Var.T1(null, null, false);
                                        rx1Var2.M7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                rx1 rx1Var3 = rx1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (x51.a(rx1Var3)) {
                                            x51 b0 = x51.b0(rx1Var3);
                                            if (!rx1Var3.u8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        mk4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                rx1Var.E8(tLObject);
                                return;
                            default:
                                rx1Var.y9(tLObject);
                                return;
                        }
                    }
                });
                return;
            case 2:
                if (tL_error != null) {
                    rx1Var.getClass();
                    return;
                } else {
                    rx1Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    return;
                }
            case 3:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                rx1 rx1Var2 = rx1Var;
                                TLObject tLObject2 = tLObject;
                                rx1Var2.L5 = 0;
                                if (tLObject2 == null && rx1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rx1Var2.Na, rx1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = qo6.M0(2131689472, null);
                                    alertDialog$Builder.a.X = qo6.M0(2131751194, null);
                                    alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                                    rx1Var2.showDialog(alertDialog$Builder.a);
                                    eu1 eu1Var = rx1Var2.e0;
                                    if (eu1Var != null) {
                                        eu1Var.T1(null, null, false);
                                        rx1Var2.M7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                rx1 rx1Var3 = rx1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (x51.a(rx1Var3)) {
                                            x51 b0 = x51.b0(rx1Var3);
                                            if (!rx1Var3.u8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        mk4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                rx1Var.E8(tLObject);
                                return;
                            default:
                                rx1Var.y9(tLObject);
                                return;
                        }
                    }
                });
                return;
            case 4:
                rx1Var.O8(tLObject);
                return;
            default:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                rx1 rx1Var2 = rx1Var;
                                TLObject tLObject2 = tLObject;
                                rx1Var2.L5 = 0;
                                if (tLObject2 == null && rx1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rx1Var2.Na, rx1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = qo6.M0(2131689472, null);
                                    alertDialog$Builder.a.X = qo6.M0(2131751194, null);
                                    alertDialog$Builder.j(qo6.M0(2131747396, null), null);
                                    rx1Var2.showDialog(alertDialog$Builder.a);
                                    eu1 eu1Var = rx1Var2.e0;
                                    if (eu1Var != null) {
                                        eu1Var.T1(null, null, false);
                                        rx1Var2.M7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                rx1 rx1Var3 = rx1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (x51.a(rx1Var3)) {
                                            x51 b0 = x51.b0(rx1Var3);
                                            if (!rx1Var3.u8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        mk4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                rx1Var.E8(tLObject);
                                return;
                            default:
                                rx1Var.y9(tLObject);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
