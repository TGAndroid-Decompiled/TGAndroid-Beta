package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class kid extends uhd {
    public final TaskCompletionSource b;
    public final byte c;
    public final Object d;

    public kid(pe6 pe6Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = pe6Var;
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
    public final void c(sgc sgcVar, boolean z) {
        byte b = this.c;
    }

    @Override
    public final void d(mhd mhdVar) {
        try {
            k(mhdVar);
        } catch (DeadObjectException e) {
            a(pid.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(pid.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override
    public final yb4[] f(mhd mhdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((yhd) obj).a.b;
            default:
                yhd yhdVar = (yhd) mhdVar.f.get((pe6) obj);
                if (yhdVar == null) {
                    return null;
                }
                return yhdVar.a.b;
        }
    }

    @Override
    public final boolean g(mhd mhdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((yhd) obj).a.c;
            default:
                yhd yhdVar = (yhd) mhdVar.f.get((pe6) obj);
                if (yhdVar != null && yhdVar.a.c) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int h(mhd mhdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((yhd) obj).a.d;
            default:
                yhd yhdVar = (yhd) mhdVar.f.get((pe6) obj);
                if (yhdVar != null) {
                    return yhdVar.a.d;
                }
                return -1;
        }
    }

    public final void k(mhd mhdVar) {
        switch (this.c) {
            case 0:
                yhd yhdVar = (yhd) this.d;
                zhd zhdVar = yhdVar.a;
                zhdVar.e.a.accept(mhdVar.b, this.b);
                pe6 pe6Var = zhdVar.a.b;
                if (pe6Var != null) {
                    mhdVar.f.put(pe6Var, yhdVar);
                    return;
                }
                return;
            default:
                yhd yhdVar2 = (yhd) mhdVar.f.remove((pe6) this.d);
                if (yhdVar2 != null) {
                    ((gi9) yhdVar2.b.c).b.accept(mhdVar.b, this.b);
                    yhdVar2.a.a.b = null;
                    return;
                }
                this.b.trySetResult(Boolean.FALSE);
                return;
        }
    }

    public kid(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    public kid(yhd yhdVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = yhdVar;
    }

    private final void i(sgc sgcVar, boolean z) {
    }

    private final void j(sgc sgcVar, boolean z) {
    }
}
