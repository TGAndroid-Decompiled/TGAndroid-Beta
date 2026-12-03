package defpackage;

import android.util.Log;
import j$.util.Objects;
import java.io.File;
import java.util.Collections;
import java.util.List;
public final class r03 {
    public final p83 a;
    public final p17 b;

    public r03(p83 p83Var, ag4 ag4Var) {
        this.a = p83Var;
        this.b = new p17(ag4Var);
    }

    public final String a(String str) {
        String substring;
        p17 p17Var = this.b;
        synchronized (p17Var) {
            if (Objects.equals((String) p17Var.c, str)) {
                return (String) p17Var.d;
            }
            q03 q03Var = p17.n;
            File file = new File((File) ((ag4) p17Var.b).d, str);
            file.mkdirs();
            List g = ag4.g(file.listFiles(q03Var));
            if (g.isEmpty()) {
                substring = null;
                Log.w("FirebaseCrashlytics", "Unable to read App Quality Sessions session id.", null);
            } else {
                substring = ((File) Collections.min(g, p17.r)).getName().substring(4);
            }
            return substring;
        }
    }

    public final void b(String str) {
        p17 p17Var = this.b;
        synchronized (p17Var) {
            if (!Objects.equals((String) p17Var.c, str)) {
                p17.g0((ag4) p17Var.b, str, (String) p17Var.d);
                p17Var.c = str;
            }
        }
    }
}
