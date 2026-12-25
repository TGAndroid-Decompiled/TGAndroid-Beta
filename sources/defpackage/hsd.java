package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class hsd extends dsd {
    public final TaskCompletionSource h;
    public final dsd n;
    public final sqd r;

    public hsd(sqd sqdVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, dsd dsdVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = dsdVar;
        this.r = sqdVar;
    }

    @Override
    public final void b() {
        synchronized (this.r.f) {
            sqd sqdVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            sqdVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new f5b(sqdVar, taskCompletionSource, (byte) 10));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            sqd.b(this.r, this.n);
        }
    }
}
