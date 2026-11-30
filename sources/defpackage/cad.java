package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;
public final class cad extends y9d {
    public final TaskCompletionSource h;
    public final y9d n;
    public final n8d r;

    public cad(n8d n8dVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, y9d y9dVar) {
        super(taskCompletionSource);
        this.h = taskCompletionSource2;
        this.n = y9dVar;
        this.r = n8dVar;
    }

    @Override
    public final void b() {
        synchronized (this.r.f) {
            n8d n8dVar = this.r;
            TaskCompletionSource taskCompletionSource = this.h;
            n8dVar.e.add(taskCompletionSource);
            taskCompletionSource.getTask().addOnCompleteListener(new gbb(n8dVar, taskCompletionSource, (byte) 9));
            if (this.r.l.getAndIncrement() > 0) {
                this.r.b.b("Already connected to the service.", new Object[0]);
            }
            n8d.b(this.r, this.n);
        }
    }
}
