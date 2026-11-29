package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class s8d implements Runnable {
    private final TaskCompletionSource a;

    public s8d() {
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

    public s8d(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }
}
