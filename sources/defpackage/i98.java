package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class i98 implements RequestDelegate {
    public final byte a;
    public final l98 b;

    public i98(l98 l98Var, byte b) {
        this.a = b;
        this.b = l98Var;
    }

    @Override
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final l98 l98Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                l98 l98Var2 = l98Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TLMethod<?> tLMethod = new TLMethod<>();
                                    i = ((e) l98Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new i98(l98Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.b(new o28(l98Var2, l98Var2.b, l98Var2.d, (byte) 3));
                                return;
                            default:
                                l98 l98Var3 = l98Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                u98 u98Var = l98Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TLMethod<?> tLMethod2 = new TLMethod<>();
                                    i2 = ((e) u98Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new i98(l98Var3, (byte) 4), 8);
                                    return;
                                }
                                if (u98Var.H == null) {
                                    u98Var.H = new x2d();
                                }
                                l98Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 1:
                nm.h3(new j98(l98Var, tLObject, tL_error));
                return;
            case 2:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                l98 l98Var2 = l98Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TLMethod<?> tLMethod = new TLMethod<>();
                                    i = ((e) l98Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new i98(l98Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.b(new o28(l98Var2, l98Var2.b, l98Var2.d, (byte) 3));
                                return;
                            default:
                                l98 l98Var3 = l98Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                u98 u98Var = l98Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TLMethod<?> tLMethod2 = new TLMethod<>();
                                    i2 = ((e) u98Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new i98(l98Var3, (byte) 4), 8);
                                    return;
                                }
                                if (u98Var.H == null) {
                                    u98Var.H = new x2d();
                                }
                                l98Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 3:
                nm.h3(new j98(l98Var, tL_error, tLObject, (byte) 1));
                return;
            default:
                nm.h3(new j98(l98Var, tL_error, tLObject, (byte) 2));
                return;
        }
    }
}
