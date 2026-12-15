package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class dgd extends zfd {
    public final TaskCompletionSource h;
    public final zfd n;
    public final oed r;

    public dgd(oed oedVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, zfd zfdVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = zfdVar;
        this.r = oedVar;
    }

    @Override
    public final void b() {
        synchronized (this.r.f) {
            oed oedVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            oedVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new jgc(oedVar, taskCompletionSource, (byte) 7));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            oed.b(this.r, this.n);
        }
    }
}
