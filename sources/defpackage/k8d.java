package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class k8d extends g8d {
    public final TaskCompletionSource h;
    public final g8d n;
    public final v6d r;

    public k8d(v6d v6dVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, g8d g8dVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = g8dVar;
        this.r = v6dVar;
    }

    @Override
    public final void b() {
        synchronized (this.r.f) {
            v6d v6dVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            v6dVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new z9b(v6dVar, taskCompletionSource, (byte) 9));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            v6d.b(this.r, this.n);
        }
    }
}
