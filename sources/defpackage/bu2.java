package defpackage;

import android.content.SharedPreferences;
import java.util.concurrent.CopyOnWriteArrayList;
public abstract class bu2 {
    public final String a;
    public String b;
    public final CopyOnWriteArrayList c = new CopyOnWriteArrayList();

    public bu2(String str) {
        this.a = str;
    }

    public final void a(Runnable runnable) {
        this.c.addIfAbsent(runnable);
    }

    public abstract boolean b(SharedPreferences.Editor editor, pcc pccVar);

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
