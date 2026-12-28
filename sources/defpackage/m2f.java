package defpackage;

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class m2f implements Runnable {
    public final byte a;
    public final q2f b;
    public final TLRPC.TL_error c;

    public m2f(q2f q2fVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = q2fVar;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        String G;
        String G2;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        q2f q2fVar = this.b;
        switch (b) {
            case 0:
                q2fVar.E0();
                if (tL_error == null) {
                    if (q2fVar.getParentActivity() != null) {
                        q2fVar.l0(new i2f(q2fVar, (byte) 5));
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("CODE_INVALID")) {
                    q2fVar.G0();
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.A(tL_error.text).intValue();
                    if (intValue < 60) {
                        G = ki6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = ki6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    q2fVar.O0(ki6.M0(2131689472, null), ki6.a0("FloodWaitTime", null, 2131750604, G));
                    return;
                } else {
                    q2fVar.O0(ki6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 1:
                q2fVar.E0();
                if (tL_error == null) {
                    q2fVar.getMessagesController().C4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(q2fVar.getParentActivity());
                    alertDialog$Builder.j(ki6.M0(2131747396, null), new j2f(q2fVar, (byte) 2));
                    String M0 = ki6.M0(2131747001, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.X = M0;
                    zeVar.V = ki6.M0(2131743380, null);
                    Dialog showDialog = q2fVar.showDialog(zeVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue2 = Utilities.A(tL_error.text).intValue();
                    if (intValue2 < 60) {
                        G2 = ki6.G(intValue2, "Seconds", new Object[0]);
                    } else {
                        G2 = ki6.G(intValue2 / 60, "Minutes", new Object[0]);
                    }
                    q2fVar.O0(ki6.M0(2131743380, null), ki6.a0("FloodWaitTime", null, 2131750604, G2));
                    return;
                } else {
                    q2fVar.O0(ki6.M0(2131743380, null), tL_error.text);
                    return;
                }
            case 2:
                q2fVar.t0(tL_error);
                return;
            default:
                q2fVar.y0(tL_error);
                return;
        }
    }
}
