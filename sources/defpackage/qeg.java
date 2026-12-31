package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class qeg extends meg {
    public final TaskCompletionSource h;
    public final meg n;
    public final bdg r;

    public qeg(bdg bdgVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, meg megVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = megVar;
        this.r = bdgVar;
    }

    @Override
    public final void b() {
        synchronized (this.r.f) {
            bdg bdgVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            bdgVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new xc9(bdgVar, taskCompletionSource, (byte) 23));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            bdg.b(this.r, this.n);
        }
    }
}
