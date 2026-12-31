package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import org.telegram.messenger.a;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class nn1 implements RequestDelegate {
    public final byte a;
    public final wu1 b;

    public nn1(wu1 wu1Var, byte b) {
        this.a = b;
        this.b = wu1Var;
    }

    @Override
    public final void run(final TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        final wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                wu1 wu1Var2 = wu1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    qxb qxbVar = (qxb) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", qxbVar.link));
                                        if (j41.a(wu1Var2)) {
                                            j41 b0 = j41.b0(wu1Var2);
                                            if (!wu1Var2.u8() && qxbVar.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        qe4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 1:
                                wu1 wu1Var3 = wu1Var;
                                TLObject tLObject3 = tLObject;
                                wu1Var3.L5 = 0;
                                if (tLObject3 == null && wu1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wu1Var3.Na, wu1Var3.getParentActivity());
                                    alertDialog$Builder.a.V = rf6.M0(2131689472, null);
                                    alertDialog$Builder.a.X = rf6.M0(2131751194, null);
                                    alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                                    wu1Var3.showDialog(alertDialog$Builder.a);
                                    xr1 xr1Var = wu1Var3.e0;
                                    if (xr1Var != null) {
                                        xr1Var.U1(null, null, false);
                                        wu1Var3.M7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 2:
                                wu1Var.E8(tLObject);
                                return;
                            default:
                                wu1Var.y9(tLObject);
                                return;
                        }
                    }
                });
                return;
            case 1:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                wu1 wu1Var2 = wu1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    qxb qxbVar = (qxb) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", qxbVar.link));
                                        if (j41.a(wu1Var2)) {
                                            j41 b0 = j41.b0(wu1Var2);
                                            if (!wu1Var2.u8() && qxbVar.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        qe4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 1:
                                wu1 wu1Var3 = wu1Var;
                                TLObject tLObject3 = tLObject;
                                wu1Var3.L5 = 0;
                                if (tLObject3 == null && wu1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wu1Var3.Na, wu1Var3.getParentActivity());
                                    alertDialog$Builder.a.V = rf6.M0(2131689472, null);
                                    alertDialog$Builder.a.X = rf6.M0(2131751194, null);
                                    alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                                    wu1Var3.showDialog(alertDialog$Builder.a);
                                    xr1 xr1Var = wu1Var3.e0;
                                    if (xr1Var != null) {
                                        xr1Var.U1(null, null, false);
                                        wu1Var3.M7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 2:
                                wu1Var.E8(tLObject);
                                return;
                            default:
                                wu1Var.y9(tLObject);
                                return;
                        }
                    }
                });
                return;
            case 2:
                if (jxbVar != null) {
                    wu1Var.getClass();
                    return;
                } else {
                    wu1Var.getMessagesController().d4((g8d) tLObject, false);
                    return;
                }
            case 3:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                wu1 wu1Var2 = wu1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    qxb qxbVar = (qxb) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", qxbVar.link));
                                        if (j41.a(wu1Var2)) {
                                            j41 b0 = j41.b0(wu1Var2);
                                            if (!wu1Var2.u8() && qxbVar.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        qe4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 1:
                                wu1 wu1Var3 = wu1Var;
                                TLObject tLObject3 = tLObject;
                                wu1Var3.L5 = 0;
                                if (tLObject3 == null && wu1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wu1Var3.Na, wu1Var3.getParentActivity());
                                    alertDialog$Builder.a.V = rf6.M0(2131689472, null);
                                    alertDialog$Builder.a.X = rf6.M0(2131751194, null);
                                    alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                                    wu1Var3.showDialog(alertDialog$Builder.a);
                                    xr1 xr1Var = wu1Var3.e0;
                                    if (xr1Var != null) {
                                        xr1Var.U1(null, null, false);
                                        wu1Var3.M7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 2:
                                wu1Var.E8(tLObject);
                                return;
                            default:
                                wu1Var.y9(tLObject);
                                return;
                        }
                    }
                });
                return;
            case 4:
                wu1Var.O8(tLObject);
                return;
            default:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        boolean z = false;
                        switch (r3) {
                            case 0:
                                wu1 wu1Var2 = wu1Var;
                                TLObject tLObject2 = tLObject;
                                if (tLObject2 != null) {
                                    qxb qxbVar = (qxb) tLObject2;
                                    try {
                                        ((ClipboardManager) a.b.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("label", qxbVar.link));
                                        if (j41.a(wu1Var2)) {
                                            j41 b0 = j41.b0(wu1Var2);
                                            if (!wu1Var2.u8() && qxbVar.link.contains("/c/")) {
                                                z = true;
                                            }
                                            b0.k(z).j();
                                            return;
                                        }
                                        return;
                                    } catch (Exception e) {
                                        qe4.g(e, true);
                                        return;
                                    }
                                }
                                return;
                            case 1:
                                wu1 wu1Var3 = wu1Var;
                                TLObject tLObject3 = tLObject;
                                wu1Var3.L5 = 0;
                                if (tLObject3 == null && wu1Var3.getParentActivity() != null) {
                                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wu1Var3.Na, wu1Var3.getParentActivity());
                                    alertDialog$Builder.a.V = rf6.M0(2131689472, null);
                                    alertDialog$Builder.a.X = rf6.M0(2131751194, null);
                                    alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                                    wu1Var3.showDialog(alertDialog$Builder.a);
                                    xr1 xr1Var = wu1Var3.e0;
                                    if (xr1Var != null) {
                                        xr1Var.U1(null, null, false);
                                        wu1Var3.M7(true);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 2:
                                wu1Var.E8(tLObject);
                                return;
                            default:
                                wu1Var.y9(tLObject);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
