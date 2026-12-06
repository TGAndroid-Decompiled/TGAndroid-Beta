package defpackage;

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class gfc implements Runnable {
    public final byte a;
    public final lfc b;
    public final TLRPC.TL_error c;

    public gfc(lfc lfcVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = lfcVar;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        String G;
        String G2;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        lfc lfcVar = this.b;
        switch (b) {
            case 0:
                lfcVar.B0();
                if (tL_error == null) {
                    lfcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lfcVar.getParentActivity());
                    alertDialog$Builder.j(fg6.M0(2131747506, null), new cfc(lfcVar, (byte) 3));
                    String M0 = fg6.M0(2131747111, null);
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.U = M0;
                    wdVar.S = fg6.M0(2131743528, null);
                    Dialog showDialog = lfcVar.showDialog(wdVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error.text).intValue();
                    if (intValue < 60) {
                        G = fg6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = fg6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    lfcVar.L0(fg6.M0(2131743528, null), fg6.a0("FloodWaitTime", null, 2131750639, G));
                    return;
                } else {
                    lfcVar.L0(fg6.M0(2131743528, null), tL_error.text);
                    return;
                }
            case 1:
                lfcVar.B0();
                if (tL_error == null) {
                    if (lfcVar.getParentActivity() != null) {
                        lfcVar.l0(new bfc(lfcVar, (byte) 5));
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("CODE_INVALID")) {
                    lfcVar.D0();
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue2 = Utilities.z(tL_error.text).intValue();
                    if (intValue2 < 60) {
                        G2 = fg6.G(intValue2, "Seconds", new Object[0]);
                    } else {
                        G2 = fg6.G(intValue2 / 60, "Minutes", new Object[0]);
                    }
                    lfcVar.L0(fg6.M0(2131689472, null), fg6.a0("FloodWaitTime", null, 2131750639, G2));
                    return;
                } else {
                    lfcVar.L0(fg6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 2:
                lfcVar.w0(tL_error);
                return;
            default:
                lfcVar.r0(tL_error);
                return;
        }
    }
}
