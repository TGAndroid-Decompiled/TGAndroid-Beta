package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.TaskExecutors;
import org.telegram.messenger.a;
public abstract class e0f {
    public static void a(String str, q36 q36Var, p36 p36Var) {
        b(str, q36Var, p36Var, false);
    }

    public static void b(String str, q36 q36Var, p36 p36Var, boolean z) {
        if (z) {
            try {
                Context context = a.b;
                synchronized (gl7.b) {
                    try {
                        gl7.d(context, TaskExecutors.MAIN_THREAD);
                    } finally {
                    }
                }
            } catch (IllegalStateException e) {
                if (!z) {
                    b(str, q36Var, p36Var, true);
                    return;
                }
                p36Var.n(e);
                if4.g(e, false);
                return;
            } catch (Exception e2) {
                p36Var.n(e2);
                if4.g(e2, true);
                return;
            } catch (Throwable th) {
                p36Var.n(null);
                if4.g(th, false);
                return;
            }
        }
        f0f.a().c(str).addOnSuccessListener(new d45(q36Var, (byte) 20)).addOnFailureListener(new d45(p36Var, (byte) 21));
    }
}
