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
public final class cg7 implements Runnable {
    public final byte a;
    public final pk7 b;

    public cg7(pk7 pk7Var, byte b) {
        this.a = b;
        this.b = pk7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pk7 pk7Var = this.b;
        switch (b) {
            case 0:
                xw7.f(pk7Var.currentAccount).k(198, new Object[0]);
                return;
            case 1:
                wi6.D0().j(pk7Var.currentAccount);
                return;
            case 2:
                pk7Var.e2 = false;
                return;
            case 3:
                r71 r71Var = pk7Var.y4;
                if (r71Var != null) {
                    r71Var.a(Boolean.TRUE);
                    pk7Var.y4 = null;
                    return;
                }
                return;
            case 4:
                pk7Var.getNotificationCenter().k(186, new Object[0]);
                return;
            case 5:
                r71 r71Var2 = pk7Var.y4;
                if (r71Var2 != null) {
                    r71Var2.a(Boolean.TRUE);
                    pk7Var.y4 = null;
                    return;
                }
                return;
            case 6:
                r71 r71Var3 = pk7Var.y4;
                if (r71Var3 != null) {
                    r71Var3.a(Boolean.FALSE);
                    pk7Var.y4 = null;
                    return;
                }
                return;
            case 7:
                pk7Var.r3();
                return;
            case 8:
                pk7 messagesController = pk7Var.getMessagesController();
                pk7Var.getNotificationCenter().a(messagesController, 141);
                pk7Var.getNotificationCenter().a(messagesController, 142);
                pk7Var.getNotificationCenter().a(messagesController, 143);
                pk7Var.getNotificationCenter().a(messagesController, 145);
                pk7Var.getNotificationCenter().a(messagesController, 146);
                pk7Var.getNotificationCenter().a(messagesController, 21);
                pk7Var.getNotificationCenter().a(messagesController, 51);
                return;
            case 9:
                cg7 cg7Var = pk7Var.C4;
                bm.r(cg7Var);
                long currentTime = pk7Var.K3 - pk7Var.getConnectionsManager().getCurrentTime();
                if (currentTime > 0) {
                    bm.h3(cg7Var, currentTime);
                    return;
                }
                return;
            case 10:
                pk7Var.getNotificationCenter().k(2, 524288);
                pk7Var.z5();
                return;
            case 11:
                a.w();
                ConnectionsManager connectionsManager = pk7Var.getConnectionsManager();
                connectionsManager.setPushConnectionEnabled(connectionsManager.isPushConnectionEnabled());
                return;
            case 12:
                znc userConfig = pk7Var.getUserConfig();
                if ((userConfig.l0 != null || userConfig.k0 != null) && Math.abs(SystemClock.elapsedRealtime() - userConfig.m0) >= 1800000) {
                    userConfig.t();
                    return;
                }
                return;
            case 13:
                pk7Var.q(null, null, null);
                return;
            case 14:
                if (pk7Var.n4.H0.f) {
                    ConcurrentHashMap concurrentHashMap = zed.a;
                    bm.g3(new g4b((byte) 25));
                    return;
                }
                return;
            case 15:
                pk7Var.b3(true);
                return;
            case 16:
                pk7Var.K(false);
                return;
            case 17:
                SharedPreferences sharedPreferences = pk7Var.Z3;
                sharedPreferences.getBoolean("EnableContactJoined", true);
                pk7Var.A2 = sharedPreferences.getInt("nextTosCheckTime", 0);
                return;
            case 18:
                pk7Var.getNotificationCenter().k(49, new Object[0]);
                pk7Var.getNotificationCenter().k(2, 2);
                pk7Var.getUserConfig().u(true);
                return;
            case 19:
                pk7Var.getNotificationsController().g(0);
                return;
            case 20:
                pk7Var.getNotificationsController().g(1);
                return;
            case 21:
                pk7Var.getNotificationsController().g(2);
                return;
            case 22:
                pk7Var.getNotificationCenter().k(122, new Object[0]);
                return;
            case 23:
                pk7Var.getNotificationCenter().k(248, new Object[0]);
                return;
            case 24:
                pk7Var.getNotificationCenter().k(199, new Object[0]);
                return;
            case 25:
                HashSet hashSet = pk7Var.Y4;
                if (!hashSet.isEmpty()) {
                    TLMethod_users_getRequirementsToContact tLMethod_users_getRequirementsToContact = new TLMethod_users_getRequirementsToContact();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        Long l = (Long) it.next();
                        l.getClass();
                        tLMethod_users_getRequirementsToContact.id.add(pk7Var.s1(pk7Var.Z1(l)));
                        arrayList.add(l);
                    }
                    hashSet.clear();
                    if (!tLMethod_users_getRequirementsToContact.id.isEmpty()) {
                        pk7Var.getConnectionsManager().sendRequest(tLMethod_users_getRequirementsToContact, new ze7(pk7Var, arrayList, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            case 26:
                kp6 kp6Var = new kp6();
                HashSet hashSet2 = pk7Var.j5;
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    Pair pair2 = (Pair) kp6Var.f(((t8b) pair.first).a);
                    if (pair2 == null) {
                        long j = ((t8b) pair.first).a;
                        pair2 = new Pair(new HashSet(), (AtomicBoolean) pair.second);
                        kp6Var.k(j, pair2);
                    }
                    if (!((AtomicBoolean) pair.second).get()) {
                        ((AtomicBoolean) pair2.second).set(false);
                    }
                    ((HashSet) pair2.first).add(Integer.valueOf(((t8b) pair.first).b));
                }
                hashSet2.clear();
                for (int i = 0; i < kp6Var.m(); i++) {
                    Pair pair3 = (Pair) kp6Var.n(i);
                    long j2 = kp6Var.j(i);
                    boolean z = ((AtomicBoolean) pair3.second).get();
                    TLMethod_messages_reportMessagesDelivery tLMethod_messages_reportMessagesDelivery = new TLMethod_messages_reportMessagesDelivery();
                    tLMethod_messages_reportMessagesDelivery.peer = pk7Var.l1(j2);
                    tLMethod_messages_reportMessagesDelivery.id.addAll((HashSet) pair3.first);
                    tLMethod_messages_reportMessagesDelivery.push = z;
                    pk7Var.getConnectionsManager().sendRequest(tLMethod_messages_reportMessagesDelivery, null);
                }
                return;
            case 27:
                pk7Var.P = true;
                return;
            case 28:
                pk7Var.u2 = 0L;
                pk7Var.y2 = null;
                pk7Var.o2 = pk7Var.getConnectionsManager().getCurrentTime() + 3600;
                pk7.e1().edit().putLong("proxy_dialog", pk7Var.u2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", pk7Var.o2).commit();
                return;
            default:
                pk7Var.getNotificationCenter().k(2, 4);
                return;
        }
    }
}
