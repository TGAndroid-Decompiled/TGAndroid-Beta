package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class e78 implements RequestDelegate {
    public final byte a;
    public final h78 b;

    public e78(h78 h78Var, byte b) {
        this.a = b;
        this.b = h78Var;
    }

    @Override
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final h78 h78Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                h78 h78Var2 = h78Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) h78Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new e78(h78Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.b(new ci7(h78Var2, h78Var2.b, h78Var2.d, (byte) 25));
                                return;
                            default:
                                h78 h78Var3 = h78Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                r78 r78Var = h78Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) r78Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new e78(h78Var3, (byte) 4), 8);
                                    return;
                                }
                                if (r78Var.E == null) {
                                    r78Var.E = new TL_account.authorizationForm();
                                }
                                h78Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 1:
                ul.e3(new f78(h78Var, tLObject, tL_error));
                return;
            case 2:
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                h78 h78Var2 = h78Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) h78Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new e78(h78Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.b(new ci7(h78Var2, h78Var2.b, h78Var2.d, (byte) 25));
                                return;
                            default:
                                h78 h78Var3 = h78Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                r78 r78Var = h78Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) r78Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new e78(h78Var3, (byte) 4), 8);
                                    return;
                                }
                                if (r78Var.E == null) {
                                    r78Var.E = new TL_account.authorizationForm();
                                }
                                h78Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 3:
                ul.e3(new f78(h78Var, tL_error, tLObject, (byte) 1));
                return;
            default:
                ul.e3(new f78(h78Var, tL_error, tLObject, (byte) 2));
                return;
        }
    }
}
