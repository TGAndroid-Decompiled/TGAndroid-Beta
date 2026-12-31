package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class l68 implements RequestDelegate {
    public final byte a;
    public final o68 b;

    public l68(o68 o68Var, byte b) {
        this.a = b;
        this.b = o68Var;
    }

    @Override
    public final void run(TLObject tLObject, final jxb jxbVar) {
        byte b = this.a;
        final o68 o68Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                o68 o68Var2 = o68Var;
                                jxb jxbVar2 = jxbVar;
                                if (jxbVar2 != null && "SRP_ID_INVALID".equals(jxbVar2.text)) {
                                    TLMethod<?> tLMethod = new TLMethod<>();
                                    i = ((e) o68Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new l68(o68Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.b(new ky7(o68Var2, o68Var2.b, o68Var2.d, (byte) 6));
                                return;
                            default:
                                o68 o68Var3 = o68Var;
                                jxb jxbVar3 = jxbVar;
                                x68 x68Var = o68Var3.e;
                                if (jxbVar3 != null && "SRP_ID_INVALID".equals(jxbVar3.text)) {
                                    TLMethod<?> tLMethod2 = new TLMethod<>();
                                    i2 = ((e) x68Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new l68(o68Var3, (byte) 4), 8);
                                    return;
                                }
                                if (x68Var.H == null) {
                                    x68Var.H = new tdd();
                                }
                                o68Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 1:
                pm.h3(new m68(o68Var, tLObject, jxbVar));
                return;
            case 2:
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        int i;
                        int i2;
                        switch (r3) {
                            case 0:
                                o68 o68Var2 = o68Var;
                                jxb jxbVar2 = jxbVar;
                                if (jxbVar2 != null && "SRP_ID_INVALID".equals(jxbVar2.text)) {
                                    TLMethod<?> tLMethod = new TLMethod<>();
                                    i = ((e) o68Var2.e).currentAccount;
                                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new l68(o68Var2, (byte) 3), 8);
                                    return;
                                }
                                Utilities.e.b(new ky7(o68Var2, o68Var2.b, o68Var2.d, (byte) 6));
                                return;
                            default:
                                o68 o68Var3 = o68Var;
                                jxb jxbVar3 = jxbVar;
                                x68 x68Var = o68Var3.e;
                                if (jxbVar3 != null && "SRP_ID_INVALID".equals(jxbVar3.text)) {
                                    TLMethod<?> tLMethod2 = new TLMethod<>();
                                    i2 = ((e) x68Var).currentAccount;
                                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod2, new l68(o68Var3, (byte) 4), 8);
                                    return;
                                }
                                if (x68Var.H == null) {
                                    x68Var.H = new tdd();
                                }
                                o68Var3.a();
                                return;
                        }
                    }
                });
                return;
            case 3:
                pm.h3(new m68(o68Var, jxbVar, tLObject, (byte) 1));
                return;
            default:
                pm.h3(new m68(o68Var, jxbVar, tLObject, (byte) 2));
                return;
        }
    }
}
