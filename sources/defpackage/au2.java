package defpackage;

import android.content.SharedPreferences;
import java.util.concurrent.CopyOnWriteArrayList;
public abstract class au2 {
    public final String a;
    public String b;
    public final CopyOnWriteArrayList c = new CopyOnWriteArrayList();

    public au2(String str) {
        this.a = str;
    }

    public final void a(Runnable runnable) {
        this.c.addIfAbsent(runnable);
    }

    public abstract boolean b(SharedPreferences.Editor editor, y9c y9cVar);

    public abstract boolean c(SharedPreferences.Editor editor);

    public abstract void d(SharedPreferences sharedPreferences);

    public final String e() {
        String str = this.b;
        if (str != null) {
            return str;
        }
        return this.a;
    }
}
