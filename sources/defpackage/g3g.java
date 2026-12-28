package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class g3g extends c3g {
    public final TaskCompletionSource h;
    public final c3g n;
    public final r1g r;

    public g3g(r1g r1gVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, c3g c3gVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = c3gVar;
        this.r = r1gVar;
    }

    @Override
    public final void b() {
        synchronized (this.r.f) {
            r1g r1gVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            r1gVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new ck9(r1gVar, taskCompletionSource, false, (byte) 16));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            r1g.b(this.r, this.n);
        }
    }
}
