package defpackage;

import android.util.Log;
import j$.util.Objects;
import java.io.File;
import java.util.Collections;
import java.util.List;
public final class v03 {
    public final t83 a;
    public final f27 b;

    public v03(t83 t83Var, ng4 ng4Var) {
        this.a = t83Var;
        this.b = new f27(ng4Var);
    }

    public final String a(String str) {
        String substring;
        f27 f27Var = this.b;
        synchronized (f27Var) {
            if (Objects.equals((String) f27Var.c, str)) {
                return (String) f27Var.d;
            }
            u03 u03Var = f27.n;
            File file = new File((File) ((ng4) f27Var.b).d, str);
            file.mkdirs();
            List g = ng4.g(file.listFiles(u03Var));
            if (g.isEmpty()) {
                substring = null;
                Log.w("FirebaseCrashlytics", "Unable to read App Quality Sessions session id.", null);
            } else {
                substring = ((File) Collections.min(g, f27.r)).getName().substring(4);
            }
            return substring;
        }
    }

    public final void b(String str) {
        f27 f27Var = this.b;
        synchronized (f27Var) {
            if (!Objects.equals((String) f27Var.c, str)) {
                f27.d0((ng4) f27Var.b, str, (String) f27Var.d);
                f27Var.c = str;
            }
        }
    }
}
