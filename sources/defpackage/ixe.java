package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.TaskExecutors;
import org.telegram.messenger.a;
public abstract class ixe {
    public static void a(String str, g26 g26Var, f26 f26Var) {
        b(str, g26Var, f26Var, false);
    }

    public static void b(String str, g26 g26Var, f26 f26Var, boolean z) {
        if (z) {
            try {
                Context context = a.b;
                synchronized (uj7.b) {
                    try {
                        uj7.d(context, TaskExecutors.MAIN_THREAD);
                    } finally {
                    }
                }
            } catch (IllegalStateException e) {
                if (!z) {
                    b(str, g26Var, f26Var, true);
                    return;
                }
                f26Var.o(e);
                zd4.g(e, false);
                return;
            } catch (Exception e2) {
                f26Var.o(e2);
                zd4.g(e2, true);
                return;
            } catch (Throwable th) {
                f26Var.o(null);
                zd4.g(th, false);
                return;
            }
        }
        jxe.a().c(str).addOnSuccessListener(new t25(g26Var, (byte) 20)).addOnFailureListener(new t25(f26Var, (byte) 21));
    }
}
