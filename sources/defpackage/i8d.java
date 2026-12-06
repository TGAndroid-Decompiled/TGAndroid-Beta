package defpackage;

import android.util.Log;
import android.view.WindowInsets;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.internal.zzdm;
import com.google.android.recaptcha.internal.zzsw;
import com.google.android.recaptcha.internal.zzsx;
import java.io.IOException;
public final class i8d implements Continuation {
    public static WindowInsets a() {
        return WindowInsets.CONSUMED;
    }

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
        gg4 gg4Var = gg4.e;
        boolean isSuccessful = task.isSuccessful();
        pi0 pi0Var = kdd.b;
        if (isSuccessful) {
            pi0Var.a("Successfully completed the operation", new Object[0]);
            Task forResult = Tasks.forResult(gg4Var.invoke(task.getResult()));
            forResult.getClass();
            return forResult;
        }
        Log.e(pi0Var.b, pi0Var.b("Failed to fetch the Verification Support Info: " + task.getException(), new Object[0]));
        Exception exception = task.getException();
        if (exception != null && (message = exception.getMessage()) != null && vkb.f(0, 2, message, "test_number_token is invalid") >= 0) {
            pi0Var.a("Backend rejected the test number token.", new Object[0]);
            forException = Tasks.forException(new kl4(55507, "Invalid test number ID(s) - might be empty, expired or duplicated."));
        } else {
            if (exception instanceof to) {
                i = ((to) exception).getStatus().a;
            } else {
                i = 55501;
            }
            forException = Tasks.forException(new kl4(i, "Failed to fetch the Verification Support Info"));
        }
        forException.getClass();
        return forException;
    }
}
