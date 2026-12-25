package defpackage;

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class grc implements Runnable {
    public final byte a;
    public final lrc b;
    public final TLRPC.TL_error c;

    public grc(lrc lrcVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = lrcVar;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        String G;
        String G2;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        lrc lrcVar = this.b;
        switch (b) {
            case 0:
                lrcVar.E0();
                if (tL_error == null) {
                    if (lrcVar.getParentActivity() != null) {
                        lrcVar.k0(new crc(lrcVar, (byte) 4));
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("CODE_INVALID")) {
                    lrcVar.G0();
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error.text).intValue();
                    if (intValue < 60) {
                        G = uo6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = uo6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    lrcVar.O0(uo6.M0(2131689472, null), uo6.a0("FloodWaitTime", null, 2131750604, G));
                    return;
                } else {
                    lrcVar.O0(uo6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 1:
                lrcVar.E0();
                if (tL_error == null) {
                    lrcVar.getMessagesController().B4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lrcVar.getParentActivity());
                    alertDialog$Builder.j(uo6.M0(2131747396, null), new drc(lrcVar, (byte) 3));
                    String M0 = uo6.M0(2131747001, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.X = M0;
                    efVar.V = uo6.M0(2131743380, null);
                    Dialog showDialog = lrcVar.showDialog(efVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue2 = Utilities.z(tL_error.text).intValue();
                    if (intValue2 < 60) {
                        G2 = uo6.G(intValue2, "Seconds", new Object[0]);
                    } else {
                        G2 = uo6.G(intValue2 / 60, "Minutes", new Object[0]);
                    }
                    lrcVar.O0(uo6.M0(2131743380, null), uo6.a0("FloodWaitTime", null, 2131750604, G2));
                    return;
                } else {
                    lrcVar.O0(uo6.M0(2131743380, null), tL_error.text);
                    return;
                }
            case 2:
                lrcVar.s0(tL_error);
                return;
            default:
                lrcVar.y0(tL_error);
                return;
        }
    }
}
