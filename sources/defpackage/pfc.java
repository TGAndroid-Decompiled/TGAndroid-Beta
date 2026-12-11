package defpackage;

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class pfc implements Runnable {
    public final byte a;
    public final tfc b;
    public final TLRPC.TL_error c;

    public pfc(tfc tfcVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = tfcVar;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        String G;
        String G2;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        tfc tfcVar = this.b;
        switch (b) {
            case 0:
                tfcVar.x0();
                if (tL_error == null) {
                    if (tfcVar.getParentActivity() != null) {
                        tfcVar.e0(new lfc(tfcVar, (byte) 4));
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("CODE_INVALID")) {
                    tfcVar.z0();
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error.text).intValue();
                    if (intValue < 60) {
                        G = jh6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = jh6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    tfcVar.H0(jh6.M0(2131689472, null), jh6.a0("FloodWaitTime", null, 2131750640, G));
                    return;
                } else {
                    tfcVar.H0(jh6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 1:
                tfcVar.x0();
                if (tL_error == null) {
                    tfcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tfcVar.getParentActivity());
                    alertDialog$Builder.j(jh6.M0(2131747489, null), new mfc(tfcVar, (byte) 3));
                    String M0 = jh6.M0(2131747094, null);
                    ce ceVar = alertDialog$Builder.a;
                    ceVar.U = M0;
                    ceVar.S = jh6.M0(2131743505, null);
                    Dialog showDialog = tfcVar.showDialog(ceVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue2 = Utilities.z(tL_error.text).intValue();
                    if (intValue2 < 60) {
                        G2 = jh6.G(intValue2, "Seconds", new Object[0]);
                    } else {
                        G2 = jh6.G(intValue2 / 60, "Minutes", new Object[0]);
                    }
                    tfcVar.H0(jh6.M0(2131743505, null), jh6.a0("FloodWaitTime", null, 2131750640, G2));
                    return;
                } else {
                    tfcVar.H0(jh6.M0(2131743505, null), tL_error.text);
                    return;
                }
            case 2:
                tfcVar.m0(tL_error);
                return;
            default:
                tfcVar.r0(tL_error);
                return;
        }
    }
}
