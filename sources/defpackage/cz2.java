package defpackage;

import android.util.Log;
import j$.util.Objects;
import java.io.File;
import java.util.Collections;
import java.util.List;
public final class cz2 {
    public final y63 a;
    public final vy6 b;

    public cz2(y63 y63Var, ce4 ce4Var) {
        this.a = y63Var;
        this.b = new vy6(ce4Var);
    }

    public final String a(String str) {
        String substring;
        vy6 vy6Var = this.b;
        synchronized (vy6Var) {
            if (Objects.equals((String) vy6Var.c, str)) {
                return (String) vy6Var.d;
            }
            bz2 bz2Var = vy6.n;
            File file = new File((File) ((ce4) vy6Var.b).d, str);
            file.mkdirs();
            List e = ce4.e(file.listFiles(bz2Var));
            if (e.isEmpty()) {
                substring = null;
                Log.w("FirebaseCrashlytics", "Unable to read App Quality Sessions session id.", null);
            } else {
                substring = ((File) Collections.min(e, vy6.r)).getName().substring(4);
            }
            return substring;
        }
    }

    public final void b(String str) {
        vy6 vy6Var = this.b;
        synchronized (vy6Var) {
            if (!Objects.equals((String) vy6Var.c, str)) {
                vy6.d0((ce4) vy6Var.b, str, (String) vy6Var.d);
                vy6Var.c = str;
            }
        }
    }
}
