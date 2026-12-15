package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class iid extends shd {
    public final TaskCompletionSource b;
    public final byte c;
    public final Object d;

    public iid(oe6 oe6Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = oe6Var;
    }

    @Override
    public final void a(Status status) {
        this.b.trySetException(new bp(status));
    }

    @Override
    public final void b(RuntimeException runtimeException) {
        this.b.trySetException(runtimeException);
    }

    @Override
    public final void c(qgc qgcVar, boolean z) {
        byte b = this.c;
    }

    @Override
    public final void d(khd khdVar) {
        try {
            k(khdVar);
        } catch (DeadObjectException e) {
            a(nid.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(nid.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override
    public final xb4[] f(khd khdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((whd) obj).a.b;
            default:
                whd whdVar = (whd) khdVar.f.get((oe6) obj);
                if (whdVar == null) {
                    return null;
                }
                return whdVar.a.b;
        }
    }

    @Override
    public final boolean g(khd khdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((whd) obj).a.c;
            default:
                whd whdVar = (whd) khdVar.f.get((oe6) obj);
                if (whdVar != null && whdVar.a.c) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int h(khd khdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((whd) obj).a.d;
            default:
                whd whdVar = (whd) khdVar.f.get((oe6) obj);
                if (whdVar != null) {
                    return whdVar.a.d;
                }
                return -1;
        }
    }

    public final void k(khd khdVar) {
        switch (this.c) {
            case 0:
                whd whdVar = (whd) this.d;
                xhd xhdVar = whdVar.a;
                xhdVar.e.a.accept(khdVar.b, this.b);
                oe6 oe6Var = xhdVar.a.b;
                if (oe6Var != null) {
                    khdVar.f.put(oe6Var, whdVar);
                    return;
                }
                return;
            default:
                whd whdVar2 = (whd) khdVar.f.remove((oe6) this.d);
                if (whdVar2 != null) {
                    ((fi9) whdVar2.b.c).b.accept(khdVar.b, this.b);
                    whdVar2.a.a.b = null;
                    return;
                }
                this.b.trySetResult(Boolean.FALSE);
                return;
        }
    }

    public iid(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    public iid(whd whdVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = whdVar;
    }

    private final void i(qgc qgcVar, boolean z) {
    }

    private final void j(qgc qgcVar, boolean z) {
    }
}
