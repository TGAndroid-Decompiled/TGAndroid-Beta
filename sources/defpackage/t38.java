package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class t38 implements RequestDelegate {
    public final byte a;
    public final w38 b;

    public t38(w38 w38Var, byte b) {
        this.a = b;
        this.b = w38Var;
    }

    @Override
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final w38 w38Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                w38 w38Var2 = w38Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) w38Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new t38(w38Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.c(new qf7(w38Var2, w38Var2.b, w38Var2.d, (byte) 24));
                                return;
                            default:
                                w38 w38Var3 = w38Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                g48 g48Var = w38Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) g48Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new t38(w38Var3, (byte) 4), 8);
                                    return;
                                }
                                if (g48Var.E == null) {
                                    g48Var.E = new TL_account.authorizationForm();
                                }
                                w38Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 1:
                hl.d3(new u38(w38Var, tLObject, tL_error));
                return;
            case 2:
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                w38 w38Var2 = w38Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) w38Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new t38(w38Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.c(new qf7(w38Var2, w38Var2.b, w38Var2.d, (byte) 24));
                                return;
                            default:
                                w38 w38Var3 = w38Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                g48 g48Var = w38Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) g48Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new t38(w38Var3, (byte) 4), 8);
                                    return;
                                }
                                if (g48Var.E == null) {
                                    g48Var.E = new TL_account.authorizationForm();
                                }
                                w38Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 3:
                hl.d3(new u38(w38Var, tL_error, tLObject, (byte) 1));
                return;
            default:
                hl.d3(new u38(w38Var, tL_error, tLObject, (byte) 2));
                return;
        }
    }
}
