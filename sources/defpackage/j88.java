package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class j88 implements RequestDelegate {
    public final byte a;
    public final m88 b;

    public j88(m88 m88Var, byte b) {
        this.a = b;
        this.b = m88Var;
    }

    @Override
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final m88 m88Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                m88 m88Var2 = m88Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) m88Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new j88(m88Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.b(new sj7(m88Var2, m88Var2.b, m88Var2.d, (byte) 24));
                                return;
                            default:
                                m88 m88Var3 = m88Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                w88 w88Var = m88Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) w88Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new j88(m88Var3, (byte) 4), 8);
                                    return;
                                }
                                if (w88Var.E == null) {
                                    w88Var.E = new TL_account.authorizationForm();
                                }
                                m88Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 1:
                bm.f3(new k88(m88Var, tLObject, tL_error));
                return;
            case 2:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                m88 m88Var2 = m88Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TL_account.getPassword getpassword = new TL_account.getPassword();
                                    i = ((e) m88Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new j88(m88Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.b(new sj7(m88Var2, m88Var2.b, m88Var2.d, (byte) 24));
                                return;
                            default:
                                m88 m88Var3 = m88Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                w88 w88Var = m88Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TL_account.getPassword getpassword2 = new TL_account.getPassword();
                                    i2 = ((e) w88Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(getpassword2, new j88(m88Var3, (byte) 4), 8);
                                    return;
                                }
                                if (w88Var.E == null) {
                                    w88Var.E = new TL_account.authorizationForm();
                                }
                                m88Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 3:
                bm.f3(new k88(m88Var, tL_error, tLObject, (byte) 1));
                return;
            default:
                bm.f3(new k88(m88Var, tL_error, tLObject, (byte) 2));
                return;
        }
    }
}
