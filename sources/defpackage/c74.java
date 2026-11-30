package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class c74 implements Runnable {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;

    public c74(Object obj, int i, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = z;
    }

    @Override
    public final void run() {
        String G;
        int i;
        TLRPC.TL_account_setMainProfileTab tL_account_setMainProfileTab;
        byte b = this.a;
        int i2 = this.c;
        boolean z = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                l74 l74Var = (l74) obj;
                na3 na3Var = l74Var.N;
                byte b2 = l74Var.a[i2].a.b;
                tj U = na3Var.U();
                na3Var.V(U, 1033, new dz2(U, i2, b2, z));
                return;
            case 1:
                e31 b0 = e31.b0((kg4) obj);
                if (z) {
                    G = sc6.G(i2, "FolderLinkAddedChats", new Object[0]);
                    i = 2131624026;
                } else {
                    G = sc6.G(i2, "FolderLinkRemovedChats", new Object[0]);
                    i = 2131624027;
                }
                w21 I = b0.I(i, G, sc6.M0(2131750620, null));
                I.j = 5000;
                I.j();
                return;
            case 2:
                ce7 ce7Var = (ce7) obj;
                int i3 = 0;
                while (i3 < ce7Var.G0.size()) {
                    if (((id7) ce7Var.G0.get(i3)).a == i2) {
                        ce7Var.G0.remove(i3);
                        i3--;
                    }
                    i3++;
                }
                ce7Var.H0 = null;
                ce7Var.I0.clear();
                ce7Var.getNotificationCenter().k(185, new Object[0]);
                if (z) {
                    ce7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            case 3:
                HashMap hashMap = ((eaa) obj).I;
                Boolean bool = (Boolean) hashMap.get(Integer.valueOf(i2));
                if (bool != null && bool.booleanValue() == z) {
                    hashMap.remove(Integer.valueOf(i2));
                    return;
                }
                return;
            case 4:
                sla slaVar = ((rja) obj).a;
                e eVar = slaVar.y1;
                if (eVar != null) {
                    if (z) {
                        TLRPC.TL_channels_setMainProfileTab tL_channels_setMainProfileTab = new TLRPC.TL_channels_setMainProfileTab();
                        tL_channels_setMainProfileTab.tab = sla.Y(i2, true);
                        tL_channels_setMainProfileTab.channel = eVar.getMessagesController().h1(slaVar.g1.id);
                        TLRPC.ChatFull chatFull = slaVar.g1;
                        chatFull.flags2 |= 4194304;
                        chatFull.main_tab = tL_channels_setMainProfileTab.tab;
                        tL_account_setMainProfileTab = tL_channels_setMainProfileTab;
                    } else {
                        TLRPC.TL_account_setMainProfileTab tL_account_setMainProfileTab2 = new TLRPC.TL_account_setMainProfileTab();
                        TLRPC.ProfileTab Y = sla.Y(i2, true);
                        tL_account_setMainProfileTab2.tab = Y;
                        TLRPC.UserFull userFull = slaVar.h1;
                        tL_account_setMainProfileTab = tL_account_setMainProfileTab2;
                        if (userFull != null) {
                            userFull.flags2 |= 1048576;
                            userFull.main_tab = Y;
                            eVar.getMessagesStorage().l2(slaVar.h1, true);
                            tL_account_setMainProfileTab = tL_account_setMainProfileTab2;
                        }
                    }
                    eVar.getConnectionsManager().sendRequest(tL_account_setMainProfileTab, null);
                    slaVar.N1(true);
                    return;
                }
                return;
            default:
                wza wzaVar = (wza) obj;
                if (z) {
                    wzaVar.Q.remove(Integer.valueOf(i2));
                    Runnable runnable = (Runnable) wzaVar.R.remove(Integer.valueOf(i2));
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public c74(Object obj, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = i;
    }
}
