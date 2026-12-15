package defpackage;

import android.util.Log;
import j$.util.Objects;
import java.io.File;
import java.util.Collections;
import java.util.List;
public final class k13 {
    public final k93 a;
    public final v37 b;

    public k13(k93 k93Var, gh4 gh4Var) {
        this.a = k93Var;
        this.b = new v37(gh4Var);
    }

    public final String a(String str) {
        String substring;
        v37 v37Var = this.b;
        synchronized (v37Var) {
            if (Objects.equals((String) v37Var.c, str)) {
                return (String) v37Var.d;
            }
            j13 j13Var = v37.n;
            File file = new File((File) ((gh4) v37Var.b).d, str);
            file.mkdirs();
            List g = gh4.g(file.listFiles(j13Var));
            if (g.isEmpty()) {
                substring = null;
                Log.w("FirebaseCrashlytics", "Unable to read App Quality Sessions session id.", null);
            } else {
                substring = ((File) Collections.min(g, v37.r)).getName().substring(4);
            }
            return substring;
        }
    }

    public final void b(String str) {
        v37 v37Var = this.b;
        synchronized (v37Var) {
            if (!Objects.equals((String) v37Var.c, str)) {
                v37.c0((gh4) v37Var.b, str, (String) v37Var.d);
                v37Var.c = str;
            }
        }
    }
}
