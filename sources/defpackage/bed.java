package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class bed extends ldd {
    public final TaskCompletionSource b;
    public final byte c;
    public final Object d;

    public bed(wb6 wb6Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = wb6Var;
    }

    @Override
    public final void a(Status status) {
        this.b.trySetException(new no(status));
    }

    @Override
    public final void b(RuntimeException runtimeException) {
        this.b.trySetException(runtimeException);
    }

    @Override
    public final void c(qib qibVar, boolean z) {
        byte b = this.c;
    }

    @Override
    public final void d(ddd dddVar) {
        try {
            k(dddVar);
        } catch (DeadObjectException e) {
            a(ged.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(ged.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override
    public final bb4[] f(ddd dddVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((pdd) obj).a.b;
            default:
                pdd pddVar = (pdd) dddVar.f.get((wb6) obj);
                if (pddVar == null) {
                    return null;
                }
                return pddVar.a.b;
        }
    }

    @Override
    public final boolean g(ddd dddVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((pdd) obj).a.c;
            default:
                pdd pddVar = (pdd) dddVar.f.get((wb6) obj);
                if (pddVar != null && pddVar.a.c) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int h(ddd dddVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((pdd) obj).a.d;
            default:
                pdd pddVar = (pdd) dddVar.f.get((wb6) obj);
                if (pddVar != null) {
                    return pddVar.a.d;
                }
                return -1;
        }
    }

    public final void k(ddd dddVar) {
        switch (this.c) {
            case 0:
                pdd pddVar = (pdd) this.d;
                qdd qddVar = pddVar.a;
                qddVar.e.a.accept(dddVar.b, this.b);
                wb6 wb6Var = qddVar.a.b;
                if (wb6Var != null) {
                    dddVar.f.put(wb6Var, pddVar);
                    return;
                }
                return;
            default:
                pdd pddVar2 = (pdd) dddVar.f.remove((wb6) this.d);
                if (pddVar2 != null) {
                    ((qe9) pddVar2.b.c).b.accept(dddVar.b, this.b);
                    pddVar2.a.a.b = null;
                    return;
                }
                this.b.trySetResult(Boolean.FALSE);
                return;
        }
    }

    public bed(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    public bed(pdd pddVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = pddVar;
    }

    private final void i(qib qibVar, boolean z) {
    }

    private final void j(qib qibVar, boolean z) {
    }
}
