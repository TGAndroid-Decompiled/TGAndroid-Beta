package defpackage;

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class thc implements Runnable {
    public final byte a;
    public final xhc b;
    public final TLRPC.TL_error c;

    public thc(xhc xhcVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = xhcVar;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        String G;
        String G2;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        xhc xhcVar = this.b;
        switch (b) {
            case 0:
                xhcVar.x0();
                if (tL_error == null) {
                    if (xhcVar.getParentActivity() != null) {
                        xhcVar.e0(new phc(xhcVar, (byte) 4));
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("CODE_INVALID")) {
                    xhcVar.z0();
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error.text).intValue();
                    if (intValue < 60) {
                        G = ki6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = ki6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    xhcVar.H0(ki6.M0(2131689472, null), ki6.a0("FloodWaitTime", null, 2131750640, G));
                    return;
                } else {
                    xhcVar.H0(ki6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 1:
                xhcVar.x0();
                if (tL_error == null) {
                    xhcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xhcVar.getParentActivity());
                    alertDialog$Builder.j(ki6.M0(2131747473, null), new qhc(xhcVar, (byte) 3));
                    String M0 = ki6.M0(2131747078, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.U = M0;
                    deVar.S = ki6.M0(2131743489, null);
                    Dialog showDialog = xhcVar.showDialog(deVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue2 = Utilities.z(tL_error.text).intValue();
                    if (intValue2 < 60) {
                        G2 = ki6.G(intValue2, "Seconds", new Object[0]);
                    } else {
                        G2 = ki6.G(intValue2 / 60, "Minutes", new Object[0]);
                    }
                    xhcVar.H0(ki6.M0(2131743489, null), ki6.a0("FloodWaitTime", null, 2131750640, G2));
                    return;
                } else {
                    xhcVar.H0(ki6.M0(2131743489, null), tL_error.text);
                    return;
                }
            case 2:
                xhcVar.m0(tL_error);
                return;
            default:
                xhcVar.r0(tL_error);
                return;
        }
    }
}
