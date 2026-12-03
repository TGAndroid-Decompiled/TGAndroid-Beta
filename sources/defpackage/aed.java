package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class aed extends kdd {
    public final TaskCompletionSource b;
    public final byte c;
    public final Object d;

    public aed(xb6 xb6Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = xb6Var;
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
    public final void c(qib qibVar, boolean z) {
        byte b = this.c;
    }

    @Override
    public final void d(cdd cddVar) {
        try {
            k(cddVar);
        } catch (DeadObjectException e) {
            a(fed.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(fed.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override
    public final bb4[] f(cdd cddVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((odd) obj).a.b;
            default:
                odd oddVar = (odd) cddVar.f.get((xb6) obj);
                if (oddVar == null) {
                    return null;
                }
                return oddVar.a.b;
        }
    }

    @Override
    public final boolean g(cdd cddVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((odd) obj).a.c;
            default:
                odd oddVar = (odd) cddVar.f.get((xb6) obj);
                if (oddVar != null && oddVar.a.c) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int h(cdd cddVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((odd) obj).a.d;
            default:
                odd oddVar = (odd) cddVar.f.get((xb6) obj);
                if (oddVar != null) {
                    return oddVar.a.d;
                }
                return -1;
        }
    }

    public final void k(cdd cddVar) {
        switch (this.c) {
            case 0:
                odd oddVar = (odd) this.d;
                pdd pddVar = oddVar.a;
                pddVar.e.a.accept(cddVar.b, this.b);
                xb6 xb6Var = pddVar.a.b;
                if (xb6Var != null) {
                    cddVar.f.put(xb6Var, oddVar);
                    return;
                }
                return;
            default:
                odd oddVar2 = (odd) cddVar.f.remove((xb6) this.d);
                if (oddVar2 != null) {
                    ((qe9) oddVar2.b.c).b.accept(cddVar.b, this.b);
                    oddVar2.a.a.b = null;
                    return;
                }
                this.b.trySetResult(Boolean.FALSE);
                return;
        }
    }

    public aed(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    public aed(odd oddVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = oddVar;
    }

    private final void i(qib qibVar, boolean z) {
    }

    private final void j(qib qibVar, boolean z) {
    }
}
