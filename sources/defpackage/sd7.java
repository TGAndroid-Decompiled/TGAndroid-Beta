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
public final class sd7 implements Runnable {
    public final byte a;
    public final gj7 b;

    public sd7(gj7 gj7Var, byte b) {
        this.a = b;
        this.b = gj7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                yv7.f(gj7Var.currentAccount).k(198, new Object[0]);
                return;
            case 1:
                ki6.D0().j(gj7Var.currentAccount);
                return;
            case 2:
                gj7Var.h2 = false;
                return;
            case 3:
                a81 a81Var = gj7Var.C4;
                if (a81Var != null) {
                    a81Var.a(Boolean.TRUE);
                    gj7Var.C4 = null;
                    return;
                }
                return;
            case 4:
                gj7Var.getNotificationCenter().k(186, new Object[0]);
                return;
            case 5:
                a81 a81Var2 = gj7Var.C4;
                if (a81Var2 != null) {
                    a81Var2.a(Boolean.TRUE);
                    gj7Var.C4 = null;
                    return;
                }
                return;
            case 6:
                a81 a81Var3 = gj7Var.C4;
                if (a81Var3 != null) {
                    a81Var3.a(Boolean.FALSE);
                    gj7Var.C4 = null;
                    return;
                }
                return;
            case 7:
                a.w();
                ConnectionsManager connectionsManager = gj7Var.getConnectionsManager();
                connectionsManager.setPushConnectionEnabled(connectionsManager.isPushConnectionEnabled());
                return;
            case 8:
                sd7 sd7Var = gj7Var.G4;
                nm.r(sd7Var);
                long currentTime = gj7Var.N3 - gj7Var.getConnectionsManager().getCurrentTime();
                if (currentTime > 0) {
                    nm.i3(sd7Var, currentTime);
                    return;
                }
                return;
            case 9:
                b6f userConfig = gj7Var.getUserConfig();
                if ((userConfig.o0 != null || userConfig.n0 != null) && Math.abs(SystemClock.elapsedRealtime() - userConfig.p0) >= 1800000) {
                    userConfig.t();
                    return;
                }
                return;
            case 10:
                gj7Var.getNotificationCenter().k(2, 524288);
                gj7Var.D5();
                return;
            case 11:
                if (gj7Var.r4.I0.f) {
                    ConcurrentHashMap concurrentHashMap = fyf.a;
                    nm.h3(new u0b((byte) 24));
                    return;
                }
                return;
            case 12:
                gj7Var.e3(true);
                return;
            case 13:
                gj7Var.K(false);
                return;
            case 14:
                SharedPreferences sharedPreferences = gj7Var.c4;
                sharedPreferences.getBoolean("EnableContactJoined", true);
                gj7Var.D2 = sharedPreferences.getInt("nextTosCheckTime", 0);
                return;
            case 15:
                gj7Var.q(null, null, null);
                return;
            case 16:
                gj7Var.getNotificationCenter().k(122, new Object[0]);
                return;
            case 17:
                HashSet hashSet = gj7Var.c5;
                if (!hashSet.isEmpty()) {
                    obe obeVar = new obe();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        Long l = (Long) it.next();
                        l.getClass();
                        obeVar.id.add(gj7Var.u1(gj7Var.b2(l)));
                        arrayList.add(l);
                    }
                    hashSet.clear();
                    if (!obeVar.id.isEmpty()) {
                        gj7Var.getConnectionsManager().sendRequest(obeVar, new i04(gj7Var, arrayList, (byte) 29));
                        return;
                    }
                    return;
                }
                return;
            case 18:
                xo6 xo6Var = new xo6();
                HashSet hashSet2 = gj7Var.n5;
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    Pair pair = (Pair) it2.next();
                    Pair pair2 = (Pair) xo6Var.f(((h5b) pair.first).a);
                    if (pair2 == null) {
                        long j = ((h5b) pair.first).a;
                        pair2 = new Pair(new HashSet(), (AtomicBoolean) pair.second);
                        xo6Var.k(j, pair2);
                    }
                    if (!((AtomicBoolean) pair.second).get()) {
                        ((AtomicBoolean) pair2.second).set(false);
                    }
                    ((HashSet) pair2.first).add(Integer.valueOf(((h5b) pair.first).b));
                }
                hashSet2.clear();
                for (int i = 0; i < xo6Var.m(); i++) {
                    Pair pair3 = (Pair) xo6Var.n(i);
                    long j2 = xo6Var.j(i);
                    boolean z = ((AtomicBoolean) pair3.second).get();
                    ?? tLMethod = new TLMethod();
                    tLMethod.id = new ArrayList<>();
                    tLMethod.peer = gj7Var.n1(j2);
                    tLMethod.id.addAll((HashSet) pair3.first);
                    tLMethod.push = z;
                    gj7Var.getConnectionsManager().sendRequest(tLMethod, null);
                }
                return;
            case 19:
                gj7Var.getNotificationsController().g(0);
                return;
            case 20:
                gj7Var.getNotificationsController().g(1);
                return;
            case 21:
                gj7Var.getNotificationsController().g(2);
                return;
            case 22:
                gj7Var.getNotificationCenter().k(49, new Object[0]);
                gj7Var.getNotificationCenter().k(2, 2);
                gj7Var.getUserConfig().u(true);
                return;
            case 23:
                gj7Var.getNotificationCenter().k(248, new Object[0]);
                return;
            case 24:
                gj7Var.getNotificationCenter().k(199, new Object[0]);
                return;
            case 25:
                gj7Var.getNotificationCenter().k(2, 4);
                return;
            case 26:
                gj7Var.getNotificationCenter().k(2, 64);
                return;
            case 27:
                gj7Var.x2 = 0L;
                gj7Var.B2 = null;
                gj7Var.r2 = gj7Var.getConnectionsManager().getCurrentTime() + 3600;
                gj7.g1().edit().putLong("proxy_dialog", gj7Var.x2).remove("proxyDialogAddress").putInt("nextPromoInfoCheckTime", gj7Var.r2).commit();
                return;
            case 28:
                gj7Var.S = true;
                return;
            default:
                gj7Var.u3();
                return;
        }
    }
}
