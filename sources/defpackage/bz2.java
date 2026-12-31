package defpackage;

import android.util.Log;
import j$.util.Objects;
import java.io.File;
import java.util.Collections;
import java.util.List;
public final class bz2 {
    public final b73 a;
    public final f17 b;

    public bz2(b73 b73Var, xf4 xf4Var) {
        this.a = b73Var;
        this.b = new f17(xf4Var);
    }

    public final String a(String str) {
        String substring;
        f17 f17Var = this.b;
        synchronized (f17Var) {
            if (Objects.equals((String) f17Var.c, str)) {
                return (String) f17Var.d;
            }
            az2 az2Var = f17.n;
            File file = new File((File) ((xf4) f17Var.b).d, str);
            file.mkdirs();
            List e = xf4.e(file.listFiles(az2Var));
            if (e.isEmpty()) {
                substring = null;
                Log.w("FirebaseCrashlytics", "Unable to read App Quality Sessions session id.", null);
            } else {
                substring = ((File) Collections.min(e, f17.r)).getName().substring(4);
            }
            return substring;
        }
    }

    public final void b(String str) {
        f17 f17Var = this.b;
        synchronized (f17Var) {
            if (!Objects.equals((String) f17Var.c, str)) {
                f17.e0((xf4) f17Var.b, str, (String) f17Var.d);
                f17Var.c = str;
            }
        }
    }
}
