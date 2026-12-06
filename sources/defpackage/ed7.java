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
public final class ed7 implements Runnable {
    public final byte a;
    public final qh7 b;

    public ed7(qh7 qh7Var, byte b) {
        this.a = b;
        this.b = qh7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qh7 qh7Var = this.b;
        switch (b) {
            case 0:
                yt7.f(qh7Var.currentAccount).k(198, new Object[0]);
                return;
            case 1:
                fg6.D0().j(qh7Var.currentAccount);
                return;
            case 2:
                m71 m71Var = qh7Var.y4;
                if (m71Var != null) {
                    m71Var.a(Boolean.TRUE);
                    qh7Var.y4 = null;
                    return;
                }
                return;
            case 3:
                qh7Var.getNotificationCenter().k(186, new Object[0]);
                return;
            case 4:
                m71 m71Var2 = qh7Var.y4;
                if (m71Var2 != null) {
                    m71Var2.a(Boolean.TRUE);
                    qh7Var.y4 = null;
                    return;
                }
                return;
            case 5:
                m71 m71Var3 = qh7Var.y4;
                if (m71Var3 != null) {
                    m71Var3.a(Boolean.FALSE);
                    qh7Var.y4 = null;
                    return;
                }
                return;
            case 6:
                qh7Var.p3();
                return;
            case 7:
                qh7 messagesController = qh7Var.getMessagesController();
                qh7Var.getNotificationCenter().a(messagesController, 141);
                qh7Var.getNotificationCenter().a(messagesController, 142);
                qh7Var.getNotificationCenter().a(messagesController, 143);
                qh7Var.getNotificationCenter().a(messagesController, 145);
                qh7Var.getNotificationCenter().a(messagesController, 146);
                qh7Var.getNotificationCenter().a(messagesController, 21);
                qh7Var.getNotificationCenter().a(messagesController, 51);
                return;
            case 8:
                ed7 ed7Var = qh7Var.C4;
                ul.r(ed7Var);
                long currentTime = qh7Var.K3 - qh7Var.getConnectionsManager().getCurrentTime();
                if (currentTime > 0) {
                    ul.f3(ed7Var, currentTime);
                    return;
                }
                return;
            case 9:
                qh7Var.getNotificationCenter().k(2, 524288);
                qh7Var.x5();
                return;
            case 10:
                qh7Var.q(null, null, null);
                return;
            case 11:
                a.w();
                ConnectionsManager connectionsManager = qh7Var.getConnectionsManager();
                connectionsManager.setPushConnectionEnabled(connectionsManager.isPushConnectionEnabled());
                return;
            case 12:
                uic userConfig = qh7Var.getUserConfig();
                if ((userConfig.l0 != null || userConfig.k0 != null) && Math.abs(SystemClock.elapsedRealtime() - userConfig.m0) >= 1800000) {
                    userConfig.t();
                    return;
                }
                return;
            case 13:
                qh7Var.getNotificationCenter().k(49, new Object[0]);
                qh7Var.getNotificationCenter().k(2, 2);
                qh7Var.getUserConfig().u(true);
                return;
            case 14:
                qh7Var.getNotificationsController().g(0);
                return;
            case 15:
                qh7Var.getNotificationsController().g(1);
                return;
            case 16:
                qh7Var.getNotificationsController().g(2);
                return;
            case 17:
                if (qh7Var.n4.D0.f) {
                    ConcurrentHashMap concurrentHashMap = z8d.a;
                    ul.e3(new eva((byte) 26));
                    return;
                }
                return;
            case 18:
                qh7Var.a3(true);
                return;
            case 19:
                qh7Var.K(false);
                return;
            case 20:
                SharedPreferences sharedPreferences = qh7Var.Z3;
                sharedPreferences.getBoolean("EnableContactJoined", true);
                qh7Var.A2 = sharedPreferences.getInt("nextTosCheckTime", 0);
                return;
            case 21:
                qh7Var.P = true;
                return;
            case 22:
                qh7Var.getNotificationCenter().k(122, new Object[0]);
                return;
            case 23:
                qh7Var.getNotificationCenter().k(245, new Object[0]);
                return;
            case 24:
                qh7Var.getNotificationCenter().k(199, new Object[0]);
                return;
            case 25:
                HashSet hashSet = qh7Var.Y4;
                if (!hashSet.isEmpty()) {
                    TL_account.getRequirementsToContact getrequirementstocontact = new TL_account.getRequirementsToContact();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        Long l = (Long) it.next();
                        l.getClass();
                        getrequirementstocontact.id.add(qh7Var.q1(qh7Var.X1(l)));
                        arrayList.add(l);
                    }
                    hashSet.clear();
                    if (!getrequirementstocontact.id.isEmpty()) {
                        qh7Var.getConnectionsManager().sendRequest(getrequirementstocontact, new vy3(qh7Var, arrayList, (byte) 28));
                        return;
                    }
                    return;
                }
                return;
            case 26:
                qm6 qm6Var = new qm6();
                HashSet hashSet2 = qh7Var.j5;
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    Pair pair2 = (Pair) qm6Var.f(((q4b) pair.first).a);
                    if (pair2 == null) {
                        long j = ((q4b) pair.first).a;
                        pair2 = new Pair(new HashSet(), (AtomicBoolean) pair.second);
                        qm6Var.k(j, pair2);
                    }
                    if (!((AtomicBoolean) pair.second).get()) {
                        ((AtomicBoolean) pair2.second).set(false);
                    }
                    ((HashSet) pair2.first).add(Integer.valueOf(((q4b) pair.first).b));
                }
                hashSet2.clear();
                for (int i = 0; i < qm6Var.m(); i++) {
                    Pair pair3 = (Pair) qm6Var.n(i);
                    long j2 = qm6Var.j(i);
                    boolean z = ((AtomicBoolean) pair3.second).get();
                    TLRPC.TL_reportMessagesDelivery tL_reportMessagesDelivery = new TLRPC.TL_reportMessagesDelivery();
                    tL_reportMessagesDelivery.peer = qh7Var.j1(j2);
                    tL_reportMessagesDelivery.id.addAll((HashSet) pair3.first);
                    tL_reportMessagesDelivery.push = z;
                    qh7Var.getConnectionsManager().sendRequest(tL_reportMessagesDelivery, null);
                }
                return;
            case 27:
                qh7Var.u2 = 0L;
                qh7Var.y2 = null;
                qh7Var.o2 = qh7Var.getConnectionsManager().getCurrentTime() + 3600;
                qh7.e1().edit().putLong("proxy_dialog", qh7Var.u2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", qh7Var.o2).commit();
                return;
            case 28:
                qh7Var.getNotificationCenter().k(2, 4);
                return;
            default:
                qh7Var.p3();
                return;
        }
    }
}
