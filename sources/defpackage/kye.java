package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.TaskExecutors;
import org.telegram.messenger.a;
public abstract class kye {
    public static void a(String str, b36 b36Var, a36 a36Var) {
        b(str, b36Var, a36Var, false);
    }

    public static void b(String str, b36 b36Var, a36 a36Var, boolean z) {
        if (z) {
            try {
                Context context = a.b;
                synchronized (pk7.b) {
                    try {
                        pk7.d(context, TaskExecutors.MAIN_THREAD);
                    } finally {
                    }
                }
            } catch (IllegalStateException e) {
                if (!z) {
                    b(str, b36Var, a36Var, true);
                    return;
                }
                a36Var.l(e);
                ve4.g(e, false);
                return;
            } catch (Exception e2) {
                a36Var.l(e2);
                ve4.g(e2, true);
                return;
            } catch (Throwable th) {
                a36Var.l(null);
                ve4.g(th, false);
                return;
            }
        }
        lye.a().c(str).addOnSuccessListener(new o35(b36Var, (byte) 20)).addOnFailureListener(new o35(a36Var, (byte) 21));
    }
}
