package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import org.telegram.messenger.a;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class jo1 implements RequestDelegate {
    public final byte a;
    public final kw1 b;

    public jo1(kw1 kw1Var, byte b) {
        this.a = b;
        this.b = kw1Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                kw1Var.n9(tLObject);
                                return;
                            case 1:
                                kw1 kw1Var2 = kw1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (m41.a(kw1Var2)) {
                                            m41 b0 = m41.b0(kw1Var2);
                                            if (!kw1Var2.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        mf4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                kw1 kw1Var3 = kw1Var;
                                TLObject tLObject3 = tLObject;
                                kw1Var3.G5 = 0;
                                if (tLObject3 == null && kw1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kw1Var3.Da, kw1Var3.getParentActivity());
                                    alertDialog$Builder.a.S = kh6.M0(2131689472, null);
                                    alertDialog$Builder.a.U = kh6.M0(2131751229, null);
                                    alertDialog$Builder.j(kh6.M0(2131747497, null), null);
                                    kw1Var3.showDialog(alertDialog$Builder.a);
                                    ys1 ys1Var = kw1Var3.a0;
                                    if (ys1Var != null) {
                                        ys1Var.M1(null, null, false);
                                        kw1Var3.D7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                kw1Var.t8(tLObject);
                                return;
                        }
                    }
                });
                return;
            case 1:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                kw1Var.n9(tLObject);
                                return;
                            case 1:
                                kw1 kw1Var2 = kw1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (m41.a(kw1Var2)) {
                                            m41 b0 = m41.b0(kw1Var2);
                                            if (!kw1Var2.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        mf4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                kw1 kw1Var3 = kw1Var;
                                TLObject tLObject3 = tLObject;
                                kw1Var3.G5 = 0;
                                if (tLObject3 == null && kw1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kw1Var3.Da, kw1Var3.getParentActivity());
                                    alertDialog$Builder.a.S = kh6.M0(2131689472, null);
                                    alertDialog$Builder.a.U = kh6.M0(2131751229, null);
                                    alertDialog$Builder.j(kh6.M0(2131747497, null), null);
                                    kw1Var3.showDialog(alertDialog$Builder.a);
                                    ys1 ys1Var = kw1Var3.a0;
                                    if (ys1Var != null) {
                                        ys1Var.M1(null, null, false);
                                        kw1Var3.D7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                kw1Var.t8(tLObject);
                                return;
                        }
                    }
                });
                return;
            case 2:
                if (tL_error != null) {
                    kw1Var.getClass();
                    return;
                } else {
                    kw1Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
            case 3:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                kw1Var.n9(tLObject);
                                return;
                            case 1:
                                kw1 kw1Var2 = kw1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (m41.a(kw1Var2)) {
                                            m41 b0 = m41.b0(kw1Var2);
                                            if (!kw1Var2.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        mf4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                kw1 kw1Var3 = kw1Var;
                                TLObject tLObject3 = tLObject;
                                kw1Var3.G5 = 0;
                                if (tLObject3 == null && kw1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kw1Var3.Da, kw1Var3.getParentActivity());
                                    alertDialog$Builder.a.S = kh6.M0(2131689472, null);
                                    alertDialog$Builder.a.U = kh6.M0(2131751229, null);
                                    alertDialog$Builder.j(kh6.M0(2131747497, null), null);
                                    kw1Var3.showDialog(alertDialog$Builder.a);
                                    ys1 ys1Var = kw1Var3.a0;
                                    if (ys1Var != null) {
                                        ys1Var.M1(null, null, false);
                                        kw1Var3.D7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                kw1Var.t8(tLObject);
                                return;
                        }
                    }
                });
                return;
            case 4:
                kw1Var.D8(tLObject);
                return;
            default:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                kw1Var.n9(tLObject);
                                return;
                            case 1:
                                kw1 kw1Var2 = kw1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    TLRPC.TL_exportedMessageLink tL_exportedMessageLink = (TLRPC.TL_exportedMessageLink) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", tL_exportedMessageLink.link));
                                        if (m41.a(kw1Var2)) {
                                            m41 b0 = m41.b0(kw1Var2);
                                            if (!kw1Var2.j8() && tL_exportedMessageLink.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        mf4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                kw1 kw1Var3 = kw1Var;
                                TLObject tLObject3 = tLObject;
                                kw1Var3.G5 = 0;
                                if (tLObject3 == null && kw1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kw1Var3.Da, kw1Var3.getParentActivity());
                                    alertDialog$Builder.a.S = kh6.M0(2131689472, null);
                                    alertDialog$Builder.a.U = kh6.M0(2131751229, null);
                                    alertDialog$Builder.j(kh6.M0(2131747497, null), null);
                                    kw1Var3.showDialog(alertDialog$Builder.a);
                                    ys1 ys1Var = kw1Var3.a0;
                                    if (ys1Var != null) {
                                        ys1Var.M1(null, null, false);
                                        kw1Var3.D7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                kw1Var.t8(tLObject);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
