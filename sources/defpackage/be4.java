package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_setMainProfileTab;
import org.telegram.tlgen.TLMethod_channels_setMainProfileTab;
import org.telegram.ui.ActionBar.e;
public final class be4 implements Runnable {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;

    public be4(Object obj, int i, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = z;
    }

    @Override
    public final void run() {
        String G;
        int i;
        TLMethod_account_setMainProfileTab tLMethod_account_setMainProfileTab;
        byte b = this.a;
        int i2 = this.c;
        boolean z = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                ke4 ke4Var = (ke4) obj;
                nf3 nf3Var = ke4Var.Q;
                byte b2 = ke4Var.a[i2].a.b;
                pl U = nf3Var.U();
                nf3Var.V(U, 1033, new jf3(U, i2, b2, z));
                return;
            case 1:
                d61 b0 = d61.b0((go4) obj);
                if (z) {
                    G = xo6.G(i2, "FolderLinkAddedChats", new Object[0]);
                    i = 2131624026;
                } else {
                    G = xo6.G(i2, "FolderLinkRemovedChats", new Object[0]);
                    i = 2131624027;
                }
                w51 I = b0.I(i, G, xo6.M0(2131750586, null));
                I.j = 5000;
                I.j();
                return;
            case 2:
                pq7 pq7Var = (pq7) obj;
                int i3 = 0;
                while (i3 < pq7Var.L0.size()) {
                    if (((vp7) pq7Var.L0.get(i3)).a == i2) {
                        pq7Var.L0.remove(i3);
                        i3--;
                    }
                    i3++;
                }
                pq7Var.M0 = null;
                pq7Var.N0.clear();
                pq7Var.getNotificationCenter().k(186, new Object[0]);
                if (z) {
                    pq7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            case 3:
                HashMap hashMap = ((eqa) obj).L;
                Boolean bool = (Boolean) hashMap.get(Integer.valueOf(i2));
                if (bool != null && bool.booleanValue() == z) {
                    hashMap.remove(Integer.valueOf(i2));
                    return;
                }
                return;
            case 4:
                a2b a2bVar = ((zza) obj).a;
                e eVar = a2bVar.k1;
                if (eVar != null) {
                    if (z) {
                        TLMethod_channels_setMainProfileTab tLMethod_channels_setMainProfileTab = new TLMethod_channels_setMainProfileTab();
                        tLMethod_channels_setMainProfileTab.tab = a2b.Z(i2, true);
                        tLMethod_channels_setMainProfileTab.channel = eVar.getMessagesController().i1(a2bVar.W0.id);
                        TLRPC.ChatFull chatFull = a2bVar.W0;
                        chatFull.flags2 |= 4194304;
                        chatFull.main_tab = tLMethod_channels_setMainProfileTab.tab;
                        tLMethod_account_setMainProfileTab = tLMethod_channels_setMainProfileTab;
                    } else {
                        TLMethod_account_setMainProfileTab tLMethod_account_setMainProfileTab2 = new TLMethod_account_setMainProfileTab();
                        TLRPC.ProfileTab Z = a2b.Z(i2, true);
                        tLMethod_account_setMainProfileTab2.tab = Z;
                        TLRPC.UserFull userFull = a2bVar.X0;
                        tLMethod_account_setMainProfileTab = tLMethod_account_setMainProfileTab2;
                        if (userFull != null) {
                            userFull.flags2 |= 1048576;
                            userFull.main_tab = Z;
                            eVar.getMessagesStorage().p2(a2bVar.X0, true);
                            tLMethod_account_setMainProfileTab = tLMethod_account_setMainProfileTab2;
                        }
                    }
                    eVar.getConnectionsManager().sendRequest(tLMethod_account_setMainProfileTab, null);
                    a2bVar.S1(true);
                    return;
                }
                return;
            default:
                ygb ygbVar = (ygb) obj;
                if (z) {
                    ygbVar.Q.remove(Integer.valueOf(i2));
                    Runnable runnable = (Runnable) ygbVar.R.remove(Integer.valueOf(i2));
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public be4(Object obj, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = i;
    }
}
