package defpackage;

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class agc implements Runnable {
    public final byte a;
    public final fgc b;
    public final TLRPC.TL_error c;

    public agc(fgc fgcVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = fgcVar;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        String G;
        String G2;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        fgc fgcVar = this.b;
        switch (b) {
            case 0:
                fgcVar.B0();
                if (tL_error == null) {
                    fgcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(fgcVar.getParentActivity());
                    alertDialog$Builder.j(kh6.M0(2131747497, null), new wfc(fgcVar, (byte) 3));
                    String M0 = kh6.M0(2131747102, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.U = M0;
                    deVar.S = kh6.M0(2131743519, null);
                    Dialog showDialog = fgcVar.showDialog(deVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error.text).intValue();
                    if (intValue < 60) {
                        G = kh6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = kh6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    fgcVar.L0(kh6.M0(2131743519, null), kh6.a0("FloodWaitTime", null, 2131750639, G));
                    return;
                } else {
                    fgcVar.L0(kh6.M0(2131743519, null), tL_error.text);
                    return;
                }
            case 1:
                fgcVar.B0();
                if (tL_error == null) {
                    if (fgcVar.getParentActivity() != null) {
                        fgcVar.l0(new vfc(fgcVar, (byte) 5));
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("CODE_INVALID")) {
                    fgcVar.D0();
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue2 = Utilities.z(tL_error.text).intValue();
                    if (intValue2 < 60) {
                        G2 = kh6.G(intValue2, "Seconds", new Object[0]);
                    } else {
                        G2 = kh6.G(intValue2 / 60, "Minutes", new Object[0]);
                    }
                    fgcVar.L0(kh6.M0(2131689472, null), kh6.a0("FloodWaitTime", null, 2131750639, G2));
                    return;
                } else {
                    fgcVar.L0(kh6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 2:
                fgcVar.w0(tL_error);
                return;
            default:
                fgcVar.r0(tL_error);
                return;
        }
    }
}
