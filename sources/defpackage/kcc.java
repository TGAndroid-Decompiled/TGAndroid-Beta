package defpackage;

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class kcc implements Runnable {
    public final byte a;
    public final pcc b;
    public final TLRPC.TL_error c;

    public kcc(pcc pccVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = pccVar;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        String G;
        String G2;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        pcc pccVar = this.b;
        switch (b) {
            case 0:
                pccVar.A0();
                if (tL_error == null) {
                    pccVar.getMessagesController().v4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pccVar.getParentActivity());
                    alertDialog$Builder.j(ue6.M0(2131747550, null), new gcc(pccVar, (byte) 3));
                    String M0 = ue6.M0(2131747155, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.U = M0;
                    hdVar.S = ue6.M0(2131743578, null);
                    Dialog showDialog = pccVar.showDialog(hdVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error.text).intValue();
                    if (intValue < 60) {
                        G = ue6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = ue6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    pccVar.K0(ue6.M0(2131743578, null), ue6.a0("FloodWaitTime", null, 2131750638, G));
                    return;
                } else {
                    pccVar.K0(ue6.M0(2131743578, null), tL_error.text);
                    return;
                }
            case 1:
                pccVar.A0();
                if (tL_error == null) {
                    if (pccVar.getParentActivity() != null) {
                        pccVar.k0(new fcc(pccVar, (byte) 5));
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("CODE_INVALID")) {
                    pccVar.C0();
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue2 = Utilities.z(tL_error.text).intValue();
                    if (intValue2 < 60) {
                        G2 = ue6.G(intValue2, "Seconds", new Object[0]);
                    } else {
                        G2 = ue6.G(intValue2 / 60, "Minutes", new Object[0]);
                    }
                    pccVar.K0(ue6.M0(2131689472, null), ue6.a0("FloodWaitTime", null, 2131750638, G2));
                    return;
                } else {
                    pccVar.K0(ue6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 2:
                pccVar.v0(tL_error);
                return;
            default:
                pccVar.q0(tL_error);
                return;
        }
    }
}
