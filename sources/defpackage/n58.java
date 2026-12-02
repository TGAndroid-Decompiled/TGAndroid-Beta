package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class n58 implements RequestDelegate {
    public final byte a;
    public final q58 b;

    public n58(q58 q58Var, byte b) {
        this.a = b;
        this.b = q58Var;
    }

    @Override
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final q58 q58Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                q58 q58Var2 = q58Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) q58Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new n58(q58Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.c(new uh7(q58Var2, q58Var2.b, q58Var2.d, (byte) 24));
                                return;
                            default:
                                q58 q58Var3 = q58Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                b68 b68Var = q58Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) b68Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new n58(q58Var3, (byte) 4), 8);
                                    return;
                                }
                                if (b68Var.E == null) {
                                    b68Var.E = new TL_account.authorizationForm();
                                }
                                q58Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 1:
                ol.d3(new o58(q58Var, tLObject, tL_error));
                return;
            case 2:
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                q58 q58Var2 = q58Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) q58Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new n58(q58Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.c(new uh7(q58Var2, q58Var2.b, q58Var2.d, (byte) 24));
                                return;
                            default:
                                q58 q58Var3 = q58Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                b68 b68Var = q58Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) b68Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new n58(q58Var3, (byte) 4), 8);
                                    return;
                                }
                                if (b68Var.E == null) {
                                    b68Var.E = new TL_account.authorizationForm();
                                }
                                q58Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 3:
                ol.d3(new o58(q58Var, tL_error, tLObject, (byte) 1));
                return;
            default:
                ol.d3(new o58(q58Var, tL_error, tLObject, (byte) 2));
                return;
        }
    }
}
