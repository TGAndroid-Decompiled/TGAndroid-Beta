package defpackage;

import android.util.Log;
import j$.util.Objects;
import java.io.File;
import java.util.Collections;
import java.util.List;
public final class q03 {
    public final o83 a;
    public final z17 b;

    public q03(o83 o83Var, jg4 jg4Var) {
        this.a = o83Var;
        this.b = new z17(jg4Var);
    }

    public final String a(String str) {
        String substring;
        z17 z17Var = this.b;
        synchronized (z17Var) {
            if (Objects.equals((String) z17Var.c, str)) {
                return (String) z17Var.d;
            }
            p03 p03Var = z17.n;
            File file = new File((File) ((jg4) z17Var.b).d, str);
            file.mkdirs();
            List g = jg4.g(file.listFiles(p03Var));
            if (g.isEmpty()) {
                substring = null;
                Log.w("FirebaseCrashlytics", "Unable to read App Quality Sessions session id.", null);
            } else {
                substring = ((File) Collections.min(g, z17.r)).getName().substring(4);
            }
            return substring;
        }
    }

    public final void b(String str) {
        z17 z17Var = this.b;
        synchronized (z17Var) {
            if (!Objects.equals((String) z17Var.c, str)) {
                z17.g0((jg4) z17Var.b, str, (String) z17Var.d);
                z17Var.c = str;
            }
        }
    }
}
