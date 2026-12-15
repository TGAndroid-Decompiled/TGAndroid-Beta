package defpackage;

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ihc implements Runnable {
    public final byte a;
    public final mhc b;
    public final TLRPC.TL_error c;

    public ihc(mhc mhcVar, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = mhcVar;
        this.c = tL_error;
    }

    @Override
    public final void run() {
        String G;
        String G2;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        mhc mhcVar = this.b;
        switch (b) {
            case 0:
                mhcVar.x0();
                if (tL_error == null) {
                    if (mhcVar.getParentActivity() != null) {
                        mhcVar.e0(new ehc(mhcVar, (byte) 4));
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("CODE_INVALID")) {
                    mhcVar.z0();
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error.text).intValue();
                    if (intValue < 60) {
                        G = fi6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = fi6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    mhcVar.H0(fi6.M0(2131689472, null), fi6.a0("FloodWaitTime", null, 2131750640, G));
                    return;
                } else {
                    mhcVar.H0(fi6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 1:
                mhcVar.x0();
                if (tL_error == null) {
                    mhcVar.getMessagesController().w4(0L, "VALIDATE_PASSWORD");
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mhcVar.getParentActivity());
                    alertDialog$Builder.j(fi6.M0(2131747473, null), new fhc(mhcVar, (byte) 3));
                    String M0 = fi6.M0(2131747078, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.U = M0;
                    deVar.S = fi6.M0(2131743489, null);
                    Dialog showDialog = mhcVar.showDialog(deVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
                    int intValue2 = Utilities.z(tL_error.text).intValue();
                    if (intValue2 < 60) {
                        G2 = fi6.G(intValue2, "Seconds", new Object[0]);
                    } else {
                        G2 = fi6.G(intValue2 / 60, "Minutes", new Object[0]);
                    }
                    mhcVar.H0(fi6.M0(2131743489, null), fi6.a0("FloodWaitTime", null, 2131750640, G2));
                    return;
                } else {
                    mhcVar.H0(fi6.M0(2131743489, null), tL_error.text);
                    return;
                }
            case 2:
                mhcVar.m0(tL_error);
                return;
            default:
                mhcVar.r0(tL_error);
                return;
        }
    }
}
