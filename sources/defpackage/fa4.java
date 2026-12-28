package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class fa4 implements Runnable {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;

    public fa4(Object obj, int i, boolean z, byte b) {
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
                oa4 oa4Var = (oa4) obj;
                ic3 ic3Var = oa4Var.Q;
                byte b2 = oa4Var.a[i2].a.b;
                al U = ic3Var.U();
                ic3Var.V(U, 1033, new ec3(U, i2, b2, z));
                return;
            case 1:
                u41 b0 = u41.b0((hk4) obj);
                if (z) {
                    G = ki6.G(i2, "FolderLinkAddedChats", new Object[0]);
                    i = 2131624026;
                } else {
                    G = ki6.G(i2, "FolderLinkRemovedChats", new Object[0]);
                    i = 2131624027;
                }
                n41 I = b0.I(i, G, ki6.M0(2131750586, null));
                I.j = 5000;
                I.j();
                return;
            case 2:
                gj7 gj7Var = (gj7) obj;
                int i3 = 0;
                while (i3 < gj7Var.L0.size()) {
                    if (((ni7) gj7Var.L0.get(i3)).a == i2) {
                        gj7Var.L0.remove(i3);
                        i3--;
                    }
                    i3++;
                }
                gj7Var.M0 = null;
                gj7Var.N0.clear();
                gj7Var.getNotificationCenter().k(186, new Object[0]);
                if (z) {
                    gj7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            case 3:
                dl9 dl9Var = (dl9) obj;
                if (i2 == dl9Var.C) {
                    dl9Var.z = false;
                    dl9Var.q(z);
                    return;
                }
                return;
            case 4:
                HashMap hashMap = ((vfa) obj).L;
                Boolean bool = (Boolean) hashMap.get(Integer.valueOf(i2));
                if (bool != null && bool.booleanValue() == z) {
                    hashMap.remove(Integer.valueOf(i2));
                    return;
                }
                return;
            case 5:
                uqa uqaVar = (uqa) ((p77) obj).b;
                e eVar = uqaVar.k1;
                if (eVar != null) {
                    if (z) {
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.tab = uqa.a0(i2, true);
                        tLMethod2.channel = eVar.getMessagesController().j1(uqaVar.W0.id);
                        vub vubVar = uqaVar.W0;
                        vubVar.flags2 |= 4194304;
                        vubVar.main_tab = tLMethod2.tab;
                        tLMethod = tLMethod2;
                    } else {
                        ?? tLMethod3 = new TLMethod();
                        xkc a0 = uqa.a0(i2, true);
                        tLMethod3.tab = a0;
                        rzc rzcVar = uqaVar.X0;
                        tLMethod = tLMethod3;
                        if (rzcVar != null) {
                            rzcVar.flags2 |= 1048576;
                            rzcVar.main_tab = a0;
                            eVar.getMessagesStorage().q2(uqaVar.X0, true);
                            tLMethod = tLMethod3;
                        }
                    }
                    eVar.getConnectionsManager().sendRequest(tLMethod, null);
                    uqaVar.T1(true);
                    return;
                }
                return;
            default:
                o5b o5bVar = (o5b) obj;
                if (z) {
                    o5bVar.Q.remove(Integer.valueOf(i2));
                    Runnable runnable = (Runnable) o5bVar.R.remove(Integer.valueOf(i2));
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public fa4(Object obj, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = i;
    }
}
