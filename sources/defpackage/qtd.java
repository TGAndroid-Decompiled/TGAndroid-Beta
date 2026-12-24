package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class qtd extends mtd {
    public final TaskCompletionSource h;
    public final mtd n;
    public final bsd r;

    public qtd(bsd bsdVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, mtd mtdVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = mtdVar;
        this.r = bsdVar;
    }

    @Override
    public final void b() {
        synchronized (this.r.f) {
            bsd bsdVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            bsdVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new e6b(bsdVar, taskCompletionSource, (byte) 10));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            bsd.b(this.r, this.n);
        }
    }
}
