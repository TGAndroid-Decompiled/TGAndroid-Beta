package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class sef extends cef {
    public final TaskCompletionSource b;
    public final byte c;
    public final Object d;

    public sef(yk6 yk6Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = yk6Var;
    }

    @Override
    public final void a(Status status) {
        this.b.trySetException(new aq(status));
    }

    @Override
    public final void b(RuntimeException runtimeException) {
        this.b.trySetException(runtimeException);
    }

    @Override
    public final void c(l8b l8bVar, boolean z) {
        byte b = this.c;
    }

    @Override
    public final void d(udf udfVar) {
        try {
            k(udfVar);
        } catch (DeadObjectException e) {
            a(xef.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(xef.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override
    public final ig4[] f(udf udfVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((gef) obj).a.b;
            default:
                gef gefVar = (gef) udfVar.f.get((yk6) obj);
                if (gefVar == null) {
                    return null;
                }
                return gefVar.a.b;
        }
    }

    @Override
    public final boolean g(udf udfVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((gef) obj).a.c;
            default:
                gef gefVar = (gef) udfVar.f.get((yk6) obj);
                if (gefVar != null && gefVar.a.c) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int h(udf udfVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((gef) obj).a.d;
            default:
                gef gefVar = (gef) udfVar.f.get((yk6) obj);
                if (gefVar != null) {
                    return gefVar.a.d;
                }
                return -1;
        }
    }

    public final void k(udf udfVar) {
        switch (this.c) {
            case 0:
                gef gefVar = (gef) this.d;
                hef hefVar = gefVar.a;
                hefVar.e.a.accept(udfVar.b, this.b);
                yk6 yk6Var = hefVar.a.b;
                if (yk6Var != null) {
                    udfVar.f.put(yk6Var, gefVar);
                    return;
                }
                return;
            default:
                gef gefVar2 = (gef) udfVar.f.remove((yk6) this.d);
                if (gefVar2 != null) {
                    ((qq9) gefVar2.b.c).b.accept(udfVar.b, this.b);
                    gefVar2.a.a.b = null;
                    return;
                }
                this.b.trySetResult(Boolean.FALSE);
                return;
        }
    }

    public sef(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    public sef(gef gefVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = gefVar;
    }

    private final void i(l8b l8bVar, boolean z) {
    }

    private final void j(l8b l8bVar, boolean z) {
    }
}
