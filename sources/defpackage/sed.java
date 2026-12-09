package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class sed extends oed {
    public final TaskCompletionSource h;
    public final oed n;
    public final ddd r;

    public sed(ddd dddVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, oed oedVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = oedVar;
        this.r = dddVar;
    }

    @Override
    public final void b() {
        synchronized (this.r.f) {
            ddd dddVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            dddVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new yxa(dddVar, taskCompletionSource, (byte) 9));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            ddd.b(this.r, this.n);
        }
    }
}
