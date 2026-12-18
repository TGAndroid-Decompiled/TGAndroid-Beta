package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class crd extends yqd {
    public final TaskCompletionSource h;
    public final yqd n;
    public final npd r;

    public crd(npd npdVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, yqd yqdVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = yqdVar;
        this.r = npdVar;
    }

    @Override
    public final void b() {
        synchronized (this.r.f) {
            npd npdVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            npdVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new hsa(npdVar, taskCompletionSource, (byte) 11));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            npd.b(this.r, this.n);
        }
    }
}
