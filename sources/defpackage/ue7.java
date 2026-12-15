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
public final class ue7 implements Runnable {
    public final byte a;
    public final ij7 b;

    public ue7(ij7 ij7Var, byte b) {
        this.a = b;
        this.b = ij7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ij7 ij7Var = this.b;
        switch (b) {
            case 0:
                ov7.f(ij7Var.currentAccount).k(198, new Object[0]);
                return;
            case 1:
                fi6.D0().j(ij7Var.currentAccount);
                return;
            case 2:
                u71 u71Var = ij7Var.y4;
                if (u71Var != null) {
                    u71Var.a(Boolean.TRUE);
                    ij7Var.y4 = null;
                    return;
                }
                return;
            case 3:
                ij7Var.getNotificationCenter().k(186, new Object[0]);
                return;
            case 4:
                u71 u71Var2 = ij7Var.y4;
                if (u71Var2 != null) {
                    u71Var2.a(Boolean.TRUE);
                    ij7Var.y4 = null;
                    return;
                }
                return;
            case 5:
                u71 u71Var3 = ij7Var.y4;
                if (u71Var3 != null) {
                    u71Var3.a(Boolean.FALSE);
                    ij7Var.y4 = null;
                    return;
                }
                return;
            case 6:
                ij7Var.p3();
                return;
            case 7:
                ij7 messagesController = ij7Var.getMessagesController();
                ij7Var.getNotificationCenter().a(messagesController, 141);
                ij7Var.getNotificationCenter().a(messagesController, 142);
                ij7Var.getNotificationCenter().a(messagesController, 143);
                ij7Var.getNotificationCenter().a(messagesController, 145);
                ij7Var.getNotificationCenter().a(messagesController, 146);
                ij7Var.getNotificationCenter().a(messagesController, 21);
                ij7Var.getNotificationCenter().a(messagesController, 51);
                return;
            case 8:
                ue7 ue7Var = ij7Var.C4;
                bm.r(ue7Var);
                long currentTime = ij7Var.K3 - ij7Var.getConnectionsManager().getCurrentTime();
                if (currentTime > 0) {
                    bm.g3(ue7Var, currentTime);
                    return;
                }
                return;
            case 9:
                ij7Var.getNotificationCenter().k(2, 524288);
                ij7Var.x5();
                return;
            case 10:
                ij7Var.q(null, null, null);
                return;
            case 11:
                a.w();
                ConnectionsManager connectionsManager = ij7Var.getConnectionsManager();
                connectionsManager.setPushConnectionEnabled(connectionsManager.isPushConnectionEnabled());
                return;
            case 12:
                wkc userConfig = ij7Var.getUserConfig();
                if ((userConfig.l0 != null || userConfig.k0 != null) && Math.abs(SystemClock.elapsedRealtime() - userConfig.m0) >= 1800000) {
                    userConfig.t();
                    return;
                }
                return;
            case 13:
                ij7Var.getNotificationCenter().k(49, new Object[0]);
                ij7Var.getNotificationCenter().k(2, 2);
                ij7Var.getUserConfig().u(true);
                return;
            case 14:
                ij7Var.getNotificationsController().g(0);
                return;
            case 15:
                ij7Var.getNotificationsController().g(1);
                return;
            case 16:
                ij7Var.getNotificationsController().g(2);
                return;
            case 17:
                if (ij7Var.n4.B0.f) {
                    ConcurrentHashMap concurrentHashMap = ebd.a;
                    bm.f3(new dxa((byte) 26));
                    return;
                }
                return;
            case 18:
                ij7Var.a3(true);
                return;
            case 19:
                ij7Var.K(false);
                return;
            case 20:
                SharedPreferences sharedPreferences = ij7Var.Z3;
                sharedPreferences.getBoolean("EnableContactJoined", true);
                ij7Var.A2 = sharedPreferences.getInt("nextTosCheckTime", 0);
                return;
            case 21:
                ij7Var.P = true;
                return;
            case 22:
                ij7Var.getNotificationCenter().k(122, new Object[0]);
                return;
            case 23:
                ij7Var.getNotificationCenter().k(245, new Object[0]);
                return;
            case 24:
                ij7Var.getNotificationCenter().k(199, new Object[0]);
                return;
            case 25:
                HashSet hashSet = ij7Var.Y4;
                if (!hashSet.isEmpty()) {
                    TL_account.getRequirementsToContact getrequirementstocontact = new TL_account.getRequirementsToContact();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        Long l = (Long) it.next();
                        l.getClass();
                        getrequirementstocontact.id.add(ij7Var.q1(ij7Var.X1(l)));
                        arrayList.add(l);
                    }
                    hashSet.clear();
                    if (!getrequirementstocontact.id.isEmpty()) {
                        ij7Var.getConnectionsManager().sendRequest(getrequirementstocontact, new lz3(ij7Var, arrayList, (byte) 28));
                        return;
                    }
                    return;
                }
                return;
            case 26:
                ro6 ro6Var = new ro6();
                HashSet hashSet2 = ij7Var.j5;
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    Pair pair2 = (Pair) ro6Var.f(((t6b) pair.first).a);
                    if (pair2 == null) {
                        long j = ((t6b) pair.first).a;
                        pair2 = new Pair(new HashSet(), (AtomicBoolean) pair.second);
                        ro6Var.k(j, pair2);
                    }
                    if (!((AtomicBoolean) pair.second).get()) {
                        ((AtomicBoolean) pair2.second).set(false);
                    }
                    ((HashSet) pair2.first).add(Integer.valueOf(((t6b) pair.first).b));
                }
                hashSet2.clear();
                for (int i = 0; i < ro6Var.m(); i++) {
                    Pair pair3 = (Pair) ro6Var.n(i);
                    long j2 = ro6Var.j(i);
                    boolean z = ((AtomicBoolean) pair3.second).get();
                    TLRPC.TL_reportMessagesDelivery tL_reportMessagesDelivery = new TLRPC.TL_reportMessagesDelivery();
                    tL_reportMessagesDelivery.peer = ij7Var.j1(j2);
                    tL_reportMessagesDelivery.id.addAll((HashSet) pair3.first);
                    tL_reportMessagesDelivery.push = z;
                    ij7Var.getConnectionsManager().sendRequest(tL_reportMessagesDelivery, null);
                }
                return;
            case 27:
                ij7Var.u2 = 0L;
                ij7Var.y2 = null;
                ij7Var.o2 = ij7Var.getConnectionsManager().getCurrentTime() + 3600;
                ij7.e1().edit().putLong("proxy_dialog", ij7Var.u2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", ij7Var.o2).commit();
                return;
            case 28:
                ij7Var.getNotificationCenter().k(2, 4);
                return;
            default:
                ij7Var.p3();
                return;
        }
    }
}
