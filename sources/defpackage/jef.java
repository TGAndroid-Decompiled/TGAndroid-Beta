package defpackage;

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class jef implements Runnable {
    public final byte a;
    public final nef b;
    public final jxb c;

    public jef(nef nefVar, jxb jxbVar, byte b) {
        this.a = b;
        this.b = nefVar;
        this.c = jxbVar;
    }

    @Override
    public final void run() {
        String G;
        String G2;
        byte b = this.a;
        jxb jxbVar = this.c;
        nef nefVar = this.b;
        switch (b) {
            case 0:
                nefVar.D0();
                if (jxbVar == null) {
                    nefVar.getMessagesController().A4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nefVar.getParentActivity());
                    alertDialog$Builder.j(rf6.M0(2131747363, null), new gef(nefVar, (byte) 2));
                    String M0 = rf6.M0(2131746968, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.X = M0;
                    bfVar.V = rf6.M0(2131743344, null);
                    Dialog showDialog = nefVar.showDialog(bfVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                } else if (jxbVar.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.A(jxbVar.text).intValue();
                    if (intValue < 60) {
                        G = rf6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = rf6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    nefVar.O0(rf6.M0(2131743344, null), rf6.a0("FloodWaitTime", null, 2131750604, G));
                    return;
                } else {
                    nefVar.O0(rf6.M0(2131743344, null), jxbVar.text);
                    return;
                }
            case 1:
                nefVar.D0();
                if (jxbVar == null) {
                    if (nefVar.getParentActivity() != null) {
                        nefVar.k0(new fef(nefVar, (byte) 5));
                        return;
                    }
                    return;
                } else if (jxbVar.text.startsWith("CODE_INVALID")) {
                    nefVar.F0();
                    return;
                } else if (jxbVar.text.startsWith("FLOOD_WAIT")) {
                    int intValue2 = Utilities.A(jxbVar.text).intValue();
                    if (intValue2 < 60) {
                        G2 = rf6.G(intValue2, "Seconds", new Object[0]);
                    } else {
                        G2 = rf6.G(intValue2 / 60, "Minutes", new Object[0]);
                    }
                    nefVar.O0(rf6.M0(2131689472, null), rf6.a0("FloodWaitTime", null, 2131750604, G2));
                    return;
                } else {
                    nefVar.O0(rf6.M0(2131689472, null), jxbVar.text);
                    return;
                }
            case 2:
                nefVar.s0(jxbVar);
                return;
            default:
                nefVar.x0(jxbVar);
                return;
        }
    }
}
