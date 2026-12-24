package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.ui.ActionBar.e;
public final class jh8 implements RequestDelegate {
    public final byte a;
    public final mh8 b;

    public jh8(mh8 mh8Var, byte b) {
        this.a = b;
        this.b = mh8Var;
    }

    @Override
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final mh8 mh8Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                mh8 mh8Var2 = mh8Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                                    i = ((e) mh8Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new jh8(mh8Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.b(new r98(mh8Var2, mh8Var2.b, mh8Var2.d, (byte) 4));
                                return;
                            default:
                                mh8 mh8Var3 = mh8Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                wh8 wh8Var = mh8Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TLMethod_account_getPassword tLMethod_account_getPassword2 = new TLMethod_account_getPassword();
                                    i2 = ((e) wh8Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_getPassword2, new jh8(mh8Var3, (byte) 4), 8);
                                    return;
                                }
                                if (wh8Var.H == null) {
                                    wh8Var.H = new TL_account.authorizationForm();
                                }
                                mh8Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 1:
                cn.g3(new kh8(mh8Var, tLObject, tL_error));
                return;
            case 2:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                mh8 mh8Var2 = mh8Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                                    i = ((e) mh8Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new jh8(mh8Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.b(new r98(mh8Var2, mh8Var2.b, mh8Var2.d, (byte) 4));
                                return;
                            default:
                                mh8 mh8Var3 = mh8Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                wh8 wh8Var = mh8Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TLMethod_account_getPassword tLMethod_account_getPassword2 = new TLMethod_account_getPassword();
                                    i2 = ((e) wh8Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_account_getPassword2, new jh8(mh8Var3, (byte) 4), 8);
                                    return;
                                }
                                if (wh8Var.H == null) {
                                    wh8Var.H = new TL_account.authorizationForm();
                                }
                                mh8Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 3:
                cn.g3(new kh8(mh8Var, tL_error, tLObject, (byte) 1));
                return;
            default:
                cn.g3(new kh8(mh8Var, tL_error, tLObject, (byte) 2));
                return;
        }
    }
}
