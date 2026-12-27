package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class eh8 implements RequestDelegate {
    public final byte a;
    public final hh8 b;

    public eh8(hh8 hh8Var, byte b) {
        this.a = b;
        this.b = hh8Var;
    }

    @Override
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final hh8 hh8Var = this.b;
        switch (b) {
            case 0:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                hh8 hh8Var2 = hh8Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TLMethod<?> tLMethod = new TLMethod<>();
                                    i = ((e) hh8Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new eh8(hh8Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.b(new m98(hh8Var2, hh8Var2.b, hh8Var2.d, (byte) 4));
                                return;
                            default:
                                hh8 hh8Var3 = hh8Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                rh8 rh8Var = hh8Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TLMethod<?> tLMethod2 = new TLMethod<>();
                                    i2 = ((e) rh8Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new eh8(hh8Var3, (byte) 4), 8);
                                    return;
                                }
                                if (rh8Var.H == null) {
                                    rh8Var.H = new TL_account.authorizationForm();
                                }
                                hh8Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 1:
                an.h3(new fh8(hh8Var, tLObject, tL_error));
                return;
            case 2:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                hh8 hh8Var2 = hh8Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TLMethod<?> tLMethod = new TLMethod<>();
                                    i = ((e) hh8Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new eh8(hh8Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.b(new m98(hh8Var2, hh8Var2.b, hh8Var2.d, (byte) 4));
                                return;
                            default:
                                hh8 hh8Var3 = hh8Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                rh8 rh8Var = hh8Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TLMethod<?> tLMethod2 = new TLMethod<>();
                                    i2 = ((e) rh8Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new eh8(hh8Var3, (byte) 4), 8);
                                    return;
                                }
                                if (rh8Var.H == null) {
                                    rh8Var.H = new TL_account.authorizationForm();
                                }
                                hh8Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 3:
                an.h3(new fh8(hh8Var, tL_error, tLObject, (byte) 1));
                return;
            default:
                an.h3(new fh8(hh8Var, tL_error, tLObject, (byte) 2));
                return;
        }
    }
}
