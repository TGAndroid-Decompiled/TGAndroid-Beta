package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class qgd extends mgd {
    public final TaskCompletionSource h;
    public final mgd n;
    public final bfd r;

    public qgd(bfd bfdVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, mgd mgdVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = mgdVar;
        this.r = bfdVar;
    }

    @Override
    public final void b() {
        synchronized (this.r.f) {
            bfd bfdVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            bfdVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new hza(bfdVar, taskCompletionSource, (byte) 9));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            bfd.b(this.r, this.n);
        }
    }
}
