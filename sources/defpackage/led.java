package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class led extends hed {
    public final TaskCompletionSource h;
    public final hed n;
    public final wcd r;

    public led(wcd wcdVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, hed hedVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = hedVar;
        this.r = wcdVar;
    }

    @Override
    public final void b() {
        synchronized (this.r.f) {
            wcd wcdVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            wcdVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new sxa(wcdVar, taskCompletionSource, (byte) 9));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            wcd.b(this.r, this.n);
        }
    }
}
