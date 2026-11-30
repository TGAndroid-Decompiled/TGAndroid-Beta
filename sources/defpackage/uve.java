package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.TaskExecutors;
import org.telegram.messenger.a;
public abstract class uve {
    public static void a(String str, j16 j16Var, i16 i16Var) {
        b(str, j16Var, i16Var, false);
    }

    public static void b(String str, j16 j16Var, i16 i16Var, boolean z) {
        if (z) {
            try {
                Context context = a.b;
                synchronized (ui7.b) {
                    try {
                        ui7.d(context, TaskExecutors.MAIN_THREAD);
                    } finally {
                    }
                }
            } catch (IllegalStateException e) {
                if (!z) {
                    b(str, j16Var, i16Var, true);
                    return;
                }
                i16Var.n(e);
                ed4.g(e, false);
                return;
            } catch (Exception e2) {
                i16Var.n(e2);
                ed4.g(e2, true);
                return;
            } catch (Throwable th) {
                i16Var.n(null);
                ed4.g(th, false);
                return;
            }
        }
        jwe.a().c(str).addOnSuccessListener(new n25(j16Var, (byte) 19)).addOnFailureListener(new n25(i16Var, (byte) 20));
    }
}
