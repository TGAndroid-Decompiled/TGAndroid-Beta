package defpackage;

import android.content.SharedPreferences;
import android.os.SystemClock;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Locale;
import java.util.regex.Pattern;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public abstract class uge {
    public static final HashMap a = new HashMap();
    public static final HashMap b = new HashMap();
    public static WeakReference c;

    public static void a(int i, String str) {
        String d = d(i, str);
        g().edit().remove(d.concat("_date")).remove(d.concat("_bot")).remove(d.concat("_accepted")).apply();
        Runnable runnable = (Runnable) a.remove(d);
        if (runnable != null) {
            an.r(runnable);
        }
    }

    public static void b(int i, String str, long j) {
        String d = d(i, str);
        HashMap hashMap = b;
        Long l = (Long) hashMap.get(d);
        if (l != null && SystemClock.elapsedRealtime() < l.longValue()) {
            return;
        }
        kq7 w1 = kq7.w1(i);
        TLRPC.User b2 = w1.b2(Long.valueOf(j));
        if (b2 == null) {
            b2 = at7.b0(i).k0(j);
            w1.p4(b2, true, false);
        }
        TLRPC.User user = b2;
        if (user == null) {
            a(i, str);
            return;
        }
        String r = zfe.r(user);
        hashMap.put(d, Long.MAX_VALUE);
        hi hiVar = new hi(d, i, str, r, j);
        Pattern pattern = tge.a;
        ?? tLMethod = new TLMethod();
        tLMethod.username = str;
        tLMethod.peer = kq7.o1(user);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ed5(hiVar, (byte) 1), 1024);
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
        return mfe.h(i).e() + "_" + str.toLowerCase(Locale.ROOT);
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
            an.r(runnable);
        }
        if (i2 >= 48) {
            return;
        }
        a21 a21Var = new a21(d, i, str, r4, i2, (byte) 11);
        Runnable[] runnableArr = {a21Var};
        hashMap.put(d, a21Var);
        an.i3(runnableArr[0], j);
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
            an.r(runnable);
        }
    }
}
