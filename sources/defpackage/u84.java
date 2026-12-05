package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class u84 implements Runnable {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;

    public u84(Object obj, int i, boolean z, byte b) {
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
                d94 d94Var = (d94) obj;
                dc3 dc3Var = d94Var.N;
                byte b2 = d94Var.a[i2].a.b;
                ck U = dc3Var.U();
                dc3Var.V(U, 1033, new dw2(U, i2, b2, z));
                return;
            case 1:
                c41 b0 = c41.b0((ri4) obj);
                if (z) {
                    G = ag6.G(i2, "FolderLinkAddedChats", new Object[0]);
                    i = 2131624026;
                } else {
                    G = ag6.G(i2, "FolderLinkRemovedChats", new Object[0]);
                    i = 2131624027;
                }
                u31 I = b0.I(i, G, ag6.M0(2131750620, null));
                I.j = 5000;
                I.j();
                return;
            case 2:
                kh7 kh7Var = (kh7) obj;
                int i3 = 0;
                while (i3 < kh7Var.I0.size()) {
                    if (((qg7) kh7Var.I0.get(i3)).a == i2) {
                        kh7Var.I0.remove(i3);
                        i3--;
                    }
                    i3++;
                }
                kh7Var.J0 = null;
                kh7Var.K0.clear();
                kh7Var.getNotificationCenter().k(186, new Object[0]);
                if (z) {
                    kh7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            case 3:
                HashMap hashMap = ((kea) obj).I;
                Boolean bool = (Boolean) hashMap.get(Integer.valueOf(i2));
                if (bool != null && bool.booleanValue() == z) {
                    hashMap.remove(Integer.valueOf(i2));
                    return;
                }
                return;
            case 4:
                bqa bqaVar = ((boa) obj).a;
                e eVar = bqaVar.y1;
                if (eVar != null) {
                    if (z) {
                        TLRPC.TL_channels_setMainProfileTab tL_channels_setMainProfileTab = new TLRPC.TL_channels_setMainProfileTab();
                        tL_channels_setMainProfileTab.tab = bqa.a0(i2, true);
                        tL_channels_setMainProfileTab.channel = eVar.getMessagesController().h1(bqaVar.g1.id);
                        TLRPC.ChatFull chatFull = bqaVar.g1;
                        chatFull.flags2 |= 4194304;
                        chatFull.main_tab = tL_channels_setMainProfileTab.tab;
                        tL_account_setMainProfileTab = tL_channels_setMainProfileTab;
                    } else {
                        TLRPC.TL_account_setMainProfileTab tL_account_setMainProfileTab2 = new TLRPC.TL_account_setMainProfileTab();
                        TLRPC.ProfileTab a0 = bqa.a0(i2, true);
                        tL_account_setMainProfileTab2.tab = a0;
                        TLRPC.UserFull userFull = bqaVar.h1;
                        tL_account_setMainProfileTab = tL_account_setMainProfileTab2;
                        if (userFull != null) {
                            userFull.flags2 |= 1048576;
                            userFull.main_tab = a0;
                            eVar.getMessagesStorage().m2(bqaVar.h1, true);
                            tL_account_setMainProfileTab = tL_account_setMainProfileTab2;
                        }
                    }
                    eVar.getConnectionsManager().sendRequest(tL_account_setMainProfileTab, null);
                    bqaVar.S1(true);
                    return;
                }
                return;
            default:
                o4b o4bVar = (o4b) obj;
                if (z) {
                    o4bVar.Q.remove(Integer.valueOf(i2));
                    Runnable runnable = (Runnable) o4bVar.R.remove(Integer.valueOf(i2));
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public u84(Object obj, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = i;
    }
}
