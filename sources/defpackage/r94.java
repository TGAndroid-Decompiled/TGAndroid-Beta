package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class r94 implements Runnable {
    public final byte a;
    public final boolean b;
    public final int c;
    public final Object d;

    public r94(Object obj, int i, boolean z, byte b) {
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
                aa4 aa4Var = (aa4) obj;
                zc3 zc3Var = aa4Var.N;
                byte b2 = aa4Var.a[i2].a.b;
                ok U = zc3Var.U();
                zc3Var.V(U, 1033, new yw2(U, i2, b2, z));
                return;
            case 1:
                m41 b0 = m41.b0((mj4) obj);
                if (z) {
                    G = hi6.G(i2, "FolderLinkAddedChats", new Object[0]);
                    i = 2131624026;
                } else {
                    G = hi6.G(i2, "FolderLinkRemovedChats", new Object[0]);
                    i = 2131624027;
                }
                e41 I = b0.I(i, G, hi6.M0(2131750622, null));
                I.j = 5000;
                I.j();
                return;
            case 2:
                lj7 lj7Var = (lj7) obj;
                int i3 = 0;
                while (i3 < lj7Var.I0.size()) {
                    if (((qi7) lj7Var.I0.get(i3)).a == i2) {
                        lj7Var.I0.remove(i3);
                        i3--;
                    }
                    i3++;
                }
                lj7Var.J0 = null;
                lj7Var.K0.clear();
                lj7Var.getNotificationCenter().k(186, new Object[0]);
                if (z) {
                    lj7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            case 3:
                HashMap hashMap = ((qga) obj).I;
                Boolean bool = (Boolean) hashMap.get(Integer.valueOf(i2));
                if (bool != null && bool.booleanValue() == z) {
                    hashMap.remove(Integer.valueOf(i2));
                    return;
                }
                return;
            case 4:
                qsa qsaVar = ((nqa) obj).a;
                e eVar = qsaVar.y1;
                if (eVar != null) {
                    if (z) {
                        TLRPC.TL_channels_setMainProfileTab tL_channels_setMainProfileTab = new TLRPC.TL_channels_setMainProfileTab();
                        tL_channels_setMainProfileTab.tab = qsa.a0(i2, true);
                        tL_channels_setMainProfileTab.channel = eVar.getMessagesController().h1(qsaVar.g1.id);
                        TLRPC.ChatFull chatFull = qsaVar.g1;
                        chatFull.flags2 |= 4194304;
                        chatFull.main_tab = tL_channels_setMainProfileTab.tab;
                        tL_account_setMainProfileTab = tL_channels_setMainProfileTab;
                    } else {
                        TLRPC.TL_account_setMainProfileTab tL_account_setMainProfileTab2 = new TLRPC.TL_account_setMainProfileTab();
                        TLRPC.ProfileTab a0 = qsa.a0(i2, true);
                        tL_account_setMainProfileTab2.tab = a0;
                        TLRPC.UserFull userFull = qsaVar.h1;
                        tL_account_setMainProfileTab = tL_account_setMainProfileTab2;
                        if (userFull != null) {
                            userFull.flags2 |= 1048576;
                            userFull.main_tab = a0;
                            eVar.getMessagesStorage().p2(qsaVar.h1, true);
                            tL_account_setMainProfileTab = tL_account_setMainProfileTab2;
                        }
                    }
                    eVar.getConnectionsManager().sendRequest(tL_account_setMainProfileTab, null);
                    qsaVar.S1(true);
                    return;
                }
                return;
            default:
                d7b d7bVar = (d7b) obj;
                if (z) {
                    d7bVar.Q.remove(Integer.valueOf(i2));
                    Runnable runnable = (Runnable) d7bVar.R.remove(Integer.valueOf(i2));
                    if (runnable != null) {
                        runnable.run();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public r94(Object obj, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = z;
        this.c = i;
    }
}
