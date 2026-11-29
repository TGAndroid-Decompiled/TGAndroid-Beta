package defpackage;

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class lac implements Runnable {
    public final byte a;
    public final rac b;
    public final TLRPC.TL_error c;

    public lac(rac racVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = racVar;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        String G;
        String G2;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        rac racVar = this.b;
        switch (b) {
            case 0:
                racVar.B0();
                if (tL_error == null) {
                    racVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(racVar.getParentActivity());
                    alertDialog$Builder.j(nd6.M0(2131747526, null), new hac(racVar, (byte) 3));
                    String M0 = nd6.M0(2131747131, null);
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.U = M0;
                    ieVar.S = nd6.M0(2131743554, null);
                    Dialog showDialog = racVar.showDialog(ieVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error.text).intValue();
                    if (intValue < 60) {
                        G = nd6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = nd6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    racVar.L0(nd6.M0(2131743554, null), nd6.a0("FloodWaitTime", null, 2131750614, G));
                    return;
                } else {
                    racVar.L0(nd6.M0(2131743554, null), tL_error.text);
                    return;
                }
            case 1:
                racVar.B0();
                if (tL_error == null) {
                    if (racVar.getParentActivity() != null) {
                        racVar.l0(new gac(racVar, (byte) 5));
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("CODE_INVALID")) {
                    racVar.D0();
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue2 = Utilities.z(tL_error.text).intValue();
                    if (intValue2 < 60) {
                        G2 = nd6.G(intValue2, "Seconds", new Object[0]);
                    } else {
                        G2 = nd6.G(intValue2 / 60, "Minutes", new Object[0]);
                    }
                    racVar.L0(nd6.M0(2131689472, null), nd6.a0("FloodWaitTime", null, 2131750614, G2));
                    return;
                } else {
                    racVar.L0(nd6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 2:
                racVar.w0(tL_error);
                return;
            default:
                racVar.r0(tL_error);
                return;
        }
    }
}
