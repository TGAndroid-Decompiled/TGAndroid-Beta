package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
public abstract class u2f {
    public static void a(String str, boolean z) {
        if (z) {
            return;
        }
        nf6.i(str);
    }

    public static void b(boolean z) {
        if (z) {
            return;
        }
        yf8.d();
    }

    public static void c(boolean z, String str, Object... objArr) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException(String.format(str, objArr));
    }

    public static void d(Handler handler) {
        String str;
        Looper myLooper = Looper.myLooper();
        if (myLooper != handler.getLooper()) {
            if (myLooper != null) {
                str = myLooper.getThread().getName();
            } else {
                str = "null current looper";
            }
            String name = handler.getLooper().getThread().getName();
            int length = String.valueOf(name).length();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + length + 35 + 1);
            my6.u(sb, "Must be called on ", name, " thread, but got ", str);
            qkc.g(sb, ".");
        }
    }

    public static void e(String str) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return;
        }
        jnb.g(str);
    }

    public static void f(String str) {
        if (!TextUtils.isEmpty(str)) {
            return;
        }
        nf6.i("Given String is empty or null");
    }

    public static void g(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            return;
        }
        nf6.i(str2);
    }

    public static void h(Object obj) {
        if (obj != null) {
            return;
        }
        g7d.j("null reference");
    }

    public static void i(Object obj, String str) {
        if (obj != null) {
            return;
        }
        g7d.j(str);
    }

    public static void j(String str, boolean z) {
        if (z) {
            return;
        }
        jnb.g(str);
    }

    public static void k(boolean z) {
        if (z) {
            return;
        }
        jnb.c();
    }
}
