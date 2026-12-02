package defpackage;

import android.util.Log;
import j$.util.Objects;
import java.io.File;
import java.util.Collections;
import java.util.List;
public final class q03 {
    public final o83 a;
    public final o17 b;

    public q03(o83 o83Var, zf4 zf4Var) {
        this.a = o83Var;
        this.b = new o17(zf4Var);
    }

    public final String a(String str) {
        String substring;
        o17 o17Var = this.b;
        synchronized (o17Var) {
            if (Objects.equals((String) o17Var.c, str)) {
                return (String) o17Var.d;
            }
            p03 p03Var = o17.n;
            File file = new File((File) ((zf4) o17Var.b).d, str);
            file.mkdirs();
            List g = zf4.g(file.listFiles(p03Var));
            if (g.isEmpty()) {
                substring = null;
                Log.w("FirebaseCrashlytics", "Unable to read App Quality Sessions session id.", null);
            } else {
                substring = ((File) Collections.min(g, o17.r)).getName().substring(4);
            }
            return substring;
        }
    }

    public final void b(String str) {
        o17 o17Var = this.b;
        synchronized (o17Var) {
            if (!Objects.equals((String) o17Var.c, str)) {
                o17.g0((zf4) o17Var.b, str, (String) o17Var.d);
                o17Var.c = str;
            }
        }
    }
}
