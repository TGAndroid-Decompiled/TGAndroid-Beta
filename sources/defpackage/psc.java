package defpackage;

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class psc implements Runnable {
    public final byte a;
    public final usc b;
    public final TLRPC.TL_error c;

    public psc(usc uscVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = uscVar;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        String G;
        String G2;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        usc uscVar = this.b;
        switch (b) {
            case 0:
                uscVar.E0();
                if (tL_error == null) {
                    if (uscVar.getParentActivity() != null) {
                        uscVar.k0(new lsc(uscVar, (byte) 4));
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("CODE_INVALID")) {
                    uscVar.G0();
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error.text).intValue();
                    if (intValue < 60) {
                        G = xo6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = xo6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    uscVar.O0(xo6.M0(2131689472, null), xo6.a0("FloodWaitTime", null, 2131750604, G));
                    return;
                } else {
                    uscVar.O0(xo6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 1:
                uscVar.E0();
                if (tL_error == null) {
                    uscVar.getMessagesController().A4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(uscVar.getParentActivity());
                    alertDialog$Builder.j(xo6.M0(2131747393, null), new msc(uscVar, (byte) 3));
                    String M0 = xo6.M0(2131746998, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.X = M0;
                    efVar.V = xo6.M0(2131743377, null);
                    Dialog showDialog = uscVar.showDialog(efVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue2 = Utilities.z(tL_error.text).intValue();
                    if (intValue2 < 60) {
                        G2 = xo6.G(intValue2, "Seconds", new Object[0]);
                    } else {
                        G2 = xo6.G(intValue2 / 60, "Minutes", new Object[0]);
                    }
                    uscVar.O0(xo6.M0(2131743377, null), xo6.a0("FloodWaitTime", null, 2131750604, G2));
                    return;
                } else {
                    uscVar.O0(xo6.M0(2131743377, null), tL_error.text);
                    return;
                }
            case 2:
                uscVar.s0(tL_error);
                return;
            default:
                uscVar.y0(tL_error);
                return;
        }
    }
}
