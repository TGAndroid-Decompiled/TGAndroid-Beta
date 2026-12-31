package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class ngg extends wfg {
    public final TaskCompletionSource b;
    public final byte c;
    public final Object d;

    public ngg(jb6 jb6Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = jb6Var;
    }

    @Override
    public final void a(Status status) {
        this.b.trySetException(new pp(status));
    }

    @Override
    public final void b(RuntimeException runtimeException) {
        this.b.trySetException(runtimeException);
    }

    @Override
    public final void c(k49 k49Var, boolean z) {
        byte b = this.c;
    }

    @Override
    public final void d(ofg ofgVar) {
        try {
            k(ofgVar);
        } catch (DeadObjectException e) {
            a(sgg.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(sgg.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override
    public final sa4[] f(ofg ofgVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((agg) obj).a.b;
            default:
                agg aggVar = (agg) ofgVar.f.get((jb6) obj);
                if (aggVar == null) {
                    return null;
                }
                return aggVar.a.b;
        }
    }

    @Override
    public final boolean g(ofg ofgVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((agg) obj).a.c;
            default:
                agg aggVar = (agg) ofgVar.f.get((jb6) obj);
                if (aggVar != null && aggVar.a.c) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int h(ofg ofgVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((agg) obj).a.d;
            default:
                agg aggVar = (agg) ofgVar.f.get((jb6) obj);
                if (aggVar != null) {
                    return aggVar.a.d;
                }
                return -1;
        }
    }

    public final void k(ofg ofgVar) {
        switch (this.c) {
            case 0:
                agg aggVar = (agg) this.d;
                bgg bggVar = aggVar.a;
                bggVar.e.a.accept(ofgVar.b, this.b);
                jb6 jb6Var = bggVar.a.b;
                if (jb6Var != null) {
                    ofgVar.f.put(jb6Var, aggVar);
                    return;
                }
                return;
            default:
                agg aggVar2 = (agg) ofgVar.f.remove((jb6) this.d);
                if (aggVar2 != null) {
                    ((td9) aggVar2.b.c).b.accept(ofgVar.b, this.b);
                    aggVar2.a.a.b = null;
                    return;
                }
                this.b.trySetResult(Boolean.FALSE);
                return;
        }
    }

    public ngg(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    public ngg(agg aggVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = aggVar;
    }

    private final void i(k49 k49Var, boolean z) {
    }

    private final void j(k49 k49Var, boolean z) {
    }
}
