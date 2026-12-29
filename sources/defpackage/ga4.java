package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class ga4 implements Runnable {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;

    public ga4(Object obj, int i, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = z;
    }

    @Override
    public final void run() {
        String G;
        int i;
        TLMethod<?> tLMethod;
        byte b = this.a;
        int i2 = this.c;
        boolean z = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                pa4 pa4Var = (pa4) obj;
                jc3 jc3Var = pa4Var.Q;
                byte b2 = pa4Var.a[i2].a.b;
                al U = jc3Var.U();
                jc3Var.V(U, 1033, new fc3(U, i2, b2, z));
                return;
            case 1:
                v41 b0 = v41.b0((ik4) obj);
                if (z) {
                    G = fj6.G(i2, "FolderLinkAddedChats", new Object[0]);
                    i = 2131624026;
                } else {
                    G = fj6.G(i2, "FolderLinkRemovedChats", new Object[0]);
                    i = 2131624027;
                }
                o41 I = b0.I(i, G, fj6.M0(2131750586, null));
                I.j = 5000;
                I.j();
                return;
            case 2:
                mk7 mk7Var = (mk7) obj;
                int i3 = 0;
                while (i3 < mk7Var.L0.size()) {
                    if (((sj7) mk7Var.L0.get(i3)).a == i2) {
                        mk7Var.L0.remove(i3);
                        i3--;
                    }
                    i3++;
                }
                mk7Var.M0 = null;
                mk7Var.N0.clear();
                mk7Var.getNotificationCenter().k(186, new Object[0]);
                if (z) {
                    mk7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            case 3:
                xm9 xm9Var = (xm9) obj;
                if (i2 == xm9Var.D) {
                    xm9Var.A = false;
                    xm9Var.r(z);
                    return;
                }
                return;
            case 4:
                HashMap hashMap = ((oha) obj).L;
                Boolean bool = (Boolean) hashMap.get(Integer.valueOf(i2));
                if (bool != null && bool.booleanValue() == z) {
                    hashMap.remove(Integer.valueOf(i2));
                    return;
                }
                return;
            case 5:
                nsa nsaVar = (nsa) ((v87) obj).b;
                e eVar = nsaVar.k1;
                if (eVar != null) {
                    if (z) {
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.tab = nsa.a0(i2, true);
                        tLMethod2.channel = eVar.getMessagesController().j1(nsaVar.W0.id);
                        dxb dxbVar = nsaVar.W0;
                        dxbVar.flags2 |= 4194304;
                        dxbVar.main_tab = tLMethod2.tab;
                        tLMethod = tLMethod2;
                    } else {
                        ?? tLMethod3 = new TLMethod();
                        pnc a0 = nsa.a0(i2, true);
                        tLMethod3.tab = a0;
                        l2d l2dVar = nsaVar.X0;
                        tLMethod = tLMethod3;
                        if (l2dVar != null) {
                            l2dVar.flags2 |= 1048576;
                            l2dVar.main_tab = a0;
                            eVar.getMessagesStorage().r2(nsaVar.X0, true);
                            tLMethod = tLMethod3;
                        }
                    }
                    eVar.getConnectionsManager().sendRequest(tLMethod, null);
                    nsaVar.T1(true);
                    return;
                }
                return;
            default:
                h7b h7bVar = (h7b) obj;
                if (z) {
                    h7bVar.Q.remove(Integer.valueOf(i2));
                    Runnable runnable = (Runnable) h7bVar.R.remove(Integer.valueOf(i2));
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public ga4(Object obj, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = i;
    }
}
