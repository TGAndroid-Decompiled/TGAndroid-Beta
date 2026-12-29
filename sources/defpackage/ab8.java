package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ab8 implements RequestDelegate {
    public final byte a;
    public final db8 b;

    public ab8(db8 db8Var, byte b) {
        this.a = b;
        this.b = db8Var;
    }

    @Override
    public final void run(TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final db8 db8Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                db8 db8Var2 = db8Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TLMethod<?> tLMethod = new TLMethod<>();
                                    i = ((e) db8Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ab8(db8Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.b(new s28(db8Var2, db8Var2.b, db8Var2.d, (byte) 6));
                                return;
                            default:
                                db8 db8Var3 = db8Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                mb8 mb8Var = db8Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TLMethod<?> tLMethod2 = new TLMethod<>();
                                    i2 = ((e) mb8Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new ab8(db8Var3, (byte) 4), 8);
                                    return;
                                }
                                if (mb8Var.H == null) {
                                    mb8Var.H = new r5d();
                                }
                                db8Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 1:
                nm.h3(new bb8(db8Var, tLObject, tL_error));
                return;
            case 2:
                nm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                db8 db8Var2 = db8Var;
                                TLRPC.TL_error tL_error2 = tL_error;
                                if (tL_error2 != null && "SRP_ID_INVALID".equals(tL_error2.text)) {
                                    TLMethod<?> tLMethod = new TLMethod<>();
                                    i = ((e) db8Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ab8(db8Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.b(new s28(db8Var2, db8Var2.b, db8Var2.d, (byte) 6));
                                return;
                            default:
                                db8 db8Var3 = db8Var;
                                TLRPC.TL_error tL_error3 = tL_error;
                                mb8 mb8Var = db8Var3.e;
                                if (tL_error3 != null && "SRP_ID_INVALID".equals(tL_error3.text)) {
                                    TLMethod<?> tLMethod2 = new TLMethod<>();
                                    i2 = ((e) mb8Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new ab8(db8Var3, (byte) 4), 8);
                                    return;
                                }
                                if (mb8Var.H == null) {
                                    mb8Var.H = new r5d();
                                }
                                db8Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 3:
                nm.h3(new bb8(db8Var, tL_error, tLObject, (byte) 1));
                return;
            default:
                nm.h3(new bb8(db8Var, tL_error, tLObject, (byte) 2));
                return;
        }
    }
}
