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
public final class je7 implements Runnable {
    public final byte a;
    public final xi7 b;

    public je7(xi7 xi7Var, byte b) {
        this.a = b;
        this.b = xi7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xi7 xi7Var = this.b;
        switch (b) {
            case 0:
                dv7.f(xi7Var.currentAccount).k(198, new Object[0]);
                return;
            case 1:
                kh6.D0().j(xi7Var.currentAccount);
                return;
            case 2:
                r71 r71Var = xi7Var.y4;
                if (r71Var != null) {
                    r71Var.a(Boolean.TRUE);
                    xi7Var.y4 = null;
                    return;
                }
                return;
            case 3:
                xi7Var.getNotificationCenter().k(186, new Object[0]);
                return;
            case 4:
                r71 r71Var2 = xi7Var.y4;
                if (r71Var2 != null) {
                    r71Var2.a(Boolean.TRUE);
                    xi7Var.y4 = null;
                    return;
                }
                return;
            case 5:
                r71 r71Var3 = xi7Var.y4;
                if (r71Var3 != null) {
                    r71Var3.a(Boolean.FALSE);
                    xi7Var.y4 = null;
                    return;
                }
                return;
            case 6:
                xi7Var.p3();
                return;
            case 7:
                xi7 messagesController = xi7Var.getMessagesController();
                xi7Var.getNotificationCenter().a(messagesController, 141);
                xi7Var.getNotificationCenter().a(messagesController, 142);
                xi7Var.getNotificationCenter().a(messagesController, 143);
                xi7Var.getNotificationCenter().a(messagesController, 145);
                xi7Var.getNotificationCenter().a(messagesController, 146);
                xi7Var.getNotificationCenter().a(messagesController, 21);
                xi7Var.getNotificationCenter().a(messagesController, 51);
                return;
            case 8:
                je7 je7Var = xi7Var.C4;
                bm.r(je7Var);
                long currentTime = xi7Var.K3 - xi7Var.getConnectionsManager().getCurrentTime();
                if (currentTime > 0) {
                    bm.g3(je7Var, currentTime);
                    return;
                }
                return;
            case 9:
                xi7Var.getNotificationCenter().k(2, 524288);
                xi7Var.x5();
                return;
            case 10:
                xi7Var.q(null, null, null);
                return;
            case 11:
                a.w();
                ConnectionsManager connectionsManager = xi7Var.getConnectionsManager();
                connectionsManager.setPushConnectionEnabled(connectionsManager.isPushConnectionEnabled());
                return;
            case 12:
                njc userConfig = xi7Var.getUserConfig();
                if ((userConfig.l0 != null || userConfig.k0 != null) && Math.abs(SystemClock.elapsedRealtime() - userConfig.m0) >= 1800000) {
                    userConfig.t();
                    return;
                }
                return;
            case 13:
                xi7Var.getNotificationCenter().k(49, new Object[0]);
                xi7Var.getNotificationCenter().k(2, 2);
                xi7Var.getUserConfig().u(true);
                return;
            case 14:
                xi7Var.getNotificationsController().g(0);
                return;
            case 15:
                xi7Var.getNotificationsController().g(1);
                return;
            case 16:
                xi7Var.getNotificationsController().g(2);
                return;
            case 17:
                if (xi7Var.n4.D0.f) {
                    ConcurrentHashMap concurrentHashMap = s9d.a;
                    bm.f3(new mta((byte) 27));
                    return;
                }
                return;
            case 18:
                xi7Var.a3(true);
                return;
            case 19:
                xi7Var.K(false);
                return;
            case 20:
                SharedPreferences sharedPreferences = xi7Var.Z3;
                sharedPreferences.getBoolean("EnableContactJoined", true);
                xi7Var.A2 = sharedPreferences.getInt("nextTosCheckTime", 0);
                return;
            case 21:
                xi7Var.P = true;
                return;
            case 22:
                xi7Var.getNotificationCenter().k(122, new Object[0]);
                return;
            case 23:
                xi7Var.getNotificationCenter().k(245, new Object[0]);
                return;
            case 24:
                xi7Var.getNotificationCenter().k(199, new Object[0]);
                return;
            case 25:
                HashSet hashSet = xi7Var.Y4;
                if (!hashSet.isEmpty()) {
                    TL_account.getRequirementsToContact getrequirementstocontact = new TL_account.getRequirementsToContact();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        Long l = (Long) it.next();
                        l.getClass();
                        getrequirementstocontact.id.add(xi7Var.q1(xi7Var.X1(l)));
                        arrayList.add(l);
                    }
                    hashSet.clear();
                    if (!getrequirementstocontact.id.isEmpty()) {
                        xi7Var.getConnectionsManager().sendRequest(getrequirementstocontact, new zy3(xi7Var, arrayList, (byte) 28));
                        return;
                    }
                    return;
                }
                return;
            case 26:
                wn6 wn6Var = new wn6();
                HashSet hashSet2 = xi7Var.j5;
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    Pair pair2 = (Pair) wn6Var.f(((l5b) pair.first).a);
                    if (pair2 == null) {
                        long j = ((l5b) pair.first).a;
                        pair2 = new Pair(new HashSet(), (AtomicBoolean) pair.second);
                        wn6Var.k(j, pair2);
                    }
                    if (!((AtomicBoolean) pair.second).get()) {
                        ((AtomicBoolean) pair2.second).set(false);
                    }
                    ((HashSet) pair2.first).add(Integer.valueOf(((l5b) pair.first).b));
                }
                hashSet2.clear();
                for (int i = 0; i < wn6Var.m(); i++) {
                    Pair pair3 = (Pair) wn6Var.n(i);
                    long j2 = wn6Var.j(i);
                    boolean z = ((AtomicBoolean) pair3.second).get();
                    TLRPC.TL_reportMessagesDelivery tL_reportMessagesDelivery = new TLRPC.TL_reportMessagesDelivery();
                    tL_reportMessagesDelivery.peer = xi7Var.j1(j2);
                    tL_reportMessagesDelivery.id.addAll((HashSet) pair3.first);
                    tL_reportMessagesDelivery.push = z;
                    xi7Var.getConnectionsManager().sendRequest(tL_reportMessagesDelivery, null);
                }
                return;
            case 27:
                xi7Var.u2 = 0L;
                xi7Var.y2 = null;
                xi7Var.o2 = xi7Var.getConnectionsManager().getCurrentTime() + 3600;
                xi7.e1().edit().putLong("proxy_dialog", xi7Var.u2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", xi7Var.o2).commit();
                return;
            case 28:
                xi7Var.getNotificationCenter().k(2, 4);
                return;
            default:
                xi7Var.p3();
                return;
        }
    }
}
