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
public final class af7 implements Runnable {
    public final byte a;
    public final oj7 b;

    public af7(oj7 oj7Var, byte b) {
        this.a = b;
        this.b = oj7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oj7 oj7Var = this.b;
        switch (b) {
            case 0:
                uv7.f(oj7Var.currentAccount).k(198, new Object[0]);
                return;
            case 1:
                ki6.D0().j(oj7Var.currentAccount);
                return;
            case 2:
                u71 u71Var = oj7Var.y4;
                if (u71Var != null) {
                    u71Var.a(Boolean.TRUE);
                    oj7Var.y4 = null;
                    return;
                }
                return;
            case 3:
                oj7Var.getNotificationCenter().k(186, new Object[0]);
                return;
            case 4:
                u71 u71Var2 = oj7Var.y4;
                if (u71Var2 != null) {
                    u71Var2.a(Boolean.TRUE);
                    oj7Var.y4 = null;
                    return;
                }
                return;
            case 5:
                u71 u71Var3 = oj7Var.y4;
                if (u71Var3 != null) {
                    u71Var3.a(Boolean.FALSE);
                    oj7Var.y4 = null;
                    return;
                }
                return;
            case 6:
                oj7Var.p3();
                return;
            case 7:
                oj7 messagesController = oj7Var.getMessagesController();
                oj7Var.getNotificationCenter().a(messagesController, 141);
                oj7Var.getNotificationCenter().a(messagesController, 142);
                oj7Var.getNotificationCenter().a(messagesController, 143);
                oj7Var.getNotificationCenter().a(messagesController, 145);
                oj7Var.getNotificationCenter().a(messagesController, 146);
                oj7Var.getNotificationCenter().a(messagesController, 21);
                oj7Var.getNotificationCenter().a(messagesController, 51);
                return;
            case 8:
                af7 af7Var = oj7Var.C4;
                bm.r(af7Var);
                long currentTime = oj7Var.K3 - oj7Var.getConnectionsManager().getCurrentTime();
                if (currentTime > 0) {
                    bm.g3(af7Var, currentTime);
                    return;
                }
                return;
            case 9:
                oj7Var.getNotificationCenter().k(2, 524288);
                oj7Var.x5();
                return;
            case 10:
                oj7Var.q(null, null, null);
                return;
            case 11:
                a.w();
                ConnectionsManager connectionsManager = oj7Var.getConnectionsManager();
                connectionsManager.setPushConnectionEnabled(connectionsManager.isPushConnectionEnabled());
                return;
            case 12:
                ilc userConfig = oj7Var.getUserConfig();
                if ((userConfig.l0 != null || userConfig.k0 != null) && Math.abs(SystemClock.elapsedRealtime() - userConfig.m0) >= 1800000) {
                    userConfig.t();
                    return;
                }
                return;
            case 13:
                oj7Var.getNotificationCenter().k(49, new Object[0]);
                oj7Var.getNotificationCenter().k(2, 2);
                oj7Var.getUserConfig().u(true);
                return;
            case 14:
                oj7Var.getNotificationsController().g(0);
                return;
            case 15:
                oj7Var.getNotificationsController().g(1);
                return;
            case 16:
                oj7Var.getNotificationsController().g(2);
                return;
            case 17:
                if (oj7Var.n4.B0.f) {
                    ConcurrentHashMap concurrentHashMap = rbd.a;
                    bm.f3(new jxa((byte) 26));
                    return;
                }
                return;
            case 18:
                oj7Var.a3(true);
                return;
            case 19:
                oj7Var.K(false);
                return;
            case 20:
                SharedPreferences sharedPreferences = oj7Var.Z3;
                sharedPreferences.getBoolean("EnableContactJoined", true);
                oj7Var.A2 = sharedPreferences.getInt("nextTosCheckTime", 0);
                return;
            case 21:
                oj7Var.P = true;
                return;
            case 22:
                oj7Var.getNotificationCenter().k(122, new Object[0]);
                return;
            case 23:
                oj7Var.getNotificationCenter().k(245, new Object[0]);
                return;
            case 24:
                oj7Var.getNotificationCenter().k(199, new Object[0]);
                return;
            case 25:
                HashSet hashSet = oj7Var.Y4;
                if (!hashSet.isEmpty()) {
                    TL_account.getRequirementsToContact getrequirementstocontact = new TL_account.getRequirementsToContact();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        Long l = (Long) it.next();
                        l.getClass();
                        getrequirementstocontact.id.add(oj7Var.q1(oj7Var.X1(l)));
                        arrayList.add(l);
                    }
                    hashSet.clear();
                    if (!getrequirementstocontact.id.isEmpty()) {
                        oj7Var.getConnectionsManager().sendRequest(getrequirementstocontact, new oz3(oj7Var, arrayList, (byte) 28));
                        return;
                    }
                    return;
                }
                return;
            case 26:
                wo6 wo6Var = new wo6();
                HashSet hashSet2 = oj7Var.j5;
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    Pair pair2 = (Pair) wo6Var.f(((z6b) pair.first).a);
                    if (pair2 == null) {
                        long j = ((z6b) pair.first).a;
                        pair2 = new Pair(new HashSet(), (AtomicBoolean) pair.second);
                        wo6Var.k(j, pair2);
                    }
                    if (!((AtomicBoolean) pair.second).get()) {
                        ((AtomicBoolean) pair2.second).set(false);
                    }
                    ((HashSet) pair2.first).add(Integer.valueOf(((z6b) pair.first).b));
                }
                hashSet2.clear();
                for (int i = 0; i < wo6Var.m(); i++) {
                    Pair pair3 = (Pair) wo6Var.n(i);
                    long j2 = wo6Var.j(i);
                    boolean z = ((AtomicBoolean) pair3.second).get();
                    TLRPC.TL_reportMessagesDelivery tL_reportMessagesDelivery = new TLRPC.TL_reportMessagesDelivery();
                    tL_reportMessagesDelivery.peer = oj7Var.j1(j2);
                    tL_reportMessagesDelivery.id.addAll((HashSet) pair3.first);
                    tL_reportMessagesDelivery.push = z;
                    oj7Var.getConnectionsManager().sendRequest(tL_reportMessagesDelivery, null);
                }
                return;
            case 27:
                oj7Var.u2 = 0L;
                oj7Var.y2 = null;
                oj7Var.o2 = oj7Var.getConnectionsManager().getCurrentTime() + 3600;
                oj7.e1().edit().putLong("proxy_dialog", oj7Var.u2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", oj7Var.o2).commit();
                return;
            case 28:
                oj7Var.getNotificationCenter().k(2, 4);
                return;
            default:
                oj7Var.p3();
                return;
        }
    }
}
