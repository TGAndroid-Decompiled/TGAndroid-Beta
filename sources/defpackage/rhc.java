package defpackage;

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class rhc implements Runnable {
    public final byte a;
    public final vhc b;
    public final TLRPC.TL_error c;

    public rhc(vhc vhcVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = vhcVar;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        String G;
        String G2;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        vhc vhcVar = this.b;
        switch (b) {
            case 0:
                vhcVar.x0();
                if (tL_error == null) {
                    if (vhcVar.getParentActivity() != null) {
                        vhcVar.e0(new nhc(vhcVar, (byte) 4));
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("CODE_INVALID")) {
                    vhcVar.z0();
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error.text).intValue();
                    if (intValue < 60) {
                        G = ii6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = ii6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    vhcVar.H0(ii6.M0(2131689472, null), ii6.a0("FloodWaitTime", null, 2131750640, G));
                    return;
                } else {
                    vhcVar.H0(ii6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 1:
                vhcVar.x0();
                if (tL_error == null) {
                    vhcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vhcVar.getParentActivity());
                    alertDialog$Builder.j(ii6.M0(2131747473, null), new ohc(vhcVar, (byte) 3));
                    String M0 = ii6.M0(2131747078, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.U = M0;
                    deVar.S = ii6.M0(2131743489, null);
                    Dialog showDialog = vhcVar.showDialog(deVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue2 = Utilities.z(tL_error.text).intValue();
                    if (intValue2 < 60) {
                        G2 = ii6.G(intValue2, "Seconds", new Object[0]);
                    } else {
                        G2 = ii6.G(intValue2 / 60, "Minutes", new Object[0]);
                    }
                    vhcVar.H0(ii6.M0(2131743489, null), ii6.a0("FloodWaitTime", null, 2131750640, G2));
                    return;
                } else {
                    vhcVar.H0(ii6.M0(2131743489, null), tL_error.text);
                    return;
                }
            case 2:
                vhcVar.m0(tL_error);
                return;
            default:
                vhcVar.r0(tL_error);
                return;
        }
    }
}
