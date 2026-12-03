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
public final class oc7 implements Runnable {
    public final byte a;
    public final ah7 b;

    public oc7(ah7 ah7Var, byte b) {
        this.a = b;
        this.b = ah7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ah7 ah7Var = this.b;
        switch (b) {
            case 0:
                es7.f(ah7Var.currentAccount).k(196, new Object[0]);
                return;
            case 1:
                qf6.D0().j(ah7Var.currentAccount);
                return;
            case 2:
                h71 h71Var = ah7Var.y4;
                if (h71Var != null) {
                    h71Var.a(Boolean.TRUE);
                    ah7Var.y4 = null;
                    return;
                }
                return;
            case 3:
                ah7Var.getNotificationCenter().k(184, new Object[0]);
                return;
            case 4:
                h71 h71Var2 = ah7Var.y4;
                if (h71Var2 != null) {
                    h71Var2.a(Boolean.TRUE);
                    ah7Var.y4 = null;
                    return;
                }
                return;
            case 5:
                h71 h71Var3 = ah7Var.y4;
                if (h71Var3 != null) {
                    h71Var3.a(Boolean.FALSE);
                    ah7Var.y4 = null;
                    return;
                }
                return;
            case 6:
                ah7Var.p3();
                return;
            case 7:
                ah7 messagesController = ah7Var.getMessagesController();
                ah7Var.getNotificationCenter().a(messagesController, 139);
                ah7Var.getNotificationCenter().a(messagesController, 140);
                ah7Var.getNotificationCenter().a(messagesController, 141);
                ah7Var.getNotificationCenter().a(messagesController, 143);
                ah7Var.getNotificationCenter().a(messagesController, 144);
                ah7Var.getNotificationCenter().a(messagesController, 21);
                ah7Var.getNotificationCenter().a(messagesController, 49);
                return;
            case 8:
                oc7 oc7Var = ah7Var.A4;
                pl.r(oc7Var);
                long currentTime = ah7Var.K3 - ah7Var.getConnectionsManager().getCurrentTime();
                if (currentTime > 0) {
                    pl.f3(oc7Var, currentTime);
                    return;
                }
                return;
            case 9:
                ah7Var.getNotificationCenter().k(2, 524288);
                ah7Var.x5();
                return;
            case 10:
                ah7Var.getNotificationsController().g(0);
                return;
            case 11:
                ah7Var.getNotificationsController().g(1);
                return;
            case 12:
                ah7Var.getNotificationsController().g(2);
                return;
            case 13:
                ah7Var.getNotificationCenter().k(47, new Object[0]);
                ah7Var.getNotificationCenter().k(2, 2);
                ah7Var.getUserConfig().u(true);
                return;
            case 14:
                a.w();
                ConnectionsManager connectionsManager = ah7Var.getConnectionsManager();
                connectionsManager.setPushConnectionEnabled(connectionsManager.isPushConnectionEnabled());
                return;
            case 15:
                ygc userConfig = ah7Var.getUserConfig();
                if ((userConfig.l0 != null || userConfig.k0 != null) && Math.abs(SystemClock.elapsedRealtime() - userConfig.m0) >= 1800000) {
                    userConfig.t();
                    return;
                }
                return;
            case 16:
                if (ah7Var.n4.C0.f) {
                    ConcurrentHashMap concurrentHashMap = c7d.a;
                    pl.e3(new hya((byte) 24));
                    return;
                }
                return;
            case 17:
                ah7Var.a3(true);
                return;
            case 18:
                ah7Var.K(false);
                return;
            case 19:
                SharedPreferences sharedPreferences = ah7Var.Z3;
                sharedPreferences.getBoolean("EnableContactJoined", true);
                ah7Var.A2 = sharedPreferences.getInt("nextTosCheckTime", 0);
                return;
            case 20:
                ah7Var.q(null, null, null);
                return;
            case 21:
                ah7Var.getNotificationCenter().k(120, new Object[0]);
                return;
            case 22:
                ah7Var.getNotificationCenter().k(243, new Object[0]);
                return;
            case 23:
                ah7Var.getNotificationCenter().k(197, new Object[0]);
                return;
            case 24:
                HashSet hashSet = ah7Var.W4;
                if (!hashSet.isEmpty()) {
                    TL_account.getRequirementsToContact getrequirementstocontact = new TL_account.getRequirementsToContact();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        Long l = (Long) it.next();
                        l.getClass();
                        getrequirementstocontact.id.add(ah7Var.q1(ah7Var.X1(l)));
                        arrayList.add(l);
                    }
                    hashSet.clear();
                    if (!getrequirementstocontact.id.isEmpty()) {
                        ah7Var.getConnectionsManager().sendRequest(getrequirementstocontact, new qy3(ah7Var, arrayList, (byte) 28));
                        return;
                    }
                    return;
                }
                return;
            case 25:
                bm6 bm6Var = new bm6();
                HashSet hashSet2 = ah7Var.h5;
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    Pair pair2 = (Pair) bm6Var.f(((v2b) pair.first).a);
                    if (pair2 == null) {
                        long j = ((v2b) pair.first).a;
                        pair2 = new Pair(new HashSet(), (AtomicBoolean) pair.second);
                        bm6Var.k(j, pair2);
                    }
                    if (!((AtomicBoolean) pair.second).get()) {
                        ((AtomicBoolean) pair2.second).set(false);
                    }
                    ((HashSet) pair2.first).add(Integer.valueOf(((v2b) pair.first).b));
                }
                hashSet2.clear();
                for (int i = 0; i < bm6Var.m(); i++) {
                    Pair pair3 = (Pair) bm6Var.n(i);
                    long j2 = bm6Var.j(i);
                    boolean z = ((AtomicBoolean) pair3.second).get();
                    TLRPC.TL_reportMessagesDelivery tL_reportMessagesDelivery = new TLRPC.TL_reportMessagesDelivery();
                    tL_reportMessagesDelivery.peer = ah7Var.j1(j2);
                    tL_reportMessagesDelivery.id.addAll((HashSet) pair3.first);
                    tL_reportMessagesDelivery.push = z;
                    ah7Var.getConnectionsManager().sendRequest(tL_reportMessagesDelivery, null);
                }
                return;
            case 26:
                ah7Var.u2 = 0L;
                ah7Var.y2 = null;
                ah7Var.o2 = ah7Var.getConnectionsManager().getCurrentTime() + 3600;
                ah7.e1().edit().putLong("proxy_dialog", ah7Var.u2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", ah7Var.o2).commit();
                return;
            case 27:
                ah7Var.P = true;
                return;
            case 28:
                ah7Var.getNotificationCenter().k(2, 4);
                return;
            default:
                ah7Var.getNotificationCenter().k(2, 64);
                return;
        }
    }
}
