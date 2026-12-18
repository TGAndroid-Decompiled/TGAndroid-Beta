package defpackage;

import android.content.SharedPreferences;
import android.os.SystemClock;
import android.util.Pair;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class qk7 implements Runnable {
    public final byte a;
    public final ep7 b;

    public qk7(ep7 ep7Var, byte b) {
        this.a = b;
        this.b = ep7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                v18.f(ep7Var.currentAccount).k(198, new Object[0]);
                return;
            case 1:
                on6.D0().j(ep7Var.currentAccount);
                return;
            case 2:
                l81 l81Var = ep7Var.B4;
                if (l81Var != null) {
                    l81Var.a(Boolean.TRUE);
                    ep7Var.B4 = null;
                    return;
                }
                return;
            case 3:
                ep7Var.getNotificationCenter().k(186, new Object[0]);
                return;
            case 4:
                l81 l81Var2 = ep7Var.B4;
                if (l81Var2 != null) {
                    l81Var2.a(Boolean.TRUE);
                    ep7Var.B4 = null;
                    return;
                }
                return;
            case 5:
                l81 l81Var3 = ep7Var.B4;
                if (l81Var3 != null) {
                    l81Var3.a(Boolean.FALSE);
                    ep7Var.B4 = null;
                    return;
                }
                return;
            case 6:
                ep7Var.p3();
                return;
            case 7:
                ep7 messagesController = ep7Var.getMessagesController();
                ep7Var.getNotificationCenter().a(messagesController, 141);
                ep7Var.getNotificationCenter().a(messagesController, 142);
                ep7Var.getNotificationCenter().a(messagesController, 143);
                ep7Var.getNotificationCenter().a(messagesController, 145);
                ep7Var.getNotificationCenter().a(messagesController, 146);
                ep7Var.getNotificationCenter().a(messagesController, 21);
                ep7Var.getNotificationCenter().a(messagesController, 51);
                return;
            case 8:
                qk7 qk7Var = ep7Var.F4;
                cm.r(qk7Var);
                long currentTime = ep7Var.N3 - ep7Var.getConnectionsManager().getCurrentTime();
                if (currentTime > 0) {
                    cm.g3(qk7Var, currentTime);
                    return;
                }
                return;
            case 9:
                ep7Var.getNotificationCenter().k(2, 524288);
                ep7Var.x5();
                return;
            case 10:
                ep7Var.q(null, null, null);
                return;
            case 11:
                a.w();
                ConnectionsManager connectionsManager = ep7Var.getConnectionsManager();
                connectionsManager.setPushConnectionEnabled(connectionsManager.isPushConnectionEnabled());
                return;
            case 12:
                ztc userConfig = ep7Var.getUserConfig();
                if ((userConfig.o0 != null || userConfig.n0 != null) && Math.abs(SystemClock.elapsedRealtime() - userConfig.p0) >= 1800000) {
                    userConfig.t();
                    return;
                }
                return;
            case 13:
                ep7Var.getNotificationCenter().k(49, new Object[0]);
                ep7Var.getNotificationCenter().k(2, 2);
                ep7Var.getUserConfig().u(true);
                return;
            case 14:
                ep7Var.getNotificationsController().g(0);
                return;
            case 15:
                ep7Var.getNotificationsController().g(1);
                return;
            case 16:
                ep7Var.getNotificationsController().g(2);
                return;
            case 17:
                if (ep7Var.q4.C0.f) {
                    ConcurrentHashMap concurrentHashMap = amd.a;
                    cm.f3(new f5b((byte) 26));
                    return;
                }
                return;
            case 18:
                ep7Var.a3(true);
                return;
            case 19:
                ep7Var.K(false);
                return;
            case 20:
                SharedPreferences sharedPreferences = ep7Var.c4;
                sharedPreferences.getBoolean("EnableContactJoined", true);
                ep7Var.D2 = sharedPreferences.getInt("nextTosCheckTime", 0);
                return;
            case 21:
                ep7Var.S = true;
                return;
            case 22:
                ep7Var.getNotificationCenter().k(122, new Object[0]);
                return;
            case 23:
                ep7Var.getNotificationCenter().k(245, new Object[0]);
                return;
            case 24:
                ep7Var.getNotificationCenter().k(199, new Object[0]);
                return;
            case 25:
                HashSet hashSet = ep7Var.b5;
                if (!hashSet.isEmpty()) {
                    TL_account.getRequirementsToContact getrequirementstocontact = new TL_account.getRequirementsToContact();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        Long l = (Long) it.next();
                        l.getClass();
                        getrequirementstocontact.id.add(ep7Var.q1(ep7Var.X1(l)));
                        arrayList.add(l);
                    }
                    hashSet.clear();
                    if (!getrequirementstocontact.id.isEmpty()) {
                        ep7Var.getConnectionsManager().sendRequest(getrequirementstocontact, new i24(ep7Var, arrayList, (byte) 29));
                        return;
                    }
                    return;
                }
                return;
            case 26:
                cu6 cu6Var = new cu6();
                HashSet hashSet2 = ep7Var.m5;
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    Pair pair2 = (Pair) cu6Var.f(((teb) pair.first).a);
                    if (pair2 == null) {
                        long j = ((teb) pair.first).a;
                        pair2 = new Pair(new HashSet(), (AtomicBoolean) pair.second);
                        cu6Var.k(j, pair2);
                    }
                    if (!((AtomicBoolean) pair.second).get()) {
                        ((AtomicBoolean) pair2.second).set(false);
                    }
                    ((HashSet) pair2.first).add(Integer.valueOf(((teb) pair.first).b));
                }
                hashSet2.clear();
                for (int i = 0; i < cu6Var.m(); i++) {
                    Pair pair3 = (Pair) cu6Var.n(i);
                    long j2 = cu6Var.j(i);
                    boolean z = ((AtomicBoolean) pair3.second).get();
                    TLRPC.TL_reportMessagesDelivery tL_reportMessagesDelivery = new TLRPC.TL_reportMessagesDelivery();
                    tL_reportMessagesDelivery.peer = ep7Var.j1(j2);
                    tL_reportMessagesDelivery.id.addAll((HashSet) pair3.first);
                    tL_reportMessagesDelivery.push = z;
                    ep7Var.getConnectionsManager().sendRequest(tL_reportMessagesDelivery, null);
                }
                return;
            case 27:
                ep7Var.x2 = 0L;
                ep7Var.B2 = null;
                ep7Var.r2 = ep7Var.getConnectionsManager().getCurrentTime() + 3600;
                ep7.e1().edit().putLong("proxy_dialog", ep7Var.x2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", ep7Var.r2).commit();
                return;
            case 28:
                ep7Var.getNotificationCenter().k(2, 4);
                return;
            default:
                ep7Var.p3();
                return;
        }
    }
}
