package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class gbd extends cbd {
    public final TaskCompletionSource h;
    public final cbd n;
    public final r9d r;

    public gbd(r9d r9dVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, cbd cbdVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = cbdVar;
        this.r = r9dVar;
    }

    @Override
    public final void b() {
        synchronized (this.r.f) {
            r9d r9dVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            r9dVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new xhb(r9dVar, taskCompletionSource, false, (byte) 8));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            r9d.b(this.r, this.n);
        }
    }
}
