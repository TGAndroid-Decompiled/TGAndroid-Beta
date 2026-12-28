package defpackage;

import android.util.Log;
import j$.util.Objects;
import java.io.File;
import java.util.Collections;
import java.util.List;
public final class o03 {
    public final p83 a;
    public final w37 b;

    public o03(p83 p83Var, ai4 ai4Var) {
        this.a = p83Var;
        this.b = new w37(ai4Var);
    }

    public final String a(String str) {
        String substring;
        w37 w37Var = this.b;
        synchronized (w37Var) {
            if (Objects.equals((String) w37Var.c, str)) {
                return (String) w37Var.d;
            }
            n03 n03Var = w37.n;
            File file = new File((File) ((ai4) w37Var.b).d, str);
            file.mkdirs();
            List e = ai4.e(file.listFiles(n03Var));
            if (e.isEmpty()) {
                substring = null;
                Log.w("FirebaseCrashlytics", "Unable to read App Quality Sessions session id.", null);
            } else {
                substring = ((File) Collections.min(e, w37.r)).getName().substring(4);
            }
            return substring;
        }
    }

    public final void b(String str) {
        w37 w37Var = this.b;
        synchronized (w37Var) {
            if (!Objects.equals((String) w37Var.c, str)) {
                w37.X((ai4) w37Var.b, str, (String) w37Var.d);
                w37Var.c = str;
            }
        }
    }
}
