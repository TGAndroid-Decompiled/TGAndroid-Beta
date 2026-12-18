package defpackage;

import android.app.Dialog;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ln7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ln7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ln7.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ln7.b():void");
    }

    private final void c() {
        String G;
        lg8 lg8Var = (lg8) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        lg8Var.I1();
        if (tL_error == null) {
            TLRPC.TL_auth_passwordRecovery tL_auth_passwordRecovery = (TLRPC.TL_auth_passwordRecovery) tLObject;
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lg8Var.getParentActivity());
            String a0 = on6.a0("RestoreEmailSent", null, 2131745683, tL_auth_passwordRecovery.email_pattern);
            ee eeVar = alertDialog$Builder.a;
            eeVar.X = a0;
            eeVar.V = on6.M0(2131745681, null);
            alertDialog$Builder.j(on6.M0(2131747437, null), new mt6(lg8Var, tL_auth_passwordRecovery, (byte) 18));
            Dialog showDialog = lg8Var.showDialog(eeVar);
            if (showDialog != null) {
                showDialog.setCanceledOnTouchOutside(false);
                showDialog.setCancelable(false);
            }
        } else if (tL_error.text.startsWith("FLOOD_WAIT")) {
            int intValue = Utilities.z(tL_error.text).intValue();
            if (intValue < 60) {
                G = on6.G(intValue, "Seconds", new Object[0]);
            } else {
                G = on6.G(intValue / 60, "Minutes", new Object[0]);
            }
            lg8Var.X1(on6.M0(2131689472, null), on6.a0("FloodWaitTime", null, 2131750640, G));
        } else {
            lg8Var.X1(on6.M0(2131689472, null), tL_error.text);
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ln7.run():void");
    }

    public ln7(Object obj, String str, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
    }
}
