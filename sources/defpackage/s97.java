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
public final class s97 implements Runnable {
    public final byte a;
    public final ce7 b;

    public s97(ce7 ce7Var, byte b) {
        this.a = b;
        this.b = ce7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ce7 ce7Var = this.b;
        switch (b) {
            case 0:
                ep7.f(ce7Var.currentAccount).k(197, new Object[0]);
                return;
            case 1:
                sc6.D0().j(ce7Var.currentAccount);
                return;
            case 2:
                j61 j61Var = ce7Var.w4;
                if (j61Var != null) {
                    j61Var.a(Boolean.TRUE);
                    ce7Var.w4 = null;
                    return;
                }
                return;
            case 3:
                ce7Var.getNotificationCenter().k(185, new Object[0]);
                return;
            case 4:
                j61 j61Var2 = ce7Var.w4;
                if (j61Var2 != null) {
                    j61Var2.a(Boolean.TRUE);
                    ce7Var.w4 = null;
                    return;
                }
                return;
            case 5:
                j61 j61Var3 = ce7Var.w4;
                if (j61Var3 != null) {
                    j61Var3.a(Boolean.FALSE);
                    ce7Var.w4 = null;
                    return;
                }
                return;
            case 6:
                ce7Var.p3();
                return;
            case 7:
                ce7 messagesController = ce7Var.getMessagesController();
                ce7Var.getNotificationCenter().a(messagesController, 139);
                ce7Var.getNotificationCenter().a(messagesController, 140);
                ce7Var.getNotificationCenter().a(messagesController, 141);
                ce7Var.getNotificationCenter().a(messagesController, 143);
                ce7Var.getNotificationCenter().a(messagesController, 144);
                ce7Var.getNotificationCenter().a(messagesController, 21);
                ce7Var.getNotificationCenter().a(messagesController, 49);
                return;
            case 8:
                s97 s97Var = ce7Var.y4;
                gl.r(s97Var);
                long currentTime = ce7Var.I3 - ce7Var.getConnectionsManager().getCurrentTime();
                if (currentTime > 0) {
                    gl.e3(s97Var, currentTime);
                    return;
                }
                return;
            case 9:
                ce7Var.getNotificationCenter().k(2, 524288);
                ce7Var.w5();
                return;
            case 10:
                ce7Var.getNotificationCenter().k(47, new Object[0]);
                ce7Var.getNotificationCenter().k(2, 2);
                ce7Var.getUserConfig().u(true);
                return;
            case 11:
                a.w();
                ConnectionsManager connectionsManager = ce7Var.getConnectionsManager();
                connectionsManager.setPushConnectionEnabled(connectionsManager.isPushConnectionEnabled());
                return;
            case 12:
                pdc userConfig = ce7Var.getUserConfig();
                if ((userConfig.l0 != null || userConfig.k0 != null) && Math.abs(SystemClock.elapsedRealtime() - userConfig.m0) >= 1800000) {
                    userConfig.t();
                    return;
                }
                return;
            case 13:
                if (ce7Var.l4.A0.f) {
                    ConcurrentHashMap concurrentHashMap = h3d.a;
                    gl.d3(new bva((byte) 23));
                    return;
                }
                return;
            case 14:
                ce7Var.a3(true);
                return;
            case 15:
                ce7Var.getNotificationsController().g(0);
                return;
            case 16:
                ce7Var.getNotificationsController().g(1);
                return;
            case 17:
                ce7Var.K(false);
                return;
            case 18:
                ce7Var.getNotificationsController().g(2);
                return;
            case 19:
                SharedPreferences sharedPreferences = ce7Var.X3;
                sharedPreferences.getBoolean("EnableContactJoined", true);
                ce7Var.y2 = sharedPreferences.getInt("nextTosCheckTime", 0);
                return;
            case 20:
                ce7Var.q(null, null, null);
                return;
            case 21:
                ce7Var.getNotificationCenter().k(244, new Object[0]);
                return;
            case 22:
                ce7Var.getNotificationCenter().k(120, new Object[0]);
                return;
            case 23:
                ce7Var.getNotificationCenter().k(198, new Object[0]);
                return;
            case 24:
                HashSet hashSet = ce7Var.U4;
                if (!hashSet.isEmpty()) {
                    TL_account.getRequirementsToContact getrequirementstocontact = new TL_account.getRequirementsToContact();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        Long l = (Long) it.next();
                        l.getClass();
                        getrequirementstocontact.id.add(ce7Var.q1(ce7Var.X1(l)));
                        arrayList.add(l);
                    }
                    hashSet.clear();
                    if (!getrequirementstocontact.id.isEmpty()) {
                        ce7Var.getConnectionsManager().sendRequest(getrequirementstocontact, new vw3(ce7Var, arrayList, (byte) 28));
                        return;
                    }
                    return;
                }
                return;
            case 25:
                ej6 ej6Var = new ej6();
                HashSet hashSet2 = ce7Var.f5;
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    Pair pair2 = (Pair) ej6Var.f(((pza) pair.first).a);
                    if (pair2 == null) {
                        long j = ((pza) pair.first).a;
                        pair2 = new Pair(new HashSet(), (AtomicBoolean) pair.second);
                        ej6Var.k(j, pair2);
                    }
                    if (!((AtomicBoolean) pair.second).get()) {
                        ((AtomicBoolean) pair2.second).set(false);
                    }
                    ((HashSet) pair2.first).add(Integer.valueOf(((pza) pair.first).b));
                }
                hashSet2.clear();
                for (int i = 0; i < ej6Var.m(); i++) {
                    Pair pair3 = (Pair) ej6Var.n(i);
                    long j2 = ej6Var.j(i);
                    boolean z = ((AtomicBoolean) pair3.second).get();
                    TLRPC.TL_reportMessagesDelivery tL_reportMessagesDelivery = new TLRPC.TL_reportMessagesDelivery();
                    tL_reportMessagesDelivery.peer = ce7Var.j1(j2);
                    tL_reportMessagesDelivery.id.addAll((HashSet) pair3.first);
                    tL_reportMessagesDelivery.push = z;
                    ce7Var.getConnectionsManager().sendRequest(tL_reportMessagesDelivery, null);
                }
                return;
            case 26:
                ce7Var.s2 = 0L;
                ce7Var.w2 = null;
                ce7Var.m2 = ce7Var.getConnectionsManager().getCurrentTime() + 3600;
                ce7.e1().edit().putLong("proxy_dialog", ce7Var.s2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", ce7Var.m2).commit();
                return;
            case 27:
                ce7Var.getNotificationCenter().k(2, 4);
                return;
            case 28:
                ce7Var.getNotificationCenter().k(2, 64);
                return;
            default:
                TLRPC.Dialog dialog = ce7Var.q2;
                if (dialog != null) {
                    long j3 = dialog.id;
                    if (j3 < 0) {
                        TLRPC.Chat M0 = ce7Var.M0(Long.valueOf(-j3));
                        if (fd2.r0(M0) || M0.restricted) {
                            ce7Var.q4(ce7Var.q2);
                        }
                    } else {
                        ce7Var.q4(dialog);
                    }
                    ce7Var.q2 = null;
                    ce7Var.h5(null);
                    ce7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
        }
    }
}
