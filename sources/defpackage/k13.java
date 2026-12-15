package defpackage;

import android.util.Log;
import j$.util.Objects;
import java.io.File;
import java.util.Collections;
import java.util.List;
public final class k13 {
    public final k93 a;
    public final y37 b;

    public k13(k93 k93Var, hh4 hh4Var) {
        this.a = k93Var;
        this.b = new y37(hh4Var);
    }

    public final String a(String str) {
        String substring;
        y37 y37Var = this.b;
        synchronized (y37Var) {
            if (Objects.equals((String) y37Var.c, str)) {
                return (String) y37Var.d;
            }
            j13 j13Var = y37.n;
            File file = new File((File) ((hh4) y37Var.b).d, str);
            file.mkdirs();
            List g = hh4.g(file.listFiles(j13Var));
            if (g.isEmpty()) {
                substring = null;
                Log.w("FirebaseCrashlytics", "Unable to read App Quality Sessions session id.", null);
            } else {
                substring = ((File) Collections.min(g, y37.r)).getName().substring(4);
            }
            return substring;
        }
    }

    public final void b(String str) {
        y37 y37Var = this.b;
        synchronized (y37Var) {
            if (!Objects.equals((String) y37Var.c, str)) {
                y37.c0((hh4) y37Var.b, str, (String) y37Var.d);
                y37Var.c = str;
            }
        }
    }
}
