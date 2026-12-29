package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import org.telegram.messenger.a;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class io1 implements RequestDelegate {
    public final byte a;
    public final yv1 b;

    public io1(yv1 yv1Var, byte b) {
        this.a = b;
        this.b = yv1Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                yv1 yv1Var2 = yv1Var;
                                TLObject tLObject2 = tLObject;
                                yv1Var2.L5 = 0;
                                if (tLObject2 == null && yv1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yv1Var2.Na, yv1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = fj6.M0(2131689472, null);
                                    alertDialog$Builder.a.X = fj6.M0(2131751194, null);
                                    alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                                    yv1Var2.showDialog(alertDialog$Builder.a);
                                    ts1 ts1Var = yv1Var2.e0;
                                    if (ts1Var != null) {
                                        ts1Var.T1(null, null, false);
                                        yv1Var2.M7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                yv1 yv1Var3 = yv1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    t2c t2cVar = (t2c) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", t2cVar.link));
                                        if (v41.a(yv1Var3)) {
                                            v41 b0 = v41.b0(yv1Var3);
                                            if (!yv1Var3.u8() && t2cVar.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        ug4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                yv1Var.E8(tLObject);
                                return;
                            default:
                                yv1Var.y9(tLObject);
                                return;
                        }
                    }
                });
                return;
            case 1:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                yv1 yv1Var2 = yv1Var;
                                TLObject tLObject2 = tLObject;
                                yv1Var2.L5 = 0;
                                if (tLObject2 == null && yv1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yv1Var2.Na, yv1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = fj6.M0(2131689472, null);
                                    alertDialog$Builder.a.X = fj6.M0(2131751194, null);
                                    alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                                    yv1Var2.showDialog(alertDialog$Builder.a);
                                    ts1 ts1Var = yv1Var2.e0;
                                    if (ts1Var != null) {
                                        ts1Var.T1(null, null, false);
                                        yv1Var2.M7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                yv1 yv1Var3 = yv1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    t2c t2cVar = (t2c) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", t2cVar.link));
                                        if (v41.a(yv1Var3)) {
                                            v41 b0 = v41.b0(yv1Var3);
                                            if (!yv1Var3.u8() && t2cVar.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        ug4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                yv1Var.E8(tLObject);
                                return;
                            default:
                                yv1Var.y9(tLObject);
                                return;
                        }
                    }
                });
                return;
            case 2:
                if (tL_error != null) {
                    yv1Var.getClass();
                    return;
                } else {
                    yv1Var.getMessagesController().d4((y1d) tLObject, false);
                    return;
                }
            case 3:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                yv1 yv1Var2 = yv1Var;
                                TLObject tLObject2 = tLObject;
                                yv1Var2.L5 = 0;
                                if (tLObject2 == null && yv1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yv1Var2.Na, yv1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = fj6.M0(2131689472, null);
                                    alertDialog$Builder.a.X = fj6.M0(2131751194, null);
                                    alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                                    yv1Var2.showDialog(alertDialog$Builder.a);
                                    ts1 ts1Var = yv1Var2.e0;
                                    if (ts1Var != null) {
                                        ts1Var.T1(null, null, false);
                                        yv1Var2.M7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                yv1 yv1Var3 = yv1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    t2c t2cVar = (t2c) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", t2cVar.link));
                                        if (v41.a(yv1Var3)) {
                                            v41 b0 = v41.b0(yv1Var3);
                                            if (!yv1Var3.u8() && t2cVar.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        ug4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                yv1Var.E8(tLObject);
                                return;
                            default:
                                yv1Var.y9(tLObject);
                                return;
                        }
                    }
                });
                return;
            case 4:
                yv1Var.O8(tLObject);
                return;
            default:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                yv1 yv1Var2 = yv1Var;
                                TLObject tLObject2 = tLObject;
                                yv1Var2.L5 = 0;
                                if (tLObject2 == null && yv1Var2.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yv1Var2.Na, yv1Var2.getParentActivity());
                                    alertDialog$Builder.a.V = fj6.M0(2131689472, null);
                                    alertDialog$Builder.a.X = fj6.M0(2131751194, null);
                                    alertDialog$Builder.j(fj6.M0(2131747363, null), null);
                                    yv1Var2.showDialog(alertDialog$Builder.a);
                                    ts1 ts1Var = yv1Var2.e0;
                                    if (ts1Var != null) {
                                        ts1Var.T1(null, null, false);
                                        yv1Var2.M7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 1:
                                yv1 yv1Var3 = yv1Var;
                                TLObject tLObject3 = tLObject;
                                if (tLObject3 != null) {
                                    t2c t2cVar = (t2c) tLObject3;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", t2cVar.link));
                                        if (v41.a(yv1Var3)) {
                                            v41 b0 = v41.b0(yv1Var3);
                                            if (!yv1Var3.u8() && t2cVar.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        ug4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 2:
                                yv1Var.E8(tLObject);
                                return;
                            default:
                                yv1Var.y9(tLObject);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
