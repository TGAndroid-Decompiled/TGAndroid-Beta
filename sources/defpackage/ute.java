package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.TaskExecutors;
import org.telegram.messenger.a;
public abstract class ute {
    public static void a(String str, g06 g06Var, f06 f06Var) {
        b(str, g06Var, f06Var, false);
    }

    public static void b(String str, g06 g06Var, f06 f06Var, boolean z) {
        if (z) {
            try {
                Context context = a.b;
                synchronized (rh7.b) {
                    try {
                        rh7.d(context, TaskExecutors.MAIN_THREAD);
                    } finally {
                    }
                }
            } catch (IllegalStateException e) {
                if (!z) {
                    b(str, g06Var, f06Var, true);
                    return;
                }
                f06Var.l(e);
                yc4.g(e, false);
                return;
            } catch (Exception e2) {
                f06Var.l(e2);
                yc4.g(e2, true);
                return;
            } catch (Throwable th) {
                f06Var.l(null);
                yc4.g(th, false);
                return;
            }
        }
        xte.a().c(str).addOnSuccessListener(new b15(g06Var, (byte) 20)).addOnFailureListener(new b15(f06Var, (byte) 21));
    }
}
