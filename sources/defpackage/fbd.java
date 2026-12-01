package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class fbd extends bbd {
    public final TaskCompletionSource h;
    public final bbd n;
    public final q9d r;

    public fbd(q9d q9dVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, bbd bbdVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = bbdVar;
        this.r = q9dVar;
    }

    @Override
    public final void b() {
        synchronized (this.r.f) {
            q9d q9dVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            q9dVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new whb(q9dVar, taskCompletionSource, false, (byte) 8));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            q9d.b(this.r, this.n);
        }
    }
}
