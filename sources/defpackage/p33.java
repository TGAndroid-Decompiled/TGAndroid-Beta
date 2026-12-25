package defpackage;

import android.util.Log;
import j$.util.Objects;
import java.io.File;
import java.util.Collections;
import java.util.List;
public final class p33 {
    public final sb3 a;
    public final ma7 b;

    public p33(sb3 sb3Var, yl4 yl4Var) {
        this.a = sb3Var;
        this.b = new ma7(yl4Var);
    }

    public final String a(String str) {
        String substring;
        ma7 ma7Var = this.b;
        synchronized (ma7Var) {
            if (Objects.equals((String) ma7Var.c, str)) {
                return (String) ma7Var.d;
            }
            o33 o33Var = ma7.n;
            File file = new File((File) ((yl4) ma7Var.b).d, str);
            file.mkdirs();
            List e = yl4.e(file.listFiles(o33Var));
            if (e.isEmpty()) {
                substring = null;
                Log.w("FirebaseCrashlytics", "Unable to read App Quality Sessions session id.", null);
            } else {
                substring = ((File) Collections.min(e, ma7.r)).getName().substring(4);
            }
            return substring;
        }
    }

    public final void b(String str) {
        ma7 ma7Var = this.b;
        synchronized (ma7Var) {
            if (!Objects.equals((String) ma7Var.c, str)) {
                ma7.k0((yl4) ma7Var.b, str, (String) ma7Var.d);
                ma7Var.c = str;
            }
        }
    }
}
