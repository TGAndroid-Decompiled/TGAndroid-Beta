package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class m28 implements RequestDelegate {
    public final byte a;
    public final p28 b;

    public m28(p28 p28Var, byte b) {
        this.a = b;
        this.b = p28Var;
    }

    @Override
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final p28 p28Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                p28 p28Var2 = p28Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) p28Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new m28(p28Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.c(new oe7(p28Var2, p28Var2.b, p28Var2.d, (byte) 24));
                                return;
                            default:
                                p28 p28Var3 = p28Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                z28 z28Var = p28Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) z28Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new m28(p28Var3, (byte) 4), 8);
                                    return;
                                }
                                if (z28Var.E == null) {
                                    z28Var.E = new TL_account.authorizationForm();
                                }
                                p28Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 1:
                gl.d3(new n28(p28Var, tLObject, tL_error));
                return;
            case 2:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                p28 p28Var2 = p28Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) p28Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new m28(p28Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.c(new oe7(p28Var2, p28Var2.b, p28Var2.d, (byte) 24));
                                return;
                            default:
                                p28 p28Var3 = p28Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                z28 z28Var = p28Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) z28Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new m28(p28Var3, (byte) 4), 8);
                                    return;
                                }
                                if (z28Var.E == null) {
                                    z28Var.E = new TL_account.authorizationForm();
                                }
                                p28Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 3:
                gl.d3(new n28(p28Var, tL_error, tLObject, (byte) 1));
                return;
            default:
                gl.d3(new n28(p28Var, tL_error, tLObject, (byte) 2));
                return;
        }
    }
}
