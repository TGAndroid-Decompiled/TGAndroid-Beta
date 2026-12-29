package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class a7g extends w6g {
    public final TaskCompletionSource h;
    public final w6g n;
    public final l5g r;

    public a7g(l5g l5gVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, w6g w6gVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = w6gVar;
        this.r = l5gVar;
    }

    @Override
    public final void b() {
        synchronized (this.r.f) {
            l5g l5gVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            l5gVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new ul9(l5gVar, taskCompletionSource, false, (byte) 16));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            l5g.b(this.r, this.n);
        }
    }
}
