package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class mgd extends igd {
    public final TaskCompletionSource h;
    public final igd n;
    public final xed r;

    public mgd(xed xedVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, igd igdVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = igdVar;
        this.r = xedVar;
    }

    @Override
    public final void b() {
        synchronized (this.r.f) {
            xed xedVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            xedVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new eza(xedVar, taskCompletionSource, (byte) 9));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            xed.b(this.r, this.n);
        }
    }
}
