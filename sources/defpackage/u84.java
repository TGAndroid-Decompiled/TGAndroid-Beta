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
                bk U = dc3Var.U();
                dc3Var.V(U, 1033, new dw2(U, i2, b2, z));
                return;
            case 1:
                b41 b0 = b41.b0((hi4) obj);
                if (z) {
                    G = pf6.G(i2, "FolderLinkAddedChats", new Object[0]);
                    i = 2131624026;
                } else {
                    G = pf6.G(i2, "FolderLinkRemovedChats", new Object[0]);
                    i = 2131624027;
                }
                t31 I = b0.I(i, G, pf6.M0(2131750620, null));
                I.j = 5000;
                I.j();
                return;
            case 2:
                zg7 zg7Var = (zg7) obj;
                int i3 = 0;
                while (i3 < zg7Var.G0.size()) {
                    if (((fg7) zg7Var.G0.get(i3)).a == i2) {
                        zg7Var.G0.remove(i3);
                        i3--;
                    }
                    i3++;
                }
                zg7Var.H0 = null;
                zg7Var.I0.clear();
                zg7Var.getNotificationCenter().k(184, new Object[0]);
                if (z) {
                    zg7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            case 3:
                HashMap hashMap = ((dda) obj).I;
                Boolean bool = (Boolean) hashMap.get(Integer.valueOf(i2));
                if (bool != null && bool.booleanValue() == z) {
                    hashMap.remove(Integer.valueOf(i2));
                    return;
                }
                return;
            case 4:
                uoa uoaVar = ((sma) obj).a;
                e eVar = uoaVar.y1;
                if (eVar != null) {
                    if (z) {
                        TLRPC.TL_channels_setMainProfileTab tL_channels_setMainProfileTab = new TLRPC.TL_channels_setMainProfileTab();
                        tL_channels_setMainProfileTab.tab = uoa.Y(i2, true);
                        tL_channels_setMainProfileTab.channel = eVar.getMessagesController().h1(uoaVar.g1.id);
                        TLRPC.ChatFull chatFull = uoaVar.g1;
                        chatFull.flags2 |= 4194304;
                        chatFull.main_tab = tL_channels_setMainProfileTab.tab;
                        tL_account_setMainProfileTab = tL_channels_setMainProfileTab;
                    } else {
                        TLRPC.TL_account_setMainProfileTab tL_account_setMainProfileTab2 = new TLRPC.TL_account_setMainProfileTab();
                        TLRPC.ProfileTab Y = uoa.Y(i2, true);
                        tL_account_setMainProfileTab2.tab = Y;
                        TLRPC.UserFull userFull = uoaVar.h1;
                        tL_account_setMainProfileTab = tL_account_setMainProfileTab2;
                        if (userFull != null) {
                            userFull.flags2 |= 1048576;
                            userFull.main_tab = Y;
                            eVar.getMessagesStorage().l2(uoaVar.h1, true);
                            tL_account_setMainProfileTab = tL_account_setMainProfileTab2;
                        }
                    }
                    eVar.getConnectionsManager().sendRequest(tL_account_setMainProfileTab, null);
                    uoaVar.N1(true);
                    return;
                }
                return;
            default:
                c3b c3bVar = (c3b) obj;
                if (z) {
                    c3bVar.Q.remove(Integer.valueOf(i2));
                    Runnable runnable = (Runnable) c3bVar.R.remove(Integer.valueOf(i2));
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
