package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.TaskExecutors;
import org.telegram.messenger.a;
public abstract class jue {
    public static void a(String str, b16 b16Var, a16 a16Var) {
        b(str, b16Var, a16Var, false);
    }

    public static void b(String str, b16 b16Var, a16 a16Var, boolean z) {
        if (z) {
            try {
                Context context = a.b;
                synchronized (ni7.b) {
                    try {
                        ni7.d(context, TaskExecutors.MAIN_THREAD);
                    } finally {
                    }
                }
            } catch (IllegalStateException e) {
                if (!z) {
                    b(str, b16Var, a16Var, true);
                    return;
                }
                a16Var.n(e);
                fd4.g(e, false);
                return;
            } catch (Exception e2) {
                a16Var.n(e2);
                fd4.g(e2, true);
                return;
            } catch (Throwable th) {
                a16Var.n(null);
                fd4.g(th, false);
                return;
            }
        }
        nue.a().c(str).addOnSuccessListener(new ux4(b16Var, (byte) 23)).addOnFailureListener(new ux4(a16Var, (byte) 24));
    }
}
