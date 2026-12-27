package defpackage;

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class tbe implements Runnable {
    public final byte a;
    public final ybe b;
    public final TLRPC.TL_error c;

    public tbe(ybe ybeVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = ybeVar;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        String G;
        String G2;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        ybe ybeVar = this.b;
        switch (b) {
            case 0:
                ybeVar.E0();
                if (tL_error == null) {
                    if (ybeVar.getParentActivity() != null) {
                        ybeVar.l0(new pbe(ybeVar, (byte) 4));
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("CODE_INVALID")) {
                    ybeVar.G0();
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error.text).intValue();
                    if (intValue < 60) {
                        G = qo6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = qo6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    ybeVar.O0(qo6.M0(2131689472, null), qo6.a0("FloodWaitTime", null, 2131750604, G));
                    return;
                } else {
                    ybeVar.O0(qo6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 1:
                ybeVar.E0();
                if (tL_error == null) {
                    ybeVar.getMessagesController().C4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ybeVar.getParentActivity());
                    alertDialog$Builder.j(qo6.M0(2131747396, null), new qbe(ybeVar, (byte) 3));
                    String M0 = qo6.M0(2131747001, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.X = M0;
                    dfVar.V = qo6.M0(2131743380, null);
                    Dialog showDialog = ybeVar.showDialog(dfVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue2 = Utilities.z(tL_error.text).intValue();
                    if (intValue2 < 60) {
                        G2 = qo6.G(intValue2, "Seconds", new Object[0]);
                    } else {
                        G2 = qo6.G(intValue2 / 60, "Minutes", new Object[0]);
                    }
                    ybeVar.O0(qo6.M0(2131743380, null), qo6.a0("FloodWaitTime", null, 2131750604, G2));
                    return;
                } else {
                    ybeVar.O0(qo6.M0(2131743380, null), tL_error.text);
                    return;
                }
            case 2:
                ybeVar.t0(tL_error);
                return;
            default:
                ybeVar.y0(tL_error);
                return;
        }
    }
}
