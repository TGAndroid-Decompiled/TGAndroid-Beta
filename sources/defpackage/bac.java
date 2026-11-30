package defpackage;

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class bac implements Runnable {
    public final byte a;
    public final gac b;
    public final TLRPC.TL_error c;

    public bac(gac gacVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = gacVar;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        String G;
        String G2;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        gac gacVar = this.b;
        switch (b) {
            case 0:
                gacVar.A0();
                if (tL_error == null) {
                    gacVar.getMessagesController().v4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gacVar.getParentActivity());
                    alertDialog$Builder.j(sc6.M0(2131747550, null), new x9c(gacVar, (byte) 3));
                    String M0 = sc6.M0(2131747155, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.U = M0;
                    hdVar.S = sc6.M0(2131743578, null);
                    Dialog showDialog = gacVar.showDialog(hdVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error.text).intValue();
                    if (intValue < 60) {
                        G = sc6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = sc6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    gacVar.K0(sc6.M0(2131743578, null), sc6.a0("FloodWaitTime", null, 2131750638, G));
                    return;
                } else {
                    gacVar.K0(sc6.M0(2131743578, null), tL_error.text);
                    return;
                }
            case 1:
                gacVar.A0();
                if (tL_error == null) {
                    if (gacVar.getParentActivity() != null) {
                        gacVar.j0(new w9c(gacVar, (byte) 5));
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("CODE_INVALID")) {
                    gacVar.C0();
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue2 = Utilities.z(tL_error.text).intValue();
                    if (intValue2 < 60) {
                        G2 = sc6.G(intValue2, "Seconds", new Object[0]);
                    } else {
                        G2 = sc6.G(intValue2 / 60, "Minutes", new Object[0]);
                    }
                    gacVar.K0(sc6.M0(2131689472, null), sc6.a0("FloodWaitTime", null, 2131750638, G2));
                    return;
                } else {
                    gacVar.K0(sc6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 2:
                gacVar.u0(tL_error);
                return;
            default:
                gacVar.p0(tL_error);
                return;
        }
    }
}
