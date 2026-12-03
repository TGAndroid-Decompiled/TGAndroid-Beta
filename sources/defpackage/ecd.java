package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class ecd extends acd {
    public final TaskCompletionSource h;
    public final acd n;
    public final pad r;

    public ecd(pad padVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, acd acdVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = acdVar;
        this.r = padVar;
    }

    @Override
    public final void b() {
        synchronized (this.r.f) {
            pad padVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            padVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new ipb(padVar, taskCompletionSource, false, (byte) 6));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            pad.b(this.r, this.n);
        }
    }
}
