package defpackage;

import android.util.Log;
import j$.util.Objects;
import java.io.File;
import java.util.Collections;
import java.util.List;
public final class p23 {
    public final qa3 a;
    public final p97 b;

    public p23(qa3 qa3Var, wk4 wk4Var) {
        this.a = qa3Var;
        this.b = new p97(wk4Var);
    }

    public final String a(String str) {
        String substring;
        p97 p97Var = this.b;
        synchronized (p97Var) {
            if (Objects.equals((String) p97Var.c, str)) {
                return (String) p97Var.d;
            }
            o23 o23Var = p97.n;
            File file = new File((File) ((wk4) p97Var.b).d, str);
            file.mkdirs();
            List g = wk4.g(file.listFiles(o23Var));
            if (g.isEmpty()) {
                substring = null;
                Log.w("FirebaseCrashlytics", "Unable to read App Quality Sessions session id.", null);
            } else {
                substring = ((File) Collections.min(g, p97.r)).getName().substring(4);
            }
            return substring;
        }
    }

    public final void b(String str) {
        p97 p97Var = this.b;
        synchronized (p97Var) {
            if (!Objects.equals((String) p97Var.c, str)) {
                p97.h0((wk4) p97Var.b, str, (String) p97Var.d);
                p97Var.c = str;
            }
        }
    }
}
