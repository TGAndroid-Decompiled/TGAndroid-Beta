package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import org.telegram.messenger.a;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class mn1 implements RequestDelegate {
    public final byte a;
    public final ov1 b;

    public mn1(ov1 ov1Var, byte b) {
        this.a = b;
        this.b = ov1Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                ov1Var.m9(tLObject);
                                return;
                            case 1:
                                ov1 ov1Var2 = ov1Var;
                                TLObject tLObject2 = tLObject;
                                ov1Var2.G5 = 0;
                                if (tLObject2 == null && ov1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ov1Var2.Da, ov1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = ue6.M0(2131689472, null);
                                    alertDialog$Builder.a.U = ue6.M0(2131751228, null);
                                    alertDialog$Builder.j(ue6.M0(2131747550, null), null);
                                    ov1Var2.showDialog(alertDialog$Builder.a);
                                    as1 as1Var = ov1Var2.a0;
                                    if (as1Var != null) {
                                        as1Var.N1(null, null, false);
                                        ov1Var2.C7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 2:
                                ov1 ov1Var3 = ov1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (p31.a(ov1Var3)) {
                                            p31 b0 = p31.b0(ov1Var3);
                                            if (!ov1Var3.i8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        zd4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            default:
                                ov1Var.s8(tLObject);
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
                                ov1Var.m9(tLObject);
                                return;
                            case 1:
                                ov1 ov1Var2 = ov1Var;
                                TLObject tLObject2 = tLObject;
                                ov1Var2.G5 = 0;
                                if (tLObject2 == null && ov1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ov1Var2.Da, ov1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = ue6.M0(2131689472, null);
                                    alertDialog$Builder.a.U = ue6.M0(2131751228, null);
                                    alertDialog$Builder.j(ue6.M0(2131747550, null), null);
                                    ov1Var2.showDialog(alertDialog$Builder.a);
                                    as1 as1Var = ov1Var2.a0;
                                    if (as1Var != null) {
                                        as1Var.N1(null, null, false);
                                        ov1Var2.C7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 2:
                                ov1 ov1Var3 = ov1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (p31.a(ov1Var3)) {
                                            p31 b0 = p31.b0(ov1Var3);
                                            if (!ov1Var3.i8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        zd4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            default:
                                ov1Var.s8(tLObject);
                                return;
                        }
                    }
                });
                return;
            case 2:
                if (tL_error != null) {
                    ov1Var.getClass();
                    return;
                } else {
                    ov1Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    return;
                }
            case 3:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                ov1Var.m9(tLObject);
                                return;
                            case 1:
                                ov1 ov1Var2 = ov1Var;
                                TLObject tLObject2 = tLObject;
                                ov1Var2.G5 = 0;
                                if (tLObject2 == null && ov1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ov1Var2.Da, ov1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = ue6.M0(2131689472, null);
                                    alertDialog$Builder.a.U = ue6.M0(2131751228, null);
                                    alertDialog$Builder.j(ue6.M0(2131747550, null), null);
                                    ov1Var2.showDialog(alertDialog$Builder.a);
                                    as1 as1Var = ov1Var2.a0;
                                    if (as1Var != null) {
                                        as1Var.N1(null, null, false);
                                        ov1Var2.C7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 2:
                                ov1 ov1Var3 = ov1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (p31.a(ov1Var3)) {
                                            p31 b0 = p31.b0(ov1Var3);
                                            if (!ov1Var3.i8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        zd4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            default:
                                ov1Var.s8(tLObject);
                                return;
                        }
                    }
                });
                return;
            case 4:
                ov1Var.C8(tLObject);
                return;
            default:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                ov1Var.m9(tLObject);
                                return;
                            case 1:
                                ov1 ov1Var2 = ov1Var;
                                TLObject tLObject2 = tLObject;
                                ov1Var2.G5 = 0;
                                if (tLObject2 == null && ov1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ov1Var2.Da, ov1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = ue6.M0(2131689472, null);
                                    alertDialog$Builder.a.U = ue6.M0(2131751228, null);
                                    alertDialog$Builder.j(ue6.M0(2131747550, null), null);
                                    ov1Var2.showDialog(alertDialog$Builder.a);
                                    as1 as1Var = ov1Var2.a0;
                                    if (as1Var != null) {
                                        as1Var.N1(null, null, false);
                                        ov1Var2.C7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 2:
                                ov1 ov1Var3 = ov1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (p31.a(ov1Var3)) {
                                            p31 b0 = p31.b0(ov1Var3);
                                            if (!ov1Var3.i8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        zd4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            default:
                                ov1Var.s8(tLObject);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
