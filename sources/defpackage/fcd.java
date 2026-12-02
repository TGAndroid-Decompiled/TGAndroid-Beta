package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class fcd extends bcd {
    public final TaskCompletionSource h;
    public final bcd n;
    public final qad r;

    public fcd(qad qadVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, bcd bcdVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = bcdVar;
        this.r = qadVar;
    }

    @Override
    public final void b() {
        synchronized (this.r.f) {
            qad qadVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            qadVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new jpb(qadVar, taskCompletionSource, false, (byte) 6));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            qad.b(this.r, this.n);
        }
    }
}
