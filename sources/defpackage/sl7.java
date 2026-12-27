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
import org.telegram.tgnet.TLMethod;
public final class sl7 implements Runnable {
    public final byte a;
    public final kq7 b;

    public sl7(kq7 kq7Var, byte b) {
        this.a = b;
        this.b = kq7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kq7 kq7Var = this.b;
        switch (b) {
            case 0:
                e38.f(kq7Var.currentAccount).k(198, new Object[0]);
                return;
            case 1:
                qo6.D0().j(kq7Var.currentAccount);
                return;
            case 2:
                kq7Var.h2 = false;
                return;
            case 3:
                f91 f91Var = kq7Var.C4;
                if (f91Var != null) {
                    f91Var.a(Boolean.TRUE);
                    kq7Var.C4 = null;
                    return;
                }
                return;
            case 4:
                kq7Var.getNotificationCenter().k(186, new Object[0]);
                return;
            case 5:
                f91 f91Var2 = kq7Var.C4;
                if (f91Var2 != null) {
                    f91Var2.a(Boolean.TRUE);
                    kq7Var.C4 = null;
                    return;
                }
                return;
            case 6:
                f91 f91Var3 = kq7Var.C4;
                if (f91Var3 != null) {
                    f91Var3.a(Boolean.FALSE);
                    kq7Var.C4 = null;
                    return;
                }
                return;
            case 7:
                kq7Var.u3();
                return;
            case 8:
                kq7 messagesController = kq7Var.getMessagesController();
                kq7Var.getNotificationCenter().a(messagesController, 141);
                kq7Var.getNotificationCenter().a(messagesController, 142);
                kq7Var.getNotificationCenter().a(messagesController, 143);
                kq7Var.getNotificationCenter().a(messagesController, 145);
                kq7Var.getNotificationCenter().a(messagesController, 146);
                kq7Var.getNotificationCenter().a(messagesController, 21);
                kq7Var.getNotificationCenter().a(messagesController, 51);
                return;
            case 9:
                sl7 sl7Var = kq7Var.G4;
                an.r(sl7Var);
                long currentTime = kq7Var.N3 - kq7Var.getConnectionsManager().getCurrentTime();
                if (currentTime > 0) {
                    an.i3(sl7Var, currentTime);
                    return;
                }
                return;
            case 10:
                kq7Var.getNotificationCenter().k(2, 524288);
                kq7Var.D5();
                return;
            case 11:
                a.w();
                ConnectionsManager connectionsManager = kq7Var.getConnectionsManager();
                connectionsManager.setPushConnectionEnabled(connectionsManager.isPushConnectionEnabled());
                return;
            case 12:
                mfe userConfig = kq7Var.getUserConfig();
                if ((userConfig.o0 != null || userConfig.n0 != null) && Math.abs(SystemClock.elapsedRealtime() - userConfig.p0) >= 1800000) {
                    userConfig.t();
                    return;
                }
                return;
            case 13:
                if (kq7Var.r4.J0.f) {
                    ConcurrentHashMap concurrentHashMap = v7f.a;
                    an.h3(new wbb((byte) 24));
                    return;
                }
                return;
            case 14:
                kq7Var.q(null, null, null);
                return;
            case 15:
                kq7Var.e3(true);
                return;
            case 16:
                kq7Var.K(false);
                return;
            case 17:
                SharedPreferences sharedPreferences = kq7Var.c4;
                sharedPreferences.getBoolean("EnableContactJoined", true);
                kq7Var.D2 = sharedPreferences.getInt("nextTosCheckTime", 0);
                return;
            case 18:
                kq7Var.getNotificationsController().g(0);
                return;
            case 19:
                kq7Var.getNotificationsController().g(1);
                return;
            case 20:
                kq7Var.getNotificationsController().g(2);
                return;
            case 21:
                kq7Var.getNotificationCenter().k(49, new Object[0]);
                kq7Var.getNotificationCenter().k(2, 2);
                kq7Var.getUserConfig().u(true);
                return;
            case 22:
                kq7Var.getNotificationCenter().k(122, new Object[0]);
                return;
            case 23:
                kq7Var.getNotificationCenter().k(248, new Object[0]);
                return;
            case 24:
                kq7Var.getNotificationCenter().k(199, new Object[0]);
                return;
            case 25:
                HashSet hashSet = kq7Var.c5;
                if (!hashSet.isEmpty()) {
                    sjd sjdVar = new sjd();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        Long l = (Long) it.next();
                        l.getClass();
                        sjdVar.id.add(kq7Var.u1(kq7Var.b2(l)));
                        arrayList.add(l);
                    }
                    hashSet.clear();
                    if (!sjdVar.id.isEmpty()) {
                        kq7Var.getConnectionsManager().sendRequest(sjdVar, new pk7(kq7Var, arrayList, (byte) 0));
                        return;
                    }
                    return;
                }
                return;
            case 26:
                kq7Var.S = true;
                return;
            case 27:
                fv6 fv6Var = new fv6();
                HashSet hashSet2 = kq7Var.n5;
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    Pair pair2 = (Pair) fv6Var.f(((lgb) pair.first).a);
                    if (pair2 == null) {
                        long j = ((lgb) pair.first).a;
                        pair2 = new Pair(new HashSet(), (AtomicBoolean) pair.second);
                        fv6Var.k(j, pair2);
                    }
                    if (!((AtomicBoolean) pair.second).get()) {
                        ((AtomicBoolean) pair2.second).set(false);
                    }
                    ((HashSet) pair2.first).add(Integer.valueOf(((lgb) pair.first).b));
                }
                hashSet2.clear();
                for (int i = 0; i < fv6Var.m(); i++) {
                    Pair pair3 = (Pair) fv6Var.n(i);
                    long j2 = fv6Var.j(i);
                    boolean z = ((AtomicBoolean) pair3.second).get();
                    ?? tLMethod = new TLMethod();
                    tLMethod.id = new ArrayList<>();
                    tLMethod.peer = kq7Var.n1(j2);
                    tLMethod.id.addAll((HashSet) pair3.first);
                    tLMethod.push = z;
                    kq7Var.getConnectionsManager().sendRequest(tLMethod, null);
                }
                return;
            case 28:
                kq7Var.getNotificationCenter().k(2, 4);
                return;
            default:
                kq7Var.x2 = 0L;
                kq7Var.B2 = null;
                kq7Var.r2 = kq7Var.getConnectionsManager().getCurrentTime() + 3600;
                kq7.g1().edit().putLong("proxy_dialog", kq7Var.x2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", kq7Var.r2).commit();
                return;
        }
    }
}
