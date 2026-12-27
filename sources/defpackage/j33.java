package defpackage;

import android.util.Log;
import j$.util.Objects;
import java.io.File;
import java.util.Collections;
import java.util.List;
public final class j33 {
    public final mb3 a;
    public final ta7 b;

    public j33(mb3 mb3Var, tl4 tl4Var) {
        this.a = mb3Var;
        this.b = new ta7(tl4Var);
    }

    public final String a(String str) {
        String substring;
        ta7 ta7Var = this.b;
        synchronized (ta7Var) {
            if (Objects.equals((String) ta7Var.c, str)) {
                return (String) ta7Var.d;
            }
            i33 i33Var = ta7.n;
            File file = new File((File) ((tl4) ta7Var.b).d, str);
            file.mkdirs();
            List e = tl4.e(file.listFiles(i33Var));
            if (e.isEmpty()) {
                substring = null;
                Log.w("FirebaseCrashlytics", "Unable to read App Quality Sessions session id.", null);
            } else {
                substring = ((File) Collections.min(e, ta7.r)).getName().substring(4);
            }
            return substring;
        }
    }

    public final void b(String str) {
        ta7 ta7Var = this.b;
        synchronized (ta7Var) {
            if (!Objects.equals((String) ta7Var.c, str)) {
                ta7.h0((tl4) ta7Var.b, str, (String) ta7Var.d);
                ta7Var.c = str;
            }
        }
    }
}
