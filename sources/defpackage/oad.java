package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.internal.zzdm;
import com.google.android.recaptcha.internal.zzsw;
import com.google.android.recaptcha.internal.zzsx;
import java.io.IOException;
public final class oad implements Continuation {
    public static void b() {
        throw new UnsupportedOperationException();
    }

    public static void c(int i, int i2, Throwable th) {
        throw new zzdm(i, i2, th);
    }

    public static void d(int i, String str) {
        throw new IllegalStateException(str + i);
    }

    public static void e(int i, StringBuilder sb) {
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    public static void f(String str) {
        throw new NullPointerException(str);
    }

    public static void g(Throwable th) {
        throw new RuntimeException(th);
    }

    public static void h() {
        throw new zzsw("Protocol message tag had invalid wire type.");
    }

    public static void i(String str) {
        throw new IOException(str);
    }

    public static void j(String str) {
        throw new zzsx(str);
    }

    @Override
    public final Object then(Task task) {
        int i;
        Task forException;
        String message;
        task.getClass();
        xg4 xg4Var = xg4.e;
        boolean isSuccessful = task.isSuccessful();
        vi0 vi0Var = ofd.b;
        if (isSuccessful) {
            vi0Var.a("Successfully completed the operation", new Object[0]);
            Task forResult = Tasks.forResult(xg4Var.invoke(task.getResult()));
            forResult.getClass();
            return forResult;
        }
        Log.e(vi0Var.b, vi0Var.b("Failed to fetch the Verification Support Info: " + task.getException(), new Object[0]));
        Exception exception = task.getException();
        if (exception != null && (message = exception.getMessage()) != null && ymb.f(0, 2, message, "test_number_token is invalid") >= 0) {
            vi0Var.a("Backend rejected the test number token.", new Object[0]);
            forException = Tasks.forException(new cm4(55507, "Invalid test number ID(s) - might be empty, expired or duplicated."));
        } else {
            if (exception instanceof bp) {
                i = ((bp) exception).getStatus().a;
            } else {
                i = 55501;
            }
            forException = Tasks.forException(new cm4(i, "Failed to fetch the Verification Support Info"));
        }
        forException.getClass();
        return forException;
    }
}
