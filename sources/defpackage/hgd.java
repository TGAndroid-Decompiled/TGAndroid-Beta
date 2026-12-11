package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class hgd extends rfd {
    public final TaskCompletionSource b;
    public final byte c;
    public final Object d;

    public hgd(qd6 qd6Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = qd6Var;
    }

    @Override
    public final void a(Status status) {
        this.b.trySetException(new ap(status));
    }

    @Override
    public final void b(RuntimeException runtimeException) {
        this.b.trySetException(runtimeException);
    }

    @Override
    public final void c(qec qecVar, boolean z) {
        byte b = this.c;
    }

    @Override
    public final void d(jfd jfdVar) {
        try {
            k(jfdVar);
        } catch (DeadObjectException e) {
            a(mgd.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(mgd.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override
    public final hb4[] f(jfd jfdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((vfd) obj).a.b;
            default:
                vfd vfdVar = (vfd) jfdVar.f.get((qd6) obj);
                if (vfdVar == null) {
                    return null;
                }
                return vfdVar.a.b;
        }
    }

    @Override
    public final boolean g(jfd jfdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((vfd) obj).a.c;
            default:
                vfd vfdVar = (vfd) jfdVar.f.get((qd6) obj);
                if (vfdVar != null && vfdVar.a.c) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int h(jfd jfdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((vfd) obj).a.d;
            default:
                vfd vfdVar = (vfd) jfdVar.f.get((qd6) obj);
                if (vfdVar != null) {
                    return vfdVar.a.d;
                }
                return -1;
        }
    }

    public final void k(jfd jfdVar) {
        switch (this.c) {
            case 0:
                vfd vfdVar = (vfd) this.d;
                wfd wfdVar = vfdVar.a;
                wfdVar.e.a.accept(jfdVar.b, this.b);
                qd6 qd6Var = wfdVar.a.b;
                if (qd6Var != null) {
                    jfdVar.f.put(qd6Var, vfdVar);
                    return;
                }
                return;
            default:
                vfd vfdVar2 = (vfd) jfdVar.f.remove((qd6) this.d);
                if (vfdVar2 != null) {
                    ((ah9) vfdVar2.b.c).b.accept(jfdVar.b, this.b);
                    vfdVar2.a.a.b = null;
                    return;
                }
                this.b.trySetResult(Boolean.FALSE);
                return;
        }
    }

    public hgd(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    public hgd(vfd vfdVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = vfdVar;
    }

    private final void i(qec qecVar, boolean z) {
    }

    private final void j(qec qecVar, boolean z) {
    }
}
