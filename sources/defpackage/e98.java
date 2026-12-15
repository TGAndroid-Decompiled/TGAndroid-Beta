package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class e98 implements RequestDelegate {
    public final byte a;
    public final h98 b;

    public e98(h98 h98Var, byte b) {
        this.a = b;
        this.b = h98Var;
    }

    @Override
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final h98 h98Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                h98 h98Var2 = h98Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) h98Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new e98(h98Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.b(new fj7(h98Var2, h98Var2.b, h98Var2.d, (byte) 28));
                                return;
                            default:
                                h98 h98Var3 = h98Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                r98 r98Var = h98Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) r98Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new e98(h98Var3, (byte) 4), 8);
                                    return;
                                }
                                if (r98Var.E == null) {
                                    r98Var.E = new TL_account.authorizationForm();
                                }
                                h98Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 1:
                bm.f3(new f98(h98Var, tLObject, tL_error));
                return;
            case 2:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                h98 h98Var2 = h98Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) h98Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new e98(h98Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.b(new fj7(h98Var2, h98Var2.b, h98Var2.d, (byte) 28));
                                return;
                            default:
                                h98 h98Var3 = h98Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                r98 r98Var = h98Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) r98Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new e98(h98Var3, (byte) 4), 8);
                                    return;
                                }
                                if (r98Var.E == null) {
                                    r98Var.E = new TL_account.authorizationForm();
                                }
                                h98Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 3:
                bm.f3(new f98(h98Var, tL_error, tLObject, (byte) 1));
                return;
            default:
                bm.f3(new f98(h98Var, tL_error, tLObject, (byte) 2));
                return;
        }
    }
}
