package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.TaskExecutors;
import org.telegram.messenger.a;
public abstract class a0f {
    public static void a(String str, l36 l36Var, k36 k36Var) {
        b(str, l36Var, k36Var, false);
    }

    public static void b(String str, l36 l36Var, k36 k36Var, boolean z) {
        if (z) {
            try {
                Context context = a.b;
                synchronized (al7.b) {
                    try {
                        al7.d(context, TaskExecutors.MAIN_THREAD);
                    } finally {
                    }
                }
            } catch (IllegalStateException e) {
                if (!z) {
                    b(str, l36Var, k36Var, true);
                    return;
                }
                k36Var.l(e);
                ef4.g(e, false);
                return;
            } catch (Exception e2) {
                k36Var.l(e2);
                ef4.g(e2, true);
                return;
            } catch (Throwable th) {
                k36Var.l(null);
                ef4.g(th, false);
                return;
            }
        }
        b0f.a().c(str).addOnSuccessListener(new x35(l36Var, (byte) 20)).addOnFailureListener(new x35(k36Var, (byte) 21));
    }
}
