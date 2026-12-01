package defpackage;

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class pcc implements Runnable {
    public final byte a;
    public final ucc b;
    public final TLRPC.TL_error c;

    public pcc(ucc uccVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = uccVar;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        String G;
        String G2;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        ucc uccVar = this.b;
        switch (b) {
            case 0:
                uccVar.B0();
                if (tL_error == null) {
                    uccVar.getMessagesController().v4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(uccVar.getParentActivity());
                    alertDialog$Builder.j(ue6.M0(2131747548, null), new lcc(uccVar, (byte) 3));
                    String M0 = ue6.M0(2131747153, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.U = M0;
                    hdVar.S = ue6.M0(2131743576, null);
                    Dialog showDialog = uccVar.showDialog(hdVar);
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
                    uccVar.L0(ue6.M0(2131743576, null), ue6.a0("FloodWaitTime", null, 2131750638, G));
                    return;
                } else {
                    uccVar.L0(ue6.M0(2131743576, null), tL_error.text);
                    return;
                }
            case 1:
                uccVar.B0();
                if (tL_error == null) {
                    if (uccVar.getParentActivity() != null) {
                        uccVar.l0(new kcc(uccVar, (byte) 5));
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("CODE_INVALID")) {
                    uccVar.D0();
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue2 = Utilities.z(tL_error.text).intValue();
                    if (intValue2 < 60) {
                        G2 = ue6.G(intValue2, "Seconds", new Object[0]);
                    } else {
                        G2 = ue6.G(intValue2 / 60, "Minutes", new Object[0]);
                    }
                    uccVar.L0(ue6.M0(2131689472, null), ue6.a0("FloodWaitTime", null, 2131750638, G2));
                    return;
                } else {
                    uccVar.L0(ue6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 2:
                uccVar.w0(tL_error);
                return;
            default:
                uccVar.r0(tL_error);
                return;
        }
    }
}
