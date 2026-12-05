package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class pfd extends zed {
    public final TaskCompletionSource b;
    public final byte c;
    public final Object d;

    public pfd(hc6 hc6Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = hc6Var;
    }

    @Override
    public final void a(Status status) {
        this.b.trySetException(new oo(status));
    }

    @Override
    public final void b(RuntimeException runtimeException) {
        this.b.trySetException(runtimeException);
    }

    @Override
    public final void c(dkb dkbVar, boolean z) {
        byte b = this.c;
    }

    @Override
    public final void d(red redVar) {
        try {
            k(redVar);
        } catch (DeadObjectException e) {
            a(ufd.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(ufd.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override
    public final ab4[] f(red redVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((dfd) obj).a.b;
            default:
                dfd dfdVar = (dfd) redVar.f.get((hc6) obj);
                if (dfdVar == null) {
                    return null;
                }
                return dfdVar.a.b;
        }
    }

    @Override
    public final boolean g(red redVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((dfd) obj).a.c;
            default:
                dfd dfdVar = (dfd) redVar.f.get((hc6) obj);
                if (dfdVar != null && dfdVar.a.c) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int h(red redVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((dfd) obj).a.d;
            default:
                dfd dfdVar = (dfd) redVar.f.get((hc6) obj);
                if (dfdVar != null) {
                    return dfdVar.a.d;
                }
                return -1;
        }
    }

    public final void k(red redVar) {
        switch (this.c) {
            case 0:
                dfd dfdVar = (dfd) this.d;
                efd efdVar = dfdVar.a;
                efdVar.e.a.accept(redVar.b, this.b);
                hc6 hc6Var = efdVar.a.b;
                if (hc6Var != null) {
                    redVar.f.put(hc6Var, dfdVar);
                    return;
                }
                return;
            default:
                dfd dfdVar2 = (dfd) redVar.f.remove((hc6) this.d);
                if (dfdVar2 != null) {
                    ((vf9) dfdVar2.b.c).b.accept(redVar.b, this.b);
                    dfdVar2.a.a.b = null;
                    return;
                }
                this.b.trySetResult(Boolean.FALSE);
                return;
        }
    }

    public pfd(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    public pfd(dfd dfdVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = dfdVar;
    }

    private final void i(dkb dkbVar, boolean z) {
    }

    private final void j(dkb dkbVar, boolean z) {
    }
}
