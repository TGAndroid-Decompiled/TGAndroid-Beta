package defpackage;

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class iqc implements Runnable {
    public final byte a;
    public final mqc b;
    public final TLRPC.TL_error c;

    public iqc(mqc mqcVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = mqcVar;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        String G;
        String G2;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        mqc mqcVar = this.b;
        switch (b) {
            case 0:
                mqcVar.E0();
                if (tL_error == null) {
                    if (mqcVar.getParentActivity() != null) {
                        mqcVar.k0(new eqc(mqcVar, (byte) 4));
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("CODE_INVALID")) {
                    mqcVar.G0();
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error.text).intValue();
                    if (intValue < 60) {
                        G = on6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = on6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    mqcVar.O0(on6.M0(2131689472, null), on6.a0("FloodWaitTime", null, 2131750640, G));
                    return;
                } else {
                    mqcVar.O0(on6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 1:
                mqcVar.E0();
                if (tL_error == null) {
                    mqcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mqcVar.getParentActivity());
                    alertDialog$Builder.j(on6.M0(2131747437, null), new fqc(mqcVar, (byte) 3));
                    String M0 = on6.M0(2131747042, null);
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.X = M0;
                    eeVar.V = on6.M0(2131743453, null);
                    Dialog showDialog = mqcVar.showDialog(eeVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue2 = Utilities.z(tL_error.text).intValue();
                    if (intValue2 < 60) {
                        G2 = on6.G(intValue2, "Seconds", new Object[0]);
                    } else {
                        G2 = on6.G(intValue2 / 60, "Minutes", new Object[0]);
                    }
                    mqcVar.O0(on6.M0(2131743453, null), on6.a0("FloodWaitTime", null, 2131750640, G2));
                    return;
                } else {
                    mqcVar.O0(on6.M0(2131743453, null), tL_error.text);
                    return;
                }
            case 2:
                mqcVar.s0(tL_error);
                return;
            default:
                mqcVar.x0(tL_error);
                return;
        }
    }
}
