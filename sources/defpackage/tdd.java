package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class tdd extends pdd {
    public final TaskCompletionSource h;
    public final pdd n;
    public final ecd r;

    public tdd(ecd ecdVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, pdd pddVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = pddVar;
        this.r = ecdVar;
    }

    @Override
    public final void b() {
        synchronized (this.r.f) {
            ecd ecdVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            ecdVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new wqb(ecdVar, taskCompletionSource, false, (byte) 6));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            ecd.b(this.r, this.n);
        }
    }
}
