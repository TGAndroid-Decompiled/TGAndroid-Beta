package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class ogd extends kgd {
    public final TaskCompletionSource h;
    public final kgd n;
    public final zed r;

    public ogd(zed zedVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, kgd kgdVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = kgdVar;
        this.r = zedVar;
    }

    @Override
    public final void b() {
        synchronized (this.r.f) {
            zed zedVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            zedVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new fza(zedVar, taskCompletionSource, (byte) 9));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            zed.b(this.r, this.n);
        }
    }
}
