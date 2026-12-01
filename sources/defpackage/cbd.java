package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class cbd extends yad {
    public final TaskCompletionSource h;
    public final yad n;
    public final n9d r;

    public cbd(n9d n9dVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, yad yadVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = yadVar;
        this.r = n9dVar;
    }

    @Override
    public final void b() {
        synchronized (this.r.f) {
            n9d n9dVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            n9dVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new thb(n9dVar, taskCompletionSource, false, (byte) 8));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            n9d.b(this.r, this.n);
        }
    }
}
