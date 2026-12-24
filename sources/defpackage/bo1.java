package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import org.telegram.messenger.a;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class bo1 implements RequestDelegate {
    public final byte a;
    public final zv1 b;

    public bo1(zv1 zv1Var, byte b) {
        this.a = b;
        this.b = zv1Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                zv1 zv1Var2 = zv1Var;
                                TLObject tLObject2 = tLObject;
                                zv1Var2.H5 = 0;
                                if (tLObject2 == null && zv1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zv1Var2.Ia, zv1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = wi6.M0(2131689472, null);
                                    alertDialog$Builder.a.U = wi6.M0(2131751227, null);
                                    alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                                    zv1Var2.showDialog(alertDialog$Builder.a);
                                    ps1 ps1Var = zv1Var2.b0;
                                    if (ps1Var != null) {
                                        ps1Var.N1(null, null, false);
                                        zv1Var2.B7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                zv1 zv1Var3 = zv1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (j41.a(zv1Var3)) {
                                            j41 b0 = j41.b0(zv1Var3);
                                            if (!zv1Var3.i8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                zv1Var.s8(tLObject);
                                return;
                            default:
                                zv1Var.m9(tLObject);
                                return;
                        }
                    }
                });
                return;
            case 1:
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                zv1 zv1Var2 = zv1Var;
                                TLObject tLObject2 = tLObject;
                                zv1Var2.H5 = 0;
                                if (tLObject2 == null && zv1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zv1Var2.Ia, zv1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = wi6.M0(2131689472, null);
                                    alertDialog$Builder.a.U = wi6.M0(2131751227, null);
                                    alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                                    zv1Var2.showDialog(alertDialog$Builder.a);
                                    ps1 ps1Var = zv1Var2.b0;
                                    if (ps1Var != null) {
                                        ps1Var.N1(null, null, false);
                                        zv1Var2.B7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                zv1 zv1Var3 = zv1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (j41.a(zv1Var3)) {
                                            j41 b0 = j41.b0(zv1Var3);
                                            if (!zv1Var3.i8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                zv1Var.s8(tLObject);
                                return;
                            default:
                                zv1Var.m9(tLObject);
                                return;
                        }
                    }
                });
                return;
            case 2:
                if (tL_error != null) {
                    zv1Var.getClass();
                    return;
                } else {
                    zv1Var.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                    return;
                }
            case 3:
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                zv1 zv1Var2 = zv1Var;
                                TLObject tLObject2 = tLObject;
                                zv1Var2.H5 = 0;
                                if (tLObject2 == null && zv1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zv1Var2.Ia, zv1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = wi6.M0(2131689472, null);
                                    alertDialog$Builder.a.U = wi6.M0(2131751227, null);
                                    alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                                    zv1Var2.showDialog(alertDialog$Builder.a);
                                    ps1 ps1Var = zv1Var2.b0;
                                    if (ps1Var != null) {
                                        ps1Var.N1(null, null, false);
                                        zv1Var2.B7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                zv1 zv1Var3 = zv1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (j41.a(zv1Var3)) {
                                            j41 b0 = j41.b0(zv1Var3);
                                            if (!zv1Var3.i8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                zv1Var.s8(tLObject);
                                return;
                            default:
                                zv1Var.m9(tLObject);
                                return;
                        }
                    }
                });
                return;
            case 4:
                zv1Var.C8(tLObject);
                return;
            default:
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                zv1 zv1Var2 = zv1Var;
                                TLObject tLObject2 = tLObject;
                                zv1Var2.H5 = 0;
                                if (tLObject2 == null && zv1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zv1Var2.Ia, zv1Var2.getParentActivity());
                                    alertDialog$Builder.a.S = wi6.M0(2131689472, null);
                                    alertDialog$Builder.a.U = wi6.M0(2131751227, null);
                                    alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                                    zv1Var2.showDialog(alertDialog$Builder.a);
                                    ps1 ps1Var = zv1Var2.b0;
                                    if (ps1Var != null) {
                                        ps1Var.N1(null, null, false);
                                        zv1Var2.B7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                zv1 zv1Var3 = zv1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (j41.a(zv1Var3)) {
                                            j41 b0 = j41.b0(zv1Var3);
                                            if (!zv1Var3.i8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        zf4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                zv1Var.s8(tLObject);
                                return;
                            default:
                                zv1Var.m9(tLObject);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
