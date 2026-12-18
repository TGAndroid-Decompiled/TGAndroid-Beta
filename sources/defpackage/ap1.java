package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import org.telegram.messenger.a;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ap1 implements RequestDelegate {
    public final byte a;
    public final zw1 b;

    public ap1(zw1 zw1Var, byte b) {
        this.a = b;
        this.b = zw1Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                zw1 zw1Var2 = zw1Var;
                                TLObject tLObject2 = tLObject;
                                zw1Var2.J5 = 0;
                                if (tLObject2 == null && zw1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zw1Var2.Ka, zw1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = on6.M0(2131689472, null);
                                    alertDialog$Builder.a.X = on6.M0(2131751230, null);
                                    alertDialog$Builder.j(on6.M0(2131747437, null), null);
                                    zw1Var2.showDialog(alertDialog$Builder.a);
                                    ot1 ot1Var = zw1Var2.d0;
                                    if (ot1Var != null) {
                                        ot1Var.P1(null, null, false);
                                        zw1Var2.H7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                zw1 zw1Var3 = zw1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (d51.a(zw1Var3)) {
                                            d51 b0 = d51.b0(zw1Var3);
                                            if (!zw1Var3.n8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        pj4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                zw1Var.x8(tLObject);
                                return;
                            default:
                                zw1Var.r9(tLObject);
                                return;
                        }
                    }
                });
                return;
            case 1:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                zw1 zw1Var2 = zw1Var;
                                TLObject tLObject2 = tLObject;
                                zw1Var2.J5 = 0;
                                if (tLObject2 == null && zw1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zw1Var2.Ka, zw1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = on6.M0(2131689472, null);
                                    alertDialog$Builder.a.X = on6.M0(2131751230, null);
                                    alertDialog$Builder.j(on6.M0(2131747437, null), null);
                                    zw1Var2.showDialog(alertDialog$Builder.a);
                                    ot1 ot1Var = zw1Var2.d0;
                                    if (ot1Var != null) {
                                        ot1Var.P1(null, null, false);
                                        zw1Var2.H7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                zw1 zw1Var3 = zw1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (d51.a(zw1Var3)) {
                                            d51 b0 = d51.b0(zw1Var3);
                                            if (!zw1Var3.n8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        pj4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                zw1Var.x8(tLObject);
                                return;
                            default:
                                zw1Var.r9(tLObject);
                                return;
                        }
                    }
                });
                return;
            case 2:
                if (tL_error != null) {
                    zw1Var.getClass();
                    return;
                } else {
                    zw1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
            case 3:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                zw1 zw1Var2 = zw1Var;
                                TLObject tLObject2 = tLObject;
                                zw1Var2.J5 = 0;
                                if (tLObject2 == null && zw1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zw1Var2.Ka, zw1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = on6.M0(2131689472, null);
                                    alertDialog$Builder.a.X = on6.M0(2131751230, null);
                                    alertDialog$Builder.j(on6.M0(2131747437, null), null);
                                    zw1Var2.showDialog(alertDialog$Builder.a);
                                    ot1 ot1Var = zw1Var2.d0;
                                    if (ot1Var != null) {
                                        ot1Var.P1(null, null, false);
                                        zw1Var2.H7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                zw1 zw1Var3 = zw1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (d51.a(zw1Var3)) {
                                            d51 b0 = d51.b0(zw1Var3);
                                            if (!zw1Var3.n8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        pj4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                zw1Var.x8(tLObject);
                                return;
                            default:
                                zw1Var.r9(tLObject);
                                return;
                        }
                    }
                });
                return;
            case 4:
                zw1Var.H8(tLObject);
                return;
            default:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                zw1 zw1Var2 = zw1Var;
                                TLObject tLObject2 = tLObject;
                                zw1Var2.J5 = 0;
                                if (tLObject2 == null && zw1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zw1Var2.Ka, zw1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = on6.M0(2131689472, null);
                                    alertDialog$Builder.a.X = on6.M0(2131751230, null);
                                    alertDialog$Builder.j(on6.M0(2131747437, null), null);
                                    zw1Var2.showDialog(alertDialog$Builder.a);
                                    ot1 ot1Var = zw1Var2.d0;
                                    if (ot1Var != null) {
                                        ot1Var.P1(null, null, false);
                                        zw1Var2.H7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                zw1 zw1Var3 = zw1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (d51.a(zw1Var3)) {
                                            d51 b0 = d51.b0(zw1Var3);
                                            if (!zw1Var3.n8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        pj4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                zw1Var.x8(tLObject);
                                return;
                            default:
                                zw1Var.r9(tLObject);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
