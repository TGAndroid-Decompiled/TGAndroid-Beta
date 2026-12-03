package defpackage;

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class jdc implements Runnable {
    public final byte a;
    public final odc b;
    public final TLRPC.TL_error c;

    public jdc(odc odcVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = odcVar;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        String G;
        String G2;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        odc odcVar = this.b;
        switch (b) {
            case 0:
                odcVar.B0();
                if (tL_error == null) {
                    odcVar.getMessagesController().u4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(odcVar.getParentActivity());
                    alertDialog$Builder.j(of6.M0(2131747545, null), new fdc(odcVar, (byte) 3));
                    String M0 = of6.M0(2131747150, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.U = M0;
                    pdVar.S = of6.M0(2131743572, null);
                    Dialog showDialog = odcVar.showDialog(pdVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error.text).intValue();
                    if (intValue < 60) {
                        G = of6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = of6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    odcVar.L0(of6.M0(2131743572, null), of6.a0("FloodWaitTime", null, 2131750638, G));
                    return;
                } else {
                    odcVar.L0(of6.M0(2131743572, null), tL_error.text);
                    return;
                }
            case 1:
                odcVar.B0();
                if (tL_error == null) {
                    if (odcVar.getParentActivity() != null) {
                        odcVar.l0(new edc(odcVar, (byte) 5));
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("CODE_INVALID")) {
                    odcVar.D0();
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue2 = Utilities.z(tL_error.text).intValue();
                    if (intValue2 < 60) {
                        G2 = of6.G(intValue2, "Seconds", new Object[0]);
                    } else {
                        G2 = of6.G(intValue2 / 60, "Minutes", new Object[0]);
                    }
                    odcVar.L0(of6.M0(2131689472, null), of6.a0("FloodWaitTime", null, 2131750638, G2));
                    return;
                } else {
                    odcVar.L0(of6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 2:
                odcVar.w0(tL_error);
                return;
            default:
                odcVar.r0(tL_error);
                return;
        }
    }
}
