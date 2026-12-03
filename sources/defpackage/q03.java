package defpackage;

import android.util.Log;
import j$.util.Objects;
import java.io.File;
import java.util.Collections;
import java.util.List;
public final class q03 {
    public final o83 a;
    public final n17 b;

    public q03(o83 o83Var, yf4 yf4Var) {
        this.a = o83Var;
        this.b = new n17(yf4Var);
    }

    public final String a(String str) {
        String substring;
        n17 n17Var = this.b;
        synchronized (n17Var) {
            if (Objects.equals((String) n17Var.c, str)) {
                return (String) n17Var.d;
            }
            p03 p03Var = n17.n;
            File file = new File((File) ((yf4) n17Var.b).d, str);
            file.mkdirs();
            List g = yf4.g(file.listFiles(p03Var));
            if (g.isEmpty()) {
                substring = null;
                Log.w("FirebaseCrashlytics", "Unable to read App Quality Sessions session id.", null);
            } else {
                substring = ((File) Collections.min(g, n17.r)).getName().substring(4);
            }
            return substring;
        }
    }

    public final void b(String str) {
        n17 n17Var = this.b;
        synchronized (n17Var) {
            if (!Objects.equals((String) n17Var.c, str)) {
                n17.g0((yf4) n17Var.b, str, (String) n17Var.d);
                n17Var.c = str;
            }
        }
    }
}
