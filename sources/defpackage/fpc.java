package defpackage;

import android.content.SharedPreferences;
import android.os.SystemClock;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Locale;
import java.util.regex.Pattern;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_fragment_assignUsername;
public abstract class fpc {
    public static final HashMap a = new HashMap();
    public static final HashMap b = new HashMap();
    public static WeakReference c;

    public static void a(int i, String str) {
        String d = d(i, str);
        g().edit().remove(d.concat("_date")).remove(d.concat("_bot")).remove(d.concat("_accepted")).apply();
        Runnable runnable = (Runnable) a.remove(d);
        if (runnable != null) {
            bm.r(runnable);
        }
    }

    public static void b(int i, String str, long j) {
        String d = d(i, str);
        HashMap hashMap = b;
        Long l = (Long) hashMap.get(d);
        if (l != null && SystemClock.elapsedRealtime() < l.longValue()) {
            return;
        }
        pk7 u1 = pk7.u1(i);
        TLRPC.User Z1 = u1.Z1(Long.valueOf(j));
        if (Z1 == null) {
            Z1 = en7.a0(i).j0(j);
            u1.l4(Z1, true, false);
        }
        TLRPC.User user = Z1;
        if (user == null) {
            a(i, str);
            return;
        }
        String r = moc.r(user);
        hashMap.put(d, Long.MAX_VALUE);
        hh hhVar = new hh(d, i, str, r, j);
        Pattern pattern = epc.a;
        TLMethod_fragment_assignUsername tLMethod_fragment_assignUsername = new TLMethod_fragment_assignUsername();
        tLMethod_fragment_assignUsername.username = str;
        tLMethod_fragment_assignUsername.peer = pk7.m1(user);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_fragment_assignUsername, new v75(hhVar, (byte) 2), 1024);
    }

    public static boolean c(int i, String str) {
        int i2;
        String d = d(i, str);
        int i3 = g().getInt(d.concat("_date"), 0);
        if (g().getBoolean(d.concat("_accepted"), false)) {
            i2 = 86400;
        } else {
            i2 = 900;
        }
        if (i3 == 0 || ConnectionsManager.getInstance(i).getCurrentTime() - i3 >= i2) {
            return false;
        }
        return true;
    }

    public static String d(int i, String str) {
        return znc.h(i).e() + "_" + str.toLowerCase(Locale.ROOT);
    }

    public static long e(int i, String str) {
        if (!c(i, str)) {
            return 0L;
        }
        return g().getLong(d(i, str).concat("_bot"), 0L);
    }

    public static void f(int i, long j, String str, int i2) {
        String d = d(i, str);
        HashMap hashMap = a;
        Runnable runnable = (Runnable) hashMap.remove(d);
        if (runnable != null) {
            bm.r(runnable);
        }
        if (i2 >= 48) {
            return;
        }
        n01 n01Var = new n01(d, i, str, r4, i2, (byte) 11);
        Runnable[] runnableArr = {n01Var};
        hashMap.put(d, n01Var);
        bm.h3(runnableArr[0], j);
    }

    public static SharedPreferences g() {
        return a.b.getSharedPreferences("username_bot_payments", 0);
    }

    public static void h(int i, String str, long j) {
        String d = d(i, str);
        g().edit().putLong(d.concat("_bot"), j).apply();
        if (j != 0) {
            f(i, 5000L, str, 0);
            return;
        }
        Runnable runnable = (Runnable) a.remove(d);
        if (runnable != null) {
            bm.r(runnable);
        }
    }
}
