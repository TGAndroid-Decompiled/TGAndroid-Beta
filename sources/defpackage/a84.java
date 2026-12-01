package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class a84 implements Runnable {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;

    public a84(Object obj, int i, boolean z, byte b) {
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
                j84 j84Var = (j84) obj;
                kb3 kb3Var = j84Var.N;
                byte b2 = j84Var.a[i2].a.b;
                tj U = kb3Var.U();
                kb3Var.V(U, 1033, new kv2(U, i2, b2, z));
                return;
            case 1:
                p31 b0 = p31.b0((mh4) obj);
                if (z) {
                    G = ve6.G(i2, "FolderLinkAddedChats", new Object[0]);
                    i = 2131624026;
                } else {
                    G = ve6.G(i2, "FolderLinkRemovedChats", new Object[0]);
                    i = 2131624027;
                }
                h31 I = b0.I(i, G, ve6.M0(2131750620, null));
                I.j = 5000;
                I.j();
                return;
            case 2:
                fg7 fg7Var = (fg7) obj;
                int i3 = 0;
                while (i3 < fg7Var.G0.size()) {
                    if (((lf7) fg7Var.G0.get(i3)).a == i2) {
                        fg7Var.G0.remove(i3);
                        i3--;
                    }
                    i3++;
                }
                fg7Var.H0 = null;
                fg7Var.I0.clear();
                fg7Var.getNotificationCenter().k(184, new Object[0]);
                if (z) {
                    fg7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            case 3:
                HashMap hashMap = ((nca) obj).I;
                Boolean bool = (Boolean) hashMap.get(Integer.valueOf(i2));
                if (bool != null && bool.booleanValue() == z) {
                    hashMap.remove(Integer.valueOf(i2));
                    return;
                }
                return;
            case 4:
                eoa eoaVar = ((dma) obj).a;
                e eVar = eoaVar.y1;
                if (eVar != null) {
                    if (z) {
                        TLRPC.TL_channels_setMainProfileTab tL_channels_setMainProfileTab = new TLRPC.TL_channels_setMainProfileTab();
                        tL_channels_setMainProfileTab.tab = eoa.Y(i2, true);
                        tL_channels_setMainProfileTab.channel = eVar.getMessagesController().h1(eoaVar.g1.id);
                        TLRPC.ChatFull chatFull = eoaVar.g1;
                        chatFull.flags2 |= 4194304;
                        chatFull.main_tab = tL_channels_setMainProfileTab.tab;
                        tL_account_setMainProfileTab = tL_channels_setMainProfileTab;
                    } else {
                        TLRPC.TL_account_setMainProfileTab tL_account_setMainProfileTab2 = new TLRPC.TL_account_setMainProfileTab();
                        TLRPC.ProfileTab Y = eoa.Y(i2, true);
                        tL_account_setMainProfileTab2.tab = Y;
                        TLRPC.UserFull userFull = eoaVar.h1;
                        tL_account_setMainProfileTab = tL_account_setMainProfileTab2;
                        if (userFull != null) {
                            userFull.flags2 |= 1048576;
                            userFull.main_tab = Y;
                            eVar.getMessagesStorage().l2(eoaVar.h1, true);
                            tL_account_setMainProfileTab = tL_account_setMainProfileTab2;
                        }
                    }
                    eVar.getConnectionsManager().sendRequest(tL_account_setMainProfileTab, null);
                    eoaVar.N1(true);
                    return;
                }
                return;
            default:
                i2b i2bVar = (i2b) obj;
                if (z) {
                    i2bVar.Q.remove(Integer.valueOf(i2));
                    Runnable runnable = (Runnable) i2bVar.R.remove(Integer.valueOf(i2));
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public a84(Object obj, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = i;
    }
}
