package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class c3g implements Runnable {
    private final TaskCompletionSource a;

    public c3g() {
        this.a = null;
    }

    public void a(Exception exc) {
        TaskCompletionSource taskCompletionSource = this.a;
        if (taskCompletionSource != null) {
            taskCompletionSource.trySetException(exc);
        }
    }

    public abstract void b();

    public final TaskCompletionSource c() {
        return this.a;
    }

    @Override
    public final void run() {
        try {
            b();
        } catch (Exception e) {
            a(e);
        }
    }

    public c3g(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }
}
