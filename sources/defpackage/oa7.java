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
public final class oa7 implements Runnable {
    public final byte a;
    public final ye7 b;

    public oa7(ye7 ye7Var, byte b) {
        this.a = b;
        this.b = ye7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ye7 ye7Var = this.b;
        switch (b) {
            case 0:
                op7.f(ye7Var.currentAccount).k(196, new Object[0]);
                return;
            case 1:
                nd6.D0().j(ye7Var.currentAccount);
                return;
            case 2:
                i71 i71Var = ye7Var.x4;
                if (i71Var != null) {
                    i71Var.a(Boolean.TRUE);
                    ye7Var.x4 = null;
                    return;
                }
                return;
            case 3:
                ye7Var.getNotificationCenter().k(184, new Object[0]);
                return;
            case 4:
                i71 i71Var2 = ye7Var.x4;
                if (i71Var2 != null) {
                    i71Var2.a(Boolean.TRUE);
                    ye7Var.x4 = null;
                    return;
                }
                return;
            case 5:
                i71 i71Var3 = ye7Var.x4;
                if (i71Var3 != null) {
                    i71Var3.a(Boolean.FALSE);
                    ye7Var.x4 = null;
                    return;
                }
                return;
            case 6:
                ye7Var.q3();
                return;
            case 7:
                ye7 messagesController = ye7Var.getMessagesController();
                ye7Var.getNotificationCenter().a(messagesController, 139);
                ye7Var.getNotificationCenter().a(messagesController, 140);
                ye7Var.getNotificationCenter().a(messagesController, 141);
                ye7Var.getNotificationCenter().a(messagesController, 143);
                ye7Var.getNotificationCenter().a(messagesController, 144);
                ye7Var.getNotificationCenter().a(messagesController, 21);
                ye7Var.getNotificationCenter().a(messagesController, 49);
                return;
            case 8:
                oa7 oa7Var = ye7Var.z4;
                hm.r(oa7Var);
                long currentTime = ye7Var.I3 - ye7Var.getConnectionsManager().getCurrentTime();
                if (currentTime > 0) {
                    hm.d3(oa7Var, currentTime);
                    return;
                }
                return;
            case 9:
                ye7Var.getNotificationCenter().k(2, 524288);
                ye7Var.x5();
                return;
            case 10:
                ye7Var.getNotificationCenter().k(47, new Object[0]);
                ye7Var.getNotificationCenter().k(2, 2);
                ye7Var.getUserConfig().u(true);
                return;
            case 11:
                a.w();
                ConnectionsManager connectionsManager = ye7Var.getConnectionsManager();
                connectionsManager.setPushConnectionEnabled(connectionsManager.isPushConnectionEnabled());
                return;
            case 12:
                aec userConfig = ye7Var.getUserConfig();
                if ((userConfig.l0 != null || userConfig.k0 != null) && Math.abs(SystemClock.elapsedRealtime() - userConfig.m0) >= 1800000) {
                    userConfig.t();
                    return;
                }
                return;
            case 13:
                if (ye7Var.m4.A0.f) {
                    ConcurrentHashMap concurrentHashMap = r3d.a;
                    hm.c3(new jva((byte) 23));
                    return;
                }
                return;
            case 14:
                ye7Var.b3(true);
                return;
            case 15:
                ye7Var.getNotificationsController().g(0);
                return;
            case 16:
                ye7Var.getNotificationsController().g(1);
                return;
            case 17:
                ye7Var.K(false);
                return;
            case 18:
                ye7Var.getNotificationsController().g(2);
                return;
            case 19:
                SharedPreferences sharedPreferences = ye7Var.X3;
                sharedPreferences.getBoolean("EnableContactJoined", true);
                ye7Var.y2 = sharedPreferences.getInt("nextTosCheckTime", 0);
                return;
            case 20:
                ye7Var.q(null, null, null);
                return;
            case 21:
                ye7Var.getNotificationCenter().k(243, new Object[0]);
                return;
            case 22:
                ye7Var.getNotificationCenter().k(120, new Object[0]);
                return;
            case 23:
                ye7Var.getNotificationCenter().k(197, new Object[0]);
                return;
            case 24:
                HashSet hashSet = ye7Var.V4;
                if (!hashSet.isEmpty()) {
                    TL_account.getRequirementsToContact getrequirementstocontact = new TL_account.getRequirementsToContact();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        Long l = (Long) it.next();
                        l.getClass();
                        getrequirementstocontact.id.add(ye7Var.r1(ye7Var.Y1(l)));
                        arrayList.add(l);
                    }
                    hashSet.clear();
                    if (!getrequirementstocontact.id.isEmpty()) {
                        ye7Var.getConnectionsManager().sendRequest(getrequirementstocontact, new sx3(ye7Var, arrayList, (byte) 28));
                        return;
                    }
                    return;
                }
                return;
            case 25:
                zj6 zj6Var = new zj6();
                HashSet hashSet2 = ye7Var.g5;
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    Pair pair2 = (Pair) zj6Var.f(((xza) pair.first).a);
                    if (pair2 == null) {
                        long j = ((xza) pair.first).a;
                        pair2 = new Pair(new HashSet(), (AtomicBoolean) pair.second);
                        zj6Var.k(j, pair2);
                    }
                    if (!((AtomicBoolean) pair.second).get()) {
                        ((AtomicBoolean) pair2.second).set(false);
                    }
                    ((HashSet) pair2.first).add(Integer.valueOf(((xza) pair.first).b));
                }
                hashSet2.clear();
                for (int i = 0; i < zj6Var.m(); i++) {
                    Pair pair3 = (Pair) zj6Var.n(i);
                    long j2 = zj6Var.j(i);
                    boolean z = ((AtomicBoolean) pair3.second).get();
                    TLRPC.TL_reportMessagesDelivery tL_reportMessagesDelivery = new TLRPC.TL_reportMessagesDelivery();
                    tL_reportMessagesDelivery.peer = ye7Var.k1(j2);
                    tL_reportMessagesDelivery.id.addAll((HashSet) pair3.first);
                    tL_reportMessagesDelivery.push = z;
                    ye7Var.getConnectionsManager().sendRequest(tL_reportMessagesDelivery, null);
                }
                return;
            case 26:
                ye7Var.s2 = 0L;
                ye7Var.w2 = null;
                ye7Var.m2 = ye7Var.getConnectionsManager().getCurrentTime() + 3600;
                ye7.f1().edit().putLong("proxy_dialog", ye7Var.s2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", ye7Var.m2).commit();
                return;
            case 27:
                ye7Var.getNotificationCenter().k(2, 4);
                return;
            case 28:
                ye7Var.getNotificationCenter().k(2, 64);
                return;
            default:
                TLRPC.Dialog dialog = ye7Var.q2;
                if (dialog != null) {
                    long j3 = dialog.id;
                    if (j3 < 0) {
                        TLRPC.Chat N0 = ye7Var.N0(Long.valueOf(-j3));
                        if (de2.r0(N0) || N0.restricted) {
                            ye7Var.r4(ye7Var.q2);
                        }
                    } else {
                        ye7Var.r4(dialog);
                    }
                    ye7Var.q2 = null;
                    ye7Var.i5(null);
                    ye7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
        }
    }
}
