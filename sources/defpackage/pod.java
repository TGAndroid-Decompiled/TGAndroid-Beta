package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.internal.zzdm;
import com.google.android.recaptcha.internal.zzsw;
import com.google.android.recaptcha.internal.zzsx;
import java.io.IOException;
public final class pod implements Continuation {
    public static void b() {
        throw new UnsupportedOperationException();
    }

    public static void c(int i, int i2) {
        throw new IllegalArgumentException("Length too large: " + i + i2);
    }

    public static void d(int i, int i2, Object obj) {
        StringBuilder sb = new StringBuilder(i);
        sb.append(obj);
        sb.append(i2);
        throw new IllegalArgumentException(sb.toString());
    }

    public static void e(int i, int i2, Throwable th) {
        throw new zzdm(i, i2, th);
    }

    public static void f(int i, Object obj) {
        String obj2 = obj.toString();
        throw new IllegalStateException("Source subfield " + i + ((Object) " is present but null: ") + ((Object) obj2));
    }

    public static void g(int i, String str) {
        throw new IllegalStateException(str + i);
    }

    public static void h(int i, StringBuilder sb) {
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    public static void i(long j) {
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + j);
    }

    public static void j(String str) {
        throw new NullPointerException(str);
    }

    public static void k(Throwable th) {
        throw new RuntimeException(th);
    }

    public static void l() {
        throw new zzsw("Protocol message tag had invalid wire type.");
    }

    public static void m(int i, int i2) {
        throw new ArrayIndexOutOfBoundsException("Failed writing " + ((char) i) + ((Object) " at index ") + i2);
    }

    public static void n(String str) {
        throw new IOException(str);
    }

    public static void o(String str) {
        throw new zzsx(str);
    }

    @Override
    public final Object then(Task task) {
        int i;
        Task forException;
        String message;
        task.getClass();
        rl4 rl4Var = rl4.e;
        boolean isSuccessful = task.isSuccessful();
        hk0 hk0Var = srd.b;
        if (isSuccessful) {
            hk0Var.a("Successfully completed the operation", new Object[0]);
            Task forResult = Tasks.forResult(rl4Var.invoke(task.getResult()));
            forResult.getClass();
            return forResult;
        }
        Log.e(hk0Var.b, hk0Var.b("Failed to fetch the Verification Support Info: " + task.getException(), new Object[0]));
        Exception exception = task.getException();
        if (exception != null && (message = exception.getMessage()) != null && fwb.f(0, 2, message, "test_number_token is invalid") >= 0) {
            hk0Var.a("Backend rejected the test number token.", new Object[0]);
            forException = Tasks.forException(new br4(55507, "Invalid test number ID(s) - might be empty, expired or duplicated."));
        } else {
            if (exception instanceof cq) {
                i = ((cq) exception).getStatus().a;
            } else {
                i = 55501;
            }
            forException = Tasks.forException(new br4(i, "Failed to fetch the Verification Support Info"));
        }
        forException.getClass();
        return forException;
    }
}
