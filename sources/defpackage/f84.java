package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class f84 implements Runnable {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;

    public f84(Object obj, int i, boolean z, byte b) {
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
                o84 o84Var = (o84) obj;
                ua3 ua3Var = o84Var.Q;
                byte b2 = o84Var.a[i2].a.b;
                cl U = ua3Var.U();
                ua3Var.V(U, 1033, new qa3(U, i2, b2, z));
                return;
            case 1:
                j41 b0 = j41.b0((yh4) obj);
                if (z) {
                    G = rf6.G(i2, "FolderLinkAddedChats", new Object[0]);
                    i = 2131624026;
                } else {
                    G = rf6.G(i2, "FolderLinkRemovedChats", new Object[0]);
                    i = 2131624027;
                }
                c41 I = b0.I(i, G, rf6.M0(2131750586, null));
                I.j = 5000;
                I.j();
                return;
            case 2:
                gg7 gg7Var = (gg7) obj;
                int i3 = 0;
                while (i3 < gg7Var.L0.size()) {
                    if (((mf7) gg7Var.L0.get(i3)).a == i2) {
                        gg7Var.L0.remove(i3);
                        i3--;
                    }
                    i3++;
                }
                gg7Var.M0 = null;
                gg7Var.N0.clear();
                gg7Var.getNotificationCenter().k(186, new Object[0]);
                if (z) {
                    gg7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            case 3:
                kh9 kh9Var = (kh9) obj;
                if (i2 == kh9Var.D) {
                    kh9Var.A = false;
                    kh9Var.r(z);
                    return;
                }
                return;
            case 4:
                HashMap hashMap = ((hba) obj).L;
                Boolean bool = (Boolean) hashMap.get(Integer.valueOf(i2));
                if (bool != null && bool.booleanValue() == z) {
                    hashMap.remove(Integer.valueOf(i2));
                    return;
                }
                return;
            case 5:
                tla tlaVar = (tla) ((fx6) obj).b;
                e eVar = tlaVar.k1;
                if (eVar != null) {
                    if (z) {
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.tab = tla.a0(i2, true);
                        tLMethod2.channel = eVar.getMessagesController().j1(tlaVar.W0.id);
                        lqb lqbVar = tlaVar.W0;
                        lqbVar.flags2 |= 4194304;
                        lqbVar.main_tab = tLMethod2.tab;
                        tLMethod = tLMethod2;
                    } else {
                        ?? tLMethod3 = new TLMethod();
                        lqc a0 = tla.a0(i2, true);
                        tLMethod3.tab = a0;
                        t8d t8dVar = tlaVar.X0;
                        tLMethod = tLMethod3;
                        if (t8dVar != null) {
                            t8dVar.flags2 |= 1048576;
                            t8dVar.main_tab = a0;
                            eVar.getMessagesStorage().r2(tlaVar.X0, true);
                            tLMethod = tLMethod3;
                        }
                    }
                    eVar.getConnectionsManager().sendRequest(tLMethod, null);
                    tlaVar.T1(true);
                    return;
                }
                return;
            default:
                l0b l0bVar = (l0b) obj;
                if (z) {
                    l0bVar.Q.remove(Integer.valueOf(i2));
                    Runnable runnable = (Runnable) l0bVar.R.remove(Integer.valueOf(i2));
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public f84(Object obj, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = i;
    }
}
