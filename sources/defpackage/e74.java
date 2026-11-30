package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class e74 implements Runnable {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;

    public e74(Object obj, int i, boolean z, byte b) {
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
                n74 n74Var = (n74) obj;
                qa3 qa3Var = n74Var.N;
                byte b2 = n74Var.a[i2].a.b;
                uj U = qa3Var.U();
                qa3Var.V(U, 1033, new ru2(U, i2, b2, z));
                return;
            case 1:
                e31 b0 = e31.b0((qg4) obj);
                if (z) {
                    G = xd6.G(i2, "FolderLinkAddedChats", new Object[0]);
                    i = 2131624026;
                } else {
                    G = xd6.G(i2, "FolderLinkRemovedChats", new Object[0]);
                    i = 2131624027;
                }
                w21 I = b0.I(i, G, xd6.M0(2131750620, null));
                I.j = 5000;
                I.j();
                return;
            case 2:
                ef7 ef7Var = (ef7) obj;
                int i3 = 0;
                while (i3 < ef7Var.G0.size()) {
                    if (((ke7) ef7Var.G0.get(i3)).a == i2) {
                        ef7Var.G0.remove(i3);
                        i3--;
                    }
                    i3++;
                }
                ef7Var.H0 = null;
                ef7Var.I0.clear();
                ef7Var.getNotificationCenter().k(184, new Object[0]);
                if (z) {
                    ef7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            case 3:
                HashMap hashMap = ((kba) obj).I;
                Boolean bool = (Boolean) hashMap.get(Integer.valueOf(i2));
                if (bool != null && bool.booleanValue() == z) {
                    hashMap.remove(Integer.valueOf(i2));
                    return;
                }
                return;
            case 4:
                yma ymaVar = ((xka) obj).a;
                e eVar = ymaVar.y1;
                if (eVar != null) {
                    if (z) {
                        TLRPC.TL_channels_setMainProfileTab tL_channels_setMainProfileTab = new TLRPC.TL_channels_setMainProfileTab();
                        tL_channels_setMainProfileTab.tab = yma.Y(i2, true);
                        tL_channels_setMainProfileTab.channel = eVar.getMessagesController().h1(ymaVar.g1.id);
                        TLRPC.ChatFull chatFull = ymaVar.g1;
                        chatFull.flags2 |= 4194304;
                        chatFull.main_tab = tL_channels_setMainProfileTab.tab;
                        tL_account_setMainProfileTab = tL_channels_setMainProfileTab;
                    } else {
                        TLRPC.TL_account_setMainProfileTab tL_account_setMainProfileTab2 = new TLRPC.TL_account_setMainProfileTab();
                        TLRPC.ProfileTab Y = yma.Y(i2, true);
                        tL_account_setMainProfileTab2.tab = Y;
                        TLRPC.UserFull userFull = ymaVar.h1;
                        tL_account_setMainProfileTab = tL_account_setMainProfileTab2;
                        if (userFull != null) {
                            userFull.flags2 |= 1048576;
                            userFull.main_tab = Y;
                            eVar.getMessagesStorage().l2(ymaVar.h1, true);
                            tL_account_setMainProfileTab = tL_account_setMainProfileTab2;
                        }
                    }
                    eVar.getConnectionsManager().sendRequest(tL_account_setMainProfileTab, null);
                    ymaVar.N1(true);
                    return;
                }
                return;
            default:
                e1b e1bVar = (e1b) obj;
                if (z) {
                    e1bVar.Q.remove(Integer.valueOf(i2));
                    Runnable runnable = (Runnable) e1bVar.R.remove(Integer.valueOf(i2));
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public e74(Object obj, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = i;
    }
}
