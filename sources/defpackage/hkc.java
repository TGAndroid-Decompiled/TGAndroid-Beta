package defpackage;

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class hkc implements Runnable {
    public final byte a;
    public final lkc b;
    public final TLRPC.TL_error c;

    public hkc(lkc lkcVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = lkcVar;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        String G;
        String G2;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        lkc lkcVar = this.b;
        switch (b) {
            case 0:
                lkcVar.x0();
                if (tL_error == null) {
                    if (lkcVar.getParentActivity() != null) {
                        lkcVar.d0(new dkc(lkcVar, (byte) 4));
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("CODE_INVALID")) {
                    lkcVar.z0();
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error.text).intValue();
                    if (intValue < 60) {
                        G = wi6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = wi6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    lkcVar.H0(wi6.M0(2131689472, null), wi6.a0("FloodWaitTime", null, 2131750637, G));
                    return;
                } else {
                    lkcVar.H0(wi6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 1:
                lkcVar.x0();
                if (tL_error == null) {
                    lkcVar.getMessagesController().y4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lkcVar.getParentActivity());
                    alertDialog$Builder.j(wi6.M0(2131747424, null), new ekc(lkcVar, (byte) 3));
                    String M0 = wi6.M0(2131747029, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.U = M0;
                    deVar.S = wi6.M0(2131743408, null);
                    Dialog showDialog = lkcVar.showDialog(deVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue2 = Utilities.z(tL_error.text).intValue();
                    if (intValue2 < 60) {
                        G2 = wi6.G(intValue2, "Seconds", new Object[0]);
                    } else {
                        G2 = wi6.G(intValue2 / 60, "Minutes", new Object[0]);
                    }
                    lkcVar.H0(wi6.M0(2131743408, null), wi6.a0("FloodWaitTime", null, 2131750637, G2));
                    return;
                } else {
                    lkcVar.H0(wi6.M0(2131743408, null), tL_error.text);
                    return;
                }
            case 2:
                lkcVar.l0(tL_error);
                return;
            default:
                lkcVar.r0(tL_error);
                return;
        }
    }
}
