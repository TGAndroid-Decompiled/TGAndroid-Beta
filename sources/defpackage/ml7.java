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
public final class ml7 implements Runnable {
    public final byte a;
    public final cq7 b;

    public ml7(cq7 cq7Var, byte b) {
        this.a = b;
        this.b = cq7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cq7 cq7Var = this.b;
        switch (b) {
            case 0:
                v28.f(cq7Var.currentAccount).k(198, new Object[0]);
                return;
            case 1:
                uo6.D0().j(cq7Var.currentAccount);
                return;
            case 2:
                cq7Var.h2 = false;
                return;
            case 3:
                j91 j91Var = cq7Var.C4;
                if (j91Var != null) {
                    j91Var.a(Boolean.TRUE);
                    cq7Var.C4 = null;
                    return;
                }
                return;
            case 4:
                cq7Var.getNotificationCenter().k(186, new Object[0]);
                return;
            case 5:
                j91 j91Var2 = cq7Var.C4;
                if (j91Var2 != null) {
                    j91Var2.a(Boolean.TRUE);
                    cq7Var.C4 = null;
                    return;
                }
                return;
            case 6:
                j91 j91Var3 = cq7Var.C4;
                if (j91Var3 != null) {
                    j91Var3.a(Boolean.FALSE);
                    cq7Var.C4 = null;
                    return;
                }
                return;
            case 7:
                cq7Var.u3();
                return;
            case 8:
                cq7 messagesController = cq7Var.getMessagesController();
                cq7Var.getNotificationCenter().a(messagesController, 141);
                cq7Var.getNotificationCenter().a(messagesController, 142);
                cq7Var.getNotificationCenter().a(messagesController, 143);
                cq7Var.getNotificationCenter().a(messagesController, 145);
                cq7Var.getNotificationCenter().a(messagesController, 146);
                cq7Var.getNotificationCenter().a(messagesController, 21);
                cq7Var.getNotificationCenter().a(messagesController, 51);
                return;
            case 9:
                ml7 ml7Var = cq7Var.G4;
                cn.r(ml7Var);
                long currentTime = cq7Var.N3 - cq7Var.getConnectionsManager().getCurrentTime();
                if (currentTime > 0) {
                    cn.h3(ml7Var, currentTime);
                    return;
                }
                return;
            case 10:
                cq7Var.getNotificationCenter().k(2, 524288);
                cq7Var.C5();
                return;
            case 11:
                a.w();
                ConnectionsManager connectionsManager = cq7Var.getConnectionsManager();
                connectionsManager.setPushConnectionEnabled(connectionsManager.isPushConnectionEnabled());
                return;
            case 12:
                yuc userConfig = cq7Var.getUserConfig();
                if ((userConfig.o0 != null || userConfig.n0 != null) && Math.abs(SystemClock.elapsedRealtime() - userConfig.p0) >= 1800000) {
                    userConfig.t();
                    return;
                }
                return;
            case 13:
                cq7Var.q(null, null, null);
                return;
            case 14:
                if (cq7Var.r4.H0.f) {
                    ConcurrentHashMap concurrentHashMap = gnd.a;
                    cn.g3(new ebb((byte) 25));
                    return;
                }
                return;
            case 15:
                cq7Var.e3(true);
                return;
            case 16:
                cq7Var.K(false);
                return;
            case 17:
                SharedPreferences sharedPreferences = cq7Var.c4;
                sharedPreferences.getBoolean("EnableContactJoined", true);
                cq7Var.D2 = sharedPreferences.getInt("nextTosCheckTime", 0);
                return;
            case 18:
                cq7Var.getNotificationCenter().k(49, new Object[0]);
                cq7Var.getNotificationCenter().k(2, 2);
                cq7Var.getUserConfig().u(true);
                return;
            case 19:
                cq7Var.getNotificationsController().g(0);
                return;
            case 20:
                cq7Var.getNotificationsController().g(1);
                return;
            case 21:
                cq7Var.getNotificationsController().g(2);
                return;
            case 22:
                cq7Var.getNotificationCenter().k(122, new Object[0]);
                return;
            case 23:
                cq7Var.getNotificationCenter().k(248, new Object[0]);
                return;
            case 24:
                cq7Var.getNotificationCenter().k(199, new Object[0]);
                return;
            case 25:
                HashSet hashSet = cq7Var.c5;
                if (!hashSet.isEmpty()) {
                    TLMethod_users_getRequirementsToContact tLMethod_users_getRequirementsToContact = new TLMethod_users_getRequirementsToContact();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        Long l = (Long) it.next();
                        l.getClass();
                        tLMethod_users_getRequirementsToContact.id.add(cq7Var.u1(cq7Var.b2(l)));
                        arrayList.add(l);
                    }
                    hashSet.clear();
                    if (!tLMethod_users_getRequirementsToContact.id.isEmpty()) {
                        cq7Var.getConnectionsManager().sendRequest(tLMethod_users_getRequirementsToContact, new o34(cq7Var, arrayList, (byte) 29));
                        return;
                    }
                    return;
                }
                return;
            case 26:
                jv6 jv6Var = new jv6();
                HashSet hashSet2 = cq7Var.n5;
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    Pair pair2 = (Pair) jv6Var.f(((sfb) pair.first).a);
                    if (pair2 == null) {
                        long j = ((sfb) pair.first).a;
                        pair2 = new Pair(new HashSet(), (AtomicBoolean) pair.second);
                        jv6Var.k(j, pair2);
                    }
                    if (!((AtomicBoolean) pair.second).get()) {
                        ((AtomicBoolean) pair2.second).set(false);
                    }
                    ((HashSet) pair2.first).add(Integer.valueOf(((sfb) pair.first).b));
                }
                hashSet2.clear();
                for (int i = 0; i < jv6Var.m(); i++) {
                    Pair pair3 = (Pair) jv6Var.n(i);
                    long j2 = jv6Var.j(i);
                    boolean z = ((AtomicBoolean) pair3.second).get();
                    TLMethod_messages_reportMessagesDelivery tLMethod_messages_reportMessagesDelivery = new TLMethod_messages_reportMessagesDelivery();
                    tLMethod_messages_reportMessagesDelivery.peer = cq7Var.n1(j2);
                    tLMethod_messages_reportMessagesDelivery.id.addAll((HashSet) pair3.first);
                    tLMethod_messages_reportMessagesDelivery.push = z;
                    cq7Var.getConnectionsManager().sendRequest(tLMethod_messages_reportMessagesDelivery, null);
                }
                return;
            case 27:
                cq7Var.S = true;
                return;
            case 28:
                cq7Var.getNotificationCenter().k(2, 4);
                return;
            default:
                cq7Var.x2 = 0L;
                cq7Var.B2 = null;
                cq7Var.r2 = cq7Var.getConnectionsManager().getCurrentTime() + 3600;
                cq7.g1().edit().putLong("proxy_dialog", cq7Var.x2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", cq7Var.r2).commit();
                return;
        }
    }
}
