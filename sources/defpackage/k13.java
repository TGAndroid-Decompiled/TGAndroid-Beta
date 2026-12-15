package defpackage;

import android.util.Log;
import j$.util.Objects;
import java.io.File;
import java.util.Collections;
import java.util.List;
public final class k13 {
    public final k93 a;
    public final s37 b;

    public k13(k93 k93Var, eh4 eh4Var) {
        this.a = k93Var;
        this.b = new s37(eh4Var);
    }

    public final String a(String str) {
        String substring;
        s37 s37Var = this.b;
        synchronized (s37Var) {
            if (Objects.equals((String) s37Var.c, str)) {
                return (String) s37Var.d;
            }
            j13 j13Var = s37.n;
            File file = new File((File) ((eh4) s37Var.b).d, str);
            file.mkdirs();
            List g = eh4.g(file.listFiles(j13Var));
            if (g.isEmpty()) {
                substring = null;
                Log.w("FirebaseCrashlytics", "Unable to read App Quality Sessions session id.", null);
            } else {
                substring = ((File) Collections.min(g, s37.r)).getName().substring(4);
            }
            return substring;
        }
    }

    public final void b(String str) {
        s37 s37Var = this.b;
        synchronized (s37Var) {
            if (!Objects.equals((String) s37Var.c, str)) {
                s37.c0((eh4) s37Var.b, str, (String) s37Var.d);
                s37Var.c = str;
            }
        }
    }
}
