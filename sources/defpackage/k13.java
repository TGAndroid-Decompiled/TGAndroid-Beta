package defpackage;

import android.util.Log;
import j$.util.Objects;
import java.io.File;
import java.util.Collections;
import java.util.List;
public final class k13 {
    public final k93 a;
    public final w37 b;

    public k13(k93 k93Var, hh4 hh4Var) {
        this.a = k93Var;
        this.b = new w37(hh4Var);
    }

    public final String a(String str) {
        String substring;
        w37 w37Var = this.b;
        synchronized (w37Var) {
            if (Objects.equals((String) w37Var.c, str)) {
                return (String) w37Var.d;
            }
            j13 j13Var = w37.n;
            File file = new File((File) ((hh4) w37Var.b).d, str);
            file.mkdirs();
            List g = hh4.g(file.listFiles(j13Var));
            if (g.isEmpty()) {
                substring = null;
                Log.w("FirebaseCrashlytics", "Unable to read App Quality Sessions session id.", null);
            } else {
                substring = ((File) Collections.min(g, w37.r)).getName().substring(4);
            }
            return substring;
        }
    }

    public final void b(String str) {
        w37 w37Var = this.b;
        synchronized (w37Var) {
            if (!Objects.equals((String) w37Var.c, str)) {
                w37.c0((hh4) w37Var.b, str, (String) w37Var.d);
                w37Var.c = str;
            }
        }
    }
}
