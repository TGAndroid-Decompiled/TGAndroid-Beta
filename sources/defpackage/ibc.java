package defpackage;

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ibc implements Runnable {
    public final byte a;
    public final nbc b;
    public final TLRPC.TL_error c;

    public ibc(nbc nbcVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = nbcVar;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        String G;
        String G2;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        nbc nbcVar = this.b;
        switch (b) {
            case 0:
                nbcVar.A0();
                if (tL_error == null) {
                    nbcVar.getMessagesController().v4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nbcVar.getParentActivity());
                    alertDialog$Builder.j(xd6.M0(2131747550, null), new ebc(nbcVar, (byte) 3));
                    String M0 = xd6.M0(2131747155, null);
                    id idVar = alertDialog$Builder.a;
                    idVar.U = M0;
                    idVar.S = xd6.M0(2131743578, null);
                    Dialog showDialog = nbcVar.showDialog(idVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error.text).intValue();
                    if (intValue < 60) {
                        G = xd6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = xd6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    nbcVar.K0(xd6.M0(2131743578, null), xd6.a0("FloodWaitTime", null, 2131750638, G));
                    return;
                } else {
                    nbcVar.K0(xd6.M0(2131743578, null), tL_error.text);
                    return;
                }
            case 1:
                nbcVar.A0();
                if (tL_error == null) {
                    if (nbcVar.getParentActivity() != null) {
                        nbcVar.k0(new dbc(nbcVar, (byte) 5));
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("CODE_INVALID")) {
                    nbcVar.C0();
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue2 = Utilities.z(tL_error.text).intValue();
                    if (intValue2 < 60) {
                        G2 = xd6.G(intValue2, "Seconds", new Object[0]);
                    } else {
                        G2 = xd6.G(intValue2 / 60, "Minutes", new Object[0]);
                    }
                    nbcVar.K0(xd6.M0(2131689472, null), xd6.a0("FloodWaitTime", null, 2131750638, G2));
                    return;
                } else {
                    nbcVar.K0(xd6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 2:
                nbcVar.v0(tL_error);
                return;
            default:
                nbcVar.q0(tL_error);
                return;
        }
    }
}
