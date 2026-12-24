package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.TaskExecutors;
import org.telegram.messenger.a;
public abstract class f6f {
    public static void a(String str, g66 g66Var, f66 f66Var) {
        b(str, g66Var, f66Var, false);
    }

    public static void b(String str, g66 g66Var, f66 f66Var, boolean z) {
        if (z) {
            try {
                Context context = a.b;
                synchronized (eo7.b) {
                    try {
                        eo7.d(context, TaskExecutors.MAIN_THREAD);
                    } finally {
                    }
                }
            } catch (IllegalStateException e) {
                if (!z) {
                    b(str, g66Var, f66Var, true);
                    return;
                }
                f66Var.l(e);
                zf4.g(e, false);
                return;
            } catch (Exception e2) {
                f66Var.l(e2);
                zf4.g(e2, true);
                return;
            } catch (Throwable th) {
                f66Var.l(null);
                zf4.g(th, false);
                return;
            }
        }
        g6f.a().d(str).addOnSuccessListener(new c45(g66Var, (byte) 21)).addOnFailureListener(new c45(f66Var, (byte) 22));
    }
}
