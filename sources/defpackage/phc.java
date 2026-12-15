package defpackage;

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class phc implements Runnable {
    public final byte a;
    public final thc b;
    public final TLRPC.TL_error c;

    public phc(thc thcVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = thcVar;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        String G;
        String G2;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        thc thcVar = this.b;
        switch (b) {
            case 0:
                thcVar.x0();
                if (tL_error == null) {
                    if (thcVar.getParentActivity() != null) {
                        thcVar.e0(new lhc(thcVar, (byte) 4));
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("CODE_INVALID")) {
                    thcVar.z0();
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error.text).intValue();
                    if (intValue < 60) {
                        G = hi6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = hi6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    thcVar.H0(hi6.M0(2131689472, null), hi6.a0("FloodWaitTime", null, 2131750640, G));
                    return;
                } else {
                    thcVar.H0(hi6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 1:
                thcVar.x0();
                if (tL_error == null) {
                    thcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(thcVar.getParentActivity());
                    alertDialog$Builder.j(hi6.M0(2131747473, null), new mhc(thcVar, (byte) 3));
                    String M0 = hi6.M0(2131747078, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.U = M0;
                    deVar.S = hi6.M0(2131743489, null);
                    Dialog showDialog = thcVar.showDialog(deVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue2 = Utilities.z(tL_error.text).intValue();
                    if (intValue2 < 60) {
                        G2 = hi6.G(intValue2, "Seconds", new Object[0]);
                    } else {
                        G2 = hi6.G(intValue2 / 60, "Minutes", new Object[0]);
                    }
                    thcVar.H0(hi6.M0(2131743489, null), hi6.a0("FloodWaitTime", null, 2131750640, G2));
                    return;
                } else {
                    thcVar.H0(hi6.M0(2131743489, null), tL_error.text);
                    return;
                }
            case 2:
                thcVar.m0(tL_error);
                return;
            default:
                thcVar.r0(tL_error);
                return;
        }
    }
}
