package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class akd extends wjd {
    public final TaskCompletionSource h;
    public final wjd n;
    public final lid r;

    public akd(lid lidVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, wjd wjdVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = wjdVar;
        this.r = lidVar;
    }

    @Override
    public final void b() {
        synchronized (this.r.f) {
            lid lidVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            lidVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new awb(lidVar, taskCompletionSource, false, (byte) 6));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            lid.b(this.r, this.n);
        }
    }
}
