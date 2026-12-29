package defpackage;

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class e6f implements Runnable {
    public final byte a;
    public final i6f b;
    public final TLRPC.TL_error c;

    public e6f(i6f i6fVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = i6fVar;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        String G;
        String G2;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        i6f i6fVar = this.b;
        switch (b) {
            case 0:
                i6fVar.E0();
                if (tL_error == null) {
                    if (i6fVar.getParentActivity() != null) {
                        i6fVar.l0(new a6f(i6fVar, (byte) 5));
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("CODE_INVALID")) {
                    i6fVar.G0();
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.A(tL_error.text).intValue();
                    if (intValue < 60) {
                        G = fj6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = fj6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    i6fVar.O0(fj6.M0(2131689472, null), fj6.a0("FloodWaitTime", null, 2131750604, G));
                    return;
                } else {
                    i6fVar.O0(fj6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 1:
                i6fVar.E0();
                if (tL_error == null) {
                    i6fVar.getMessagesController().A4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(i6fVar.getParentActivity());
                    alertDialog$Builder.j(fj6.M0(2131747363, null), new b6f(i6fVar, (byte) 2));
                    String M0 = fj6.M0(2131746968, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.X = M0;
                    zeVar.V = fj6.M0(2131743346, null);
                    Dialog showDialog = i6fVar.showDialog(zeVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue2 = Utilities.A(tL_error.text).intValue();
                    if (intValue2 < 60) {
                        G2 = fj6.G(intValue2, "Seconds", new Object[0]);
                    } else {
                        G2 = fj6.G(intValue2 / 60, "Minutes", new Object[0]);
                    }
                    i6fVar.O0(fj6.M0(2131743346, null), fj6.a0("FloodWaitTime", null, 2131750604, G2));
                    return;
                } else {
                    i6fVar.O0(fj6.M0(2131743346, null), tL_error.text);
                    return;
                }
            case 2:
                i6fVar.t0(tL_error);
                return;
            default:
                i6fVar.y0(tL_error);
                return;
        }
    }
}
