package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class t48 implements RequestDelegate {
    public final byte a;
    public final w48 b;

    public t48(w48 w48Var, byte b) {
        this.a = b;
        this.b = w48Var;
    }

    @Override
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final w48 w48Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                w48 w48Var2 = w48Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) w48Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new t48(w48Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.c(new yg7(w48Var2, w48Var2.b, w48Var2.d, (byte) 23));
                                return;
                            default:
                                w48 w48Var3 = w48Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                h58 h58Var = w48Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) h58Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new t48(w48Var3, (byte) 4), 8);
                                    return;
                                }
                                if (h58Var.E == null) {
                                    h58Var.E = new TL_account.authorizationForm();
                                }
                                w48Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 1:
                gl.d3(new u48(w48Var, tLObject, tL_error));
                return;
            case 2:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                w48 w48Var2 = w48Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) w48Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new t48(w48Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.c(new yg7(w48Var2, w48Var2.b, w48Var2.d, (byte) 23));
                                return;
                            default:
                                w48 w48Var3 = w48Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                h58 h58Var = w48Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) h58Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new t48(w48Var3, (byte) 4), 8);
                                    return;
                                }
                                if (h58Var.E == null) {
                                    h58Var.E = new TL_account.authorizationForm();
                                }
                                w48Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 3:
                gl.d3(new u48(w48Var, tL_error, tLObject, (byte) 1));
                return;
            default:
                gl.d3(new u48(w48Var, tL_error, tLObject, (byte) 2));
                return;
        }
    }
}
