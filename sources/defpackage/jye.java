package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.TaskExecutors;
import org.telegram.messenger.a;
public abstract class jye {
    public static void a(String str, c36 c36Var, b36 b36Var) {
        b(str, c36Var, b36Var, false);
    }

    public static void b(String str, c36 c36Var, b36 b36Var, boolean z) {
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
                    b(str, c36Var, b36Var, true);
                    return;
                }
                b36Var.l(e);
                ve4.g(e, false);
                return;
            } catch (Exception e2) {
                b36Var.l(e2);
                ve4.g(e2, true);
                return;
            } catch (Throwable th) {
                b36Var.l(null);
                ve4.g(th, false);
                return;
            }
        }
        kye.a().c(str).addOnSuccessListener(new p35(c36Var, (byte) 20)).addOnFailureListener(new p35(b36Var, (byte) 21));
    }
}
