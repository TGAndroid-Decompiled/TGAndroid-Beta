package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class bdd extends lcd {
    public final TaskCompletionSource b;
    public final byte c;
    public final Object d;

    public bdd(cb6 cb6Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = cb6Var;
    }

    @Override
    public final void a(Status status) {
        this.b.trySetException(new zn(status));
    }

    @Override
    public final void b(RuntimeException runtimeException) {
        this.b.trySetException(runtimeException);
    }

    @Override
    public final void c(pob pobVar, boolean z) {
        byte b = this.c;
    }

    @Override
    public final void d(dcd dcdVar) {
        try {
            k(dcdVar);
        } catch (DeadObjectException e) {
            a(gdd.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(gdd.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override
    public final ha4[] f(dcd dcdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((pcd) obj).a.b;
            default:
                pcd pcdVar = (pcd) dcdVar.f.get((cb6) obj);
                if (pcdVar == null) {
                    return null;
                }
                return pcdVar.a.b;
        }
    }

    @Override
    public final boolean g(dcd dcdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((pcd) obj).a.c;
            default:
                pcd pcdVar = (pcd) dcdVar.f.get((cb6) obj);
                if (pcdVar != null && pcdVar.a.c) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int h(dcd dcdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((pcd) obj).a.d;
            default:
                pcd pcdVar = (pcd) dcdVar.f.get((cb6) obj);
                if (pcdVar != null) {
                    return pcdVar.a.d;
                }
                return -1;
        }
    }

    public final void k(dcd dcdVar) {
        switch (this.c) {
            case 0:
                pcd pcdVar = (pcd) this.d;
                qcd qcdVar = pcdVar.a;
                qcdVar.e.a.accept(dcdVar.b, this.b);
                cb6 cb6Var = qcdVar.a.b;
                if (cb6Var != null) {
                    dcdVar.f.put(cb6Var, pcdVar);
                    return;
                }
                return;
            default:
                pcd pcdVar2 = (pcd) dcdVar.f.remove((cb6) this.d);
                if (pcdVar2 != null) {
                    ((zd9) pcdVar2.b.c).b.accept(dcdVar.b, this.b);
                    pcdVar2.a.a.b = null;
                    return;
                }
                this.b.trySetResult(Boolean.FALSE);
                return;
        }
    }

    public bdd(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    public bdd(pcd pcdVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = pcdVar;
    }

    private final void i(pob pobVar, boolean z) {
    }

    private final void j(pob pobVar, boolean z) {
    }
}
