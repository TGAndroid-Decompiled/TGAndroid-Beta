package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.internal.zzdm;
import com.google.android.recaptcha.internal.zzsw;
import com.google.android.recaptcha.internal.zzsx;
import java.io.IOException;
public final class scg implements Continuation {
    public static void a() {
        throw new UnsupportedOperationException();
    }

    public static void b(int i, int i2) {
        throw new IllegalArgumentException("Length too large: " + i + i2);
    }

    public static void c(int i, int i2, Object obj) {
        StringBuilder sb = new StringBuilder(i);
        sb.append(obj);
        sb.append(i2);
        throw new IllegalArgumentException(sb.toString());
    }

    public static void d(int i, int i2, Throwable th) {
        throw new zzdm(i, i2, th);
    }

    public static void e(int i, Object obj) {
        String obj2 = obj.toString();
        throw new IllegalStateException("Source subfield " + i + ((Object) " is present but null: ") + ((Object) obj2));
    }

    public static void f(int i, String str) {
        throw new IllegalStateException(str + i);
    }

    public static void g(int i, StringBuilder sb) {
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    public static void h(long j) {
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + j);
    }

    public static void i(String str) {
        throw new NullPointerException(str);
    }

    public static void j(Throwable th) {
        throw new RuntimeException(th);
    }

    public static void k() {
        throw new zzsw("Protocol message tag had invalid wire type.");
    }

    public static void l(int i, int i2) {
        throw new ArrayIndexOutOfBoundsException("Failed writing " + ((char) i) + ((Object) " at index ") + i2);
    }

    public static void m(String str) {
        throw new IOException(str);
    }

    public static void n(String str) {
        throw new zzsx(str);
    }

    @Override
    public final Object then(Task task) {
        int i;
        Task forException;
        String message;
        task.getClass();
        qf4 qf4Var = qf4.e;
        boolean isSuccessful = task.isSuccessful();
        fj0 fj0Var = beg.b;
        if (isSuccessful) {
            fj0Var.a("Successfully completed the operation", new Object[0]);
            Task forResult = Tasks.forResult(qf4Var.invoke(task.getResult()));
            forResult.getClass();
            return forResult;
        }
        Log.e(fj0Var.b, fj0Var.b("Failed to fetch the Verification Support Info: " + task.getException(), new Object[0]));
        Exception exception = task.getException();
        if (exception != null && (message = exception.getMessage()) != null && zfb.f(0, 2, message, "test_number_token is invalid") >= 0) {
            fj0Var.a("Backend rejected the test number token.", new Object[0]);
            forException = Tasks.forException(new nk4(55507, "Invalid test number ID(s) - might be empty, expired or duplicated."));
        } else {
            if (exception instanceof pp) {
                i = ((pp) exception).getStatus().a;
            } else {
                i = 55501;
            }
            forException = Tasks.forException(new nk4(i, "Failed to fetch the Verification Support Info"));
        }
        forException.getClass();
        return forException;
    }
}
