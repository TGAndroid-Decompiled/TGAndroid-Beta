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
public final class vb7 implements Runnable {
    public final byte a;
    public final fg7 b;

    public vb7(fg7 fg7Var, byte b) {
        this.a = b;
        this.b = fg7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fg7 fg7Var = this.b;
        switch (b) {
            case 0:
                or7.f(fg7Var.currentAccount).k(196, new Object[0]);
                return;
            case 1:
                ue6.D0().j(fg7Var.currentAccount);
                return;
            case 2:
                u61 u61Var = fg7Var.w4;
                if (u61Var != null) {
                    u61Var.a(Boolean.TRUE);
                    fg7Var.w4 = null;
                    return;
                }
                return;
            case 3:
                fg7Var.getNotificationCenter().k(184, new Object[0]);
                return;
            case 4:
                u61 u61Var2 = fg7Var.w4;
                if (u61Var2 != null) {
                    u61Var2.a(Boolean.TRUE);
                    fg7Var.w4 = null;
                    return;
                }
                return;
            case 5:
                u61 u61Var3 = fg7Var.w4;
                if (u61Var3 != null) {
                    u61Var3.a(Boolean.FALSE);
                    fg7Var.w4 = null;
                    return;
                }
                return;
            case 6:
                fg7Var.p3();
                return;
            case 7:
                fg7 messagesController = fg7Var.getMessagesController();
                fg7Var.getNotificationCenter().a(messagesController, 139);
                fg7Var.getNotificationCenter().a(messagesController, 140);
                fg7Var.getNotificationCenter().a(messagesController, 141);
                fg7Var.getNotificationCenter().a(messagesController, 143);
                fg7Var.getNotificationCenter().a(messagesController, 144);
                fg7Var.getNotificationCenter().a(messagesController, 21);
                fg7Var.getNotificationCenter().a(messagesController, 49);
                return;
            case 8:
                vb7 vb7Var = fg7Var.y4;
                gl.r(vb7Var);
                long currentTime = fg7Var.I3 - fg7Var.getConnectionsManager().getCurrentTime();
                if (currentTime > 0) {
                    gl.e3(vb7Var, currentTime);
                    return;
                }
                return;
            case 9:
                fg7Var.getNotificationCenter().k(2, 524288);
                fg7Var.w5();
                return;
            case 10:
                fg7Var.getNotificationCenter().k(47, new Object[0]);
                fg7Var.getNotificationCenter().k(2, 2);
                fg7Var.getUserConfig().u(true);
                return;
            case 11:
                a.w();
                ConnectionsManager connectionsManager = fg7Var.getConnectionsManager();
                connectionsManager.setPushConnectionEnabled(connectionsManager.isPushConnectionEnabled());
                return;
            case 12:
                dgc userConfig = fg7Var.getUserConfig();
                if ((userConfig.l0 != null || userConfig.k0 != null) && Math.abs(SystemClock.elapsedRealtime() - userConfig.m0) >= 1800000) {
                    userConfig.t();
                    return;
                }
                return;
            case 13:
                if (fg7Var.l4.B0.f) {
                    ConcurrentHashMap concurrentHashMap = e6d.a;
                    gl.d3(new oxa((byte) 24));
                    return;
                }
                return;
            case 14:
                fg7Var.a3(true);
                return;
            case 15:
                fg7Var.getNotificationsController().g(0);
                return;
            case 16:
                fg7Var.getNotificationsController().g(1);
                return;
            case 17:
                fg7Var.K(false);
                return;
            case 18:
                fg7Var.getNotificationsController().g(2);
                return;
            case 19:
                SharedPreferences sharedPreferences = fg7Var.X3;
                sharedPreferences.getBoolean("EnableContactJoined", true);
                fg7Var.y2 = sharedPreferences.getInt("nextTosCheckTime", 0);
                return;
            case 20:
                fg7Var.q(null, null, null);
                return;
            case 21:
                fg7Var.getNotificationCenter().k(243, new Object[0]);
                return;
            case 22:
                fg7Var.getNotificationCenter().k(120, new Object[0]);
                return;
            case 23:
                fg7Var.getNotificationCenter().k(197, new Object[0]);
                return;
            case 24:
                HashSet hashSet = fg7Var.U4;
                if (!hashSet.isEmpty()) {
                    TL_account.getRequirementsToContact getrequirementstocontact = new TL_account.getRequirementsToContact();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        Long l = (Long) it.next();
                        l.getClass();
                        getrequirementstocontact.id.add(fg7Var.q1(fg7Var.X1(l)));
                        arrayList.add(l);
                    }
                    hashSet.clear();
                    if (!getrequirementstocontact.id.isEmpty()) {
                        fg7Var.getConnectionsManager().sendRequest(getrequirementstocontact, new vx3(fg7Var, arrayList, (byte) 28));
                        return;
                    }
                    return;
                }
                return;
            case 25:
                fl6 fl6Var = new fl6();
                HashSet hashSet2 = fg7Var.f5;
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    Pair pair2 = (Pair) fl6Var.f(((c2b) pair.first).a);
                    if (pair2 == null) {
                        long j = ((c2b) pair.first).a;
                        pair2 = new Pair(new HashSet(), (AtomicBoolean) pair.second);
                        fl6Var.k(j, pair2);
                    }
                    if (!((AtomicBoolean) pair.second).get()) {
                        ((AtomicBoolean) pair2.second).set(false);
                    }
                    ((HashSet) pair2.first).add(Integer.valueOf(((c2b) pair.first).b));
                }
                hashSet2.clear();
                for (int i = 0; i < fl6Var.m(); i++) {
                    Pair pair3 = (Pair) fl6Var.n(i);
                    long j2 = fl6Var.j(i);
                    boolean z = ((AtomicBoolean) pair3.second).get();
                    TLRPC.TL_reportMessagesDelivery tL_reportMessagesDelivery = new TLRPC.TL_reportMessagesDelivery();
                    tL_reportMessagesDelivery.peer = fg7Var.j1(j2);
                    tL_reportMessagesDelivery.id.addAll((HashSet) pair3.first);
                    tL_reportMessagesDelivery.push = z;
                    fg7Var.getConnectionsManager().sendRequest(tL_reportMessagesDelivery, null);
                }
                return;
            case 26:
                fg7Var.s2 = 0L;
                fg7Var.w2 = null;
                fg7Var.m2 = fg7Var.getConnectionsManager().getCurrentTime() + 3600;
                fg7.e1().edit().putLong("proxy_dialog", fg7Var.s2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", fg7Var.m2).commit();
                return;
            case 27:
                fg7Var.getNotificationCenter().k(2, 4);
                return;
            case 28:
                fg7Var.getNotificationCenter().k(2, 64);
                return;
            default:
                TLRPC.Dialog dialog = fg7Var.q2;
                if (dialog != null) {
                    long j3 = dialog.id;
                    if (j3 < 0) {
                        TLRPC.Chat M0 = fg7Var.M0(Long.valueOf(-j3));
                        if (ae2.r0(M0) || M0.restricted) {
                            fg7Var.q4(fg7Var.q2);
                        }
                    } else {
                        fg7Var.q4(dialog);
                    }
                    fg7Var.q2 = null;
                    fg7Var.h5(null);
                    fg7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
        }
    }
}
