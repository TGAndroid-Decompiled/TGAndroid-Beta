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
public final class nc7 implements Runnable {
    public final byte a;
    public final yg7 b;

    public nc7(yg7 yg7Var, byte b) {
        this.a = b;
        this.b = yg7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yg7 yg7Var = this.b;
        switch (b) {
            case 0:
                ds7.f(yg7Var.currentAccount).k(196, new Object[0]);
                return;
            case 1:
                of6.D0().j(yg7Var.currentAccount);
                return;
            case 2:
                g71 g71Var = yg7Var.w4;
                if (g71Var != null) {
                    g71Var.a(Boolean.TRUE);
                    yg7Var.w4 = null;
                    return;
                }
                return;
            case 3:
                yg7Var.getNotificationCenter().k(184, new Object[0]);
                return;
            case 4:
                g71 g71Var2 = yg7Var.w4;
                if (g71Var2 != null) {
                    g71Var2.a(Boolean.TRUE);
                    yg7Var.w4 = null;
                    return;
                }
                return;
            case 5:
                g71 g71Var3 = yg7Var.w4;
                if (g71Var3 != null) {
                    g71Var3.a(Boolean.FALSE);
                    yg7Var.w4 = null;
                    return;
                }
                return;
            case 6:
                yg7Var.o3();
                return;
            case 7:
                yg7 messagesController = yg7Var.getMessagesController();
                yg7Var.getNotificationCenter().a(messagesController, 139);
                yg7Var.getNotificationCenter().a(messagesController, 140);
                yg7Var.getNotificationCenter().a(messagesController, 141);
                yg7Var.getNotificationCenter().a(messagesController, 143);
                yg7Var.getNotificationCenter().a(messagesController, 144);
                yg7Var.getNotificationCenter().a(messagesController, 21);
                yg7Var.getNotificationCenter().a(messagesController, 49);
                return;
            case 8:
                nc7 nc7Var = yg7Var.y4;
                ol.r(nc7Var);
                long currentTime = yg7Var.I3 - yg7Var.getConnectionsManager().getCurrentTime();
                if (currentTime > 0) {
                    ol.e3(nc7Var, currentTime);
                    return;
                }
                return;
            case 9:
                yg7Var.getNotificationCenter().k(2, 524288);
                yg7Var.v5();
                return;
            case 10:
                yg7Var.getNotificationCenter().k(47, new Object[0]);
                yg7Var.getNotificationCenter().k(2, 2);
                yg7Var.getUserConfig().u(true);
                return;
            case 11:
                a.w();
                ConnectionsManager connectionsManager = yg7Var.getConnectionsManager();
                connectionsManager.setPushConnectionEnabled(connectionsManager.isPushConnectionEnabled());
                return;
            case 12:
                xgc userConfig = yg7Var.getUserConfig();
                if ((userConfig.l0 != null || userConfig.k0 != null) && Math.abs(SystemClock.elapsedRealtime() - userConfig.m0) >= 1800000) {
                    userConfig.t();
                    return;
                }
                return;
            case 13:
                if (yg7Var.l4.C0.f) {
                    ConcurrentHashMap concurrentHashMap = b7d.a;
                    ol.d3(new gya((byte) 24));
                    return;
                }
                return;
            case 14:
                yg7Var.Z2(true);
                return;
            case 15:
                yg7Var.getNotificationsController().g(0);
                return;
            case 16:
                yg7Var.getNotificationsController().g(1);
                return;
            case 17:
                yg7Var.K(false);
                return;
            case 18:
                yg7Var.getNotificationsController().g(2);
                return;
            case 19:
                SharedPreferences sharedPreferences = yg7Var.X3;
                sharedPreferences.getBoolean("EnableContactJoined", true);
                yg7Var.y2 = sharedPreferences.getInt("nextTosCheckTime", 0);
                return;
            case 20:
                yg7Var.q(null, null, null);
                return;
            case 21:
                yg7Var.getNotificationCenter().k(243, new Object[0]);
                return;
            case 22:
                yg7Var.getNotificationCenter().k(120, new Object[0]);
                return;
            case 23:
                yg7Var.getNotificationCenter().k(197, new Object[0]);
                return;
            case 24:
                HashSet hashSet = yg7Var.U4;
                if (!hashSet.isEmpty()) {
                    TL_account.getRequirementsToContact getrequirementstocontact = new TL_account.getRequirementsToContact();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        Long l = (Long) it.next();
                        l.getClass();
                        getrequirementstocontact.id.add(yg7Var.q1(yg7Var.X1(l)));
                        arrayList.add(l);
                    }
                    hashSet.clear();
                    if (!getrequirementstocontact.id.isEmpty()) {
                        yg7Var.getConnectionsManager().sendRequest(getrequirementstocontact, new py3(yg7Var, arrayList, (byte) 28));
                        return;
                    }
                    return;
                }
                return;
            case 25:
                zl6 zl6Var = new zl6();
                HashSet hashSet2 = yg7Var.f5;
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    Pair pair2 = (Pair) zl6Var.f(((u2b) pair.first).a);
                    if (pair2 == null) {
                        long j = ((u2b) pair.first).a;
                        pair2 = new Pair(new HashSet(), (AtomicBoolean) pair.second);
                        zl6Var.k(j, pair2);
                    }
                    if (!((AtomicBoolean) pair.second).get()) {
                        ((AtomicBoolean) pair2.second).set(false);
                    }
                    ((HashSet) pair2.first).add(Integer.valueOf(((u2b) pair.first).b));
                }
                hashSet2.clear();
                for (int i = 0; i < zl6Var.m(); i++) {
                    Pair pair3 = (Pair) zl6Var.n(i);
                    long j2 = zl6Var.j(i);
                    boolean z = ((AtomicBoolean) pair3.second).get();
                    TLRPC.TL_reportMessagesDelivery tL_reportMessagesDelivery = new TLRPC.TL_reportMessagesDelivery();
                    tL_reportMessagesDelivery.peer = yg7Var.j1(j2);
                    tL_reportMessagesDelivery.id.addAll((HashSet) pair3.first);
                    tL_reportMessagesDelivery.push = z;
                    yg7Var.getConnectionsManager().sendRequest(tL_reportMessagesDelivery, null);
                }
                return;
            case 26:
                yg7Var.s2 = 0L;
                yg7Var.w2 = null;
                yg7Var.m2 = yg7Var.getConnectionsManager().getCurrentTime() + 3600;
                yg7.e1().edit().putLong("proxy_dialog", yg7Var.s2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", yg7Var.m2).commit();
                return;
            case 27:
                yg7Var.getNotificationCenter().k(2, 4);
                return;
            case 28:
                yg7Var.getNotificationCenter().k(2, 64);
                return;
            default:
                TLRPC.Dialog dialog = yg7Var.q2;
                if (dialog != null) {
                    long j3 = dialog.id;
                    if (j3 < 0) {
                        TLRPC.Chat M0 = yg7Var.M0(Long.valueOf(-j3));
                        if (ne2.r0(M0) || M0.restricted) {
                            yg7Var.p4(yg7Var.q2);
                        }
                    } else {
                        yg7Var.p4(dialog);
                    }
                    yg7Var.q2 = null;
                    yg7Var.g5(null);
                    yg7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
        }
    }
}
