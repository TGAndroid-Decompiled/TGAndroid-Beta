package defpackage;

import android.util.Log;
import j$.util.Objects;
import java.io.File;
import java.util.Collections;
import java.util.List;
public final class a13 {
    public final y83 a;
    public final j37 b;

    public a13(y83 y83Var, rg4 rg4Var) {
        this.a = y83Var;
        this.b = new j37(rg4Var);
    }

    public final String a(String str) {
        String substring;
        j37 j37Var = this.b;
        synchronized (j37Var) {
            if (Objects.equals((String) j37Var.c, str)) {
                return (String) j37Var.d;
            }
            z03 z03Var = j37.n;
            File file = new File((File) ((rg4) j37Var.b).d, str);
            file.mkdirs();
            List g = rg4.g(file.listFiles(z03Var));
            if (g.isEmpty()) {
                substring = null;
                Log.w("FirebaseCrashlytics", "Unable to read App Quality Sessions session id.", null);
            } else {
                substring = ((File) Collections.min(g, j37.r)).getName().substring(4);
            }
            return substring;
        }
    }

    public final void b(String str) {
        j37 j37Var = this.b;
        synchronized (j37Var) {
            if (!Objects.equals((String) j37Var.c, str)) {
                j37.g0((rg4) j37Var.b, str, (String) j37Var.d);
                j37Var.c = str;
            }
        }
    }
}
