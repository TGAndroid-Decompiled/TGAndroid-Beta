package defpackage;

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ncc implements Runnable {
    public final byte a;
    public final scc b;
    public final TLRPC.TL_error c;

    public ncc(scc sccVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = sccVar;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        String G;
        String G2;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        scc sccVar = this.b;
        switch (b) {
            case 0:
                sccVar.A0();
                if (tL_error == null) {
                    sccVar.getMessagesController().v4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sccVar.getParentActivity());
                    alertDialog$Builder.j(ve6.M0(2131747550, null), new jcc(sccVar, (byte) 3));
                    String M0 = ve6.M0(2131747155, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.U = M0;
                    hdVar.S = ve6.M0(2131743578, null);
                    Dialog showDialog = sccVar.showDialog(hdVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error.text).intValue();
                    if (intValue < 60) {
                        G = ve6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = ve6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    sccVar.K0(ve6.M0(2131743578, null), ve6.a0("FloodWaitTime", null, 2131750638, G));
                    return;
                } else {
                    sccVar.K0(ve6.M0(2131743578, null), tL_error.text);
                    return;
                }
            case 1:
                sccVar.A0();
                if (tL_error == null) {
                    if (sccVar.getParentActivity() != null) {
                        sccVar.k0(new icc(sccVar, (byte) 5));
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("CODE_INVALID")) {
                    sccVar.C0();
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue2 = Utilities.z(tL_error.text).intValue();
                    if (intValue2 < 60) {
                        G2 = ve6.G(intValue2, "Seconds", new Object[0]);
                    } else {
                        G2 = ve6.G(intValue2 / 60, "Minutes", new Object[0]);
                    }
                    sccVar.K0(ve6.M0(2131689472, null), ve6.a0("FloodWaitTime", null, 2131750638, G2));
                    return;
                } else {
                    sccVar.K0(ve6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 2:
                sccVar.v0(tL_error);
                return;
            default:
                sccVar.q0(tL_error);
                return;
        }
    }
}
