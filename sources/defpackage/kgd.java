package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public abstract class kgd implements Runnable {
    private final TaskCompletionSource a;

    public kgd() {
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

    public kgd(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }
}
