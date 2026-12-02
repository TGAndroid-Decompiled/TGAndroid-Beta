package defpackage;

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class kdc implements Runnable {
    public final byte a;
    public final pdc b;
    public final TLRPC.TL_error c;

    public kdc(pdc pdcVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = pdcVar;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        String G;
        String G2;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        pdc pdcVar = this.b;
        switch (b) {
            case 0:
                pdcVar.B0();
                if (tL_error == null) {
                    pdcVar.getMessagesController().u4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pdcVar.getParentActivity());
                    alertDialog$Builder.j(pf6.M0(2131747545, null), new gdc(pdcVar, (byte) 3));
                    String M0 = pf6.M0(2131747150, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.U = M0;
                    pdVar.S = pf6.M0(2131743572, null);
                    Dialog showDialog = pdcVar.showDialog(pdVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error.text).intValue();
                    if (intValue < 60) {
                        G = pf6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = pf6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    pdcVar.L0(pf6.M0(2131743572, null), pf6.a0("FloodWaitTime", null, 2131750638, G));
                    return;
                } else {
                    pdcVar.L0(pf6.M0(2131743572, null), tL_error.text);
                    return;
                }
            case 1:
                pdcVar.B0();
                if (tL_error == null) {
                    if (pdcVar.getParentActivity() != null) {
                        pdcVar.l0(new fdc(pdcVar, (byte) 5));
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("CODE_INVALID")) {
                    pdcVar.D0();
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue2 = Utilities.z(tL_error.text).intValue();
                    if (intValue2 < 60) {
                        G2 = pf6.G(intValue2, "Seconds", new Object[0]);
                    } else {
                        G2 = pf6.G(intValue2 / 60, "Minutes", new Object[0]);
                    }
                    pdcVar.L0(pf6.M0(2131689472, null), pf6.a0("FloodWaitTime", null, 2131750638, G2));
                    return;
                } else {
                    pdcVar.L0(pf6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 2:
                pdcVar.w0(tL_error);
                return;
            default:
                pdcVar.r0(tL_error);
                return;
        }
    }
}
