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
import org.telegram.tlgen.TLMethod_messages_reportMessagesDelivery;
import org.telegram.tlgen.TLMethod_users_getRequirementsToContact;
public final class cm7 implements Runnable {
    public final byte a;
    public final pq7 b;

    public cm7(pq7 pq7Var, byte b) {
        this.a = b;
        this.b = pq7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pq7 pq7Var = this.b;
        switch (b) {
            case 0:
                j38.f(pq7Var.currentAccount).k(198, new Object[0]);
                return;
            case 1:
                xo6.D0().j(pq7Var.currentAccount);
                return;
            case 2:
                pq7Var.h2 = false;
                return;
            case 3:
                l91 l91Var = pq7Var.C4;
                if (l91Var != null) {
                    l91Var.a(Boolean.TRUE);
                    pq7Var.C4 = null;
                    return;
                }
                return;
            case 4:
                pq7Var.getNotificationCenter().k(186, new Object[0]);
                return;
            case 5:
                l91 l91Var2 = pq7Var.C4;
                if (l91Var2 != null) {
                    l91Var2.a(Boolean.TRUE);
                    pq7Var.C4 = null;
                    return;
                }
                return;
            case 6:
                l91 l91Var3 = pq7Var.C4;
                if (l91Var3 != null) {
                    l91Var3.a(Boolean.FALSE);
                    pq7Var.C4 = null;
                    return;
                }
                return;
            case 7:
                pq7Var.t3();
                return;
            case 8:
                pq7 messagesController = pq7Var.getMessagesController();
                pq7Var.getNotificationCenter().a(messagesController, 141);
                pq7Var.getNotificationCenter().a(messagesController, 142);
                pq7Var.getNotificationCenter().a(messagesController, 143);
                pq7Var.getNotificationCenter().a(messagesController, 145);
                pq7Var.getNotificationCenter().a(messagesController, 146);
                pq7Var.getNotificationCenter().a(messagesController, 21);
                pq7Var.getNotificationCenter().a(messagesController, 51);
                return;
            case 9:
                cm7 cm7Var = pq7Var.G4;
                cn.r(cm7Var);
                long currentTime = pq7Var.N3 - pq7Var.getConnectionsManager().getCurrentTime();
                if (currentTime > 0) {
                    cn.h3(cm7Var, currentTime);
                    return;
                }
                return;
            case 10:
                pq7Var.getNotificationCenter().k(2, 524288);
                pq7Var.B5();
                return;
            case 11:
                a.w();
                ConnectionsManager connectionsManager = pq7Var.getConnectionsManager();
                connectionsManager.setPushConnectionEnabled(connectionsManager.isPushConnectionEnabled());
                return;
            case 12:
                hwc userConfig = pq7Var.getUserConfig();
                if ((userConfig.o0 != null || userConfig.n0 != null) && Math.abs(SystemClock.elapsedRealtime() - userConfig.p0) >= 1800000) {
                    userConfig.t();
                    return;
                }
                return;
            case 13:
                pq7Var.q(null, null, null);
                return;
            case 14:
                if (pq7Var.r4.H0.f) {
                    ConcurrentHashMap concurrentHashMap = ood.a;
                    cn.g3(new ccb((byte) 25));
                    return;
                }
                return;
            case 15:
                pq7Var.d3(true);
                return;
            case 16:
                pq7Var.K(false);
                return;
            case 17:
                SharedPreferences sharedPreferences = pq7Var.c4;
                sharedPreferences.getBoolean("EnableContactJoined", true);
                pq7Var.D2 = sharedPreferences.getInt("nextTosCheckTime", 0);
                return;
            case 18:
                pq7Var.getNotificationCenter().k(49, new Object[0]);
                pq7Var.getNotificationCenter().k(2, 2);
                pq7Var.getUserConfig().u(true);
                return;
            case 19:
                pq7Var.getNotificationsController().g(0);
                return;
            case 20:
                pq7Var.getNotificationsController().g(1);
                return;
            case 21:
                pq7Var.getNotificationsController().g(2);
                return;
            case 22:
                pq7Var.getNotificationCenter().k(122, new Object[0]);
                return;
            case 23:
                pq7Var.getNotificationCenter().k(248, new Object[0]);
                return;
            case 24:
                pq7Var.getNotificationCenter().k(199, new Object[0]);
                return;
            case 25:
                HashSet hashSet = pq7Var.c5;
                if (!hashSet.isEmpty()) {
                    TLMethod_users_getRequirementsToContact tLMethod_users_getRequirementsToContact = new TLMethod_users_getRequirementsToContact();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        Long l = (Long) it.next();
                        l.getClass();
                        tLMethod_users_getRequirementsToContact.id.add(pq7Var.t1(pq7Var.a2(l)));
                        arrayList.add(l);
                    }
                    hashSet.clear();
                    if (!tLMethod_users_getRequirementsToContact.id.isEmpty()) {
                        pq7Var.getConnectionsManager().sendRequest(tLMethod_users_getRequirementsToContact, new al7(pq7Var, arrayList, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            case 26:
                mv6 mv6Var = new mv6();
                HashSet hashSet2 = pq7Var.n5;
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    Pair pair2 = (Pair) mv6Var.f(((rgb) pair.first).a);
                    if (pair2 == null) {
                        long j = ((rgb) pair.first).a;
                        pair2 = new Pair(new HashSet(), (AtomicBoolean) pair.second);
                        mv6Var.k(j, pair2);
                    }
                    if (!((AtomicBoolean) pair.second).get()) {
                        ((AtomicBoolean) pair2.second).set(false);
                    }
                    ((HashSet) pair2.first).add(Integer.valueOf(((rgb) pair.first).b));
                }
                hashSet2.clear();
                for (int i = 0; i < mv6Var.m(); i++) {
                    Pair pair3 = (Pair) mv6Var.n(i);
                    long j2 = mv6Var.j(i);
                    boolean z = ((AtomicBoolean) pair3.second).get();
                    TLMethod_messages_reportMessagesDelivery tLMethod_messages_reportMessagesDelivery = new TLMethod_messages_reportMessagesDelivery();
                    tLMethod_messages_reportMessagesDelivery.peer = pq7Var.m1(j2);
                    tLMethod_messages_reportMessagesDelivery.id.addAll((HashSet) pair3.first);
                    tLMethod_messages_reportMessagesDelivery.push = z;
                    pq7Var.getConnectionsManager().sendRequest(tLMethod_messages_reportMessagesDelivery, null);
                }
                return;
            case 27:
                pq7Var.S = true;
                return;
            case 28:
                pq7Var.x2 = 0L;
                pq7Var.B2 = null;
                pq7Var.r2 = pq7Var.getConnectionsManager().getCurrentTime() + 3600;
                pq7.f1().edit().putLong("proxy_dialog", pq7Var.x2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", pq7Var.r2).commit();
                return;
            default:
                pq7Var.getNotificationCenter().k(2, 4);
                return;
        }
    }
}
