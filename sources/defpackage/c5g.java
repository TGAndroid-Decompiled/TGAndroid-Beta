package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class c5g extends m4g {
    public final TaskCompletionSource b;
    public final byte c;
    public final Object d;

    public c5g(te6 te6Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = te6Var;
    }

    @Override
    public final void a(Status status) {
        this.b.trySetException(new np(status));
    }

    @Override
    public final void b(RuntimeException runtimeException) {
        this.b.trySetException(runtimeException);
    }

    @Override
    public final void c(cj9 cj9Var, boolean z) {
        byte b = this.c;
    }

    @Override
    public final void d(e4g e4gVar) {
        try {
            k(e4gVar);
        } catch (DeadObjectException e) {
            a(h5g.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(h5g.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override
    public final sc4[] f(e4g e4gVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((q4g) obj).a.b;
            default:
                q4g q4gVar = (q4g) e4gVar.f.get((te6) obj);
                if (q4gVar == null) {
                    return null;
                }
                return q4gVar.a.b;
        }
    }

    @Override
    public final boolean g(e4g e4gVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((q4g) obj).a.c;
            default:
                q4g q4gVar = (q4g) e4gVar.f.get((te6) obj);
                if (q4gVar != null && q4gVar.a.c) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int h(e4g e4gVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((q4g) obj).a.d;
            default:
                q4g q4gVar = (q4g) e4gVar.f.get((te6) obj);
                if (q4gVar != null) {
                    return q4gVar.a.d;
                }
                return -1;
        }
    }

    public final void k(e4g e4gVar) {
        switch (this.c) {
            case 0:
                q4g q4gVar = (q4g) this.d;
                r4g r4gVar = q4gVar.a;
                r4gVar.e.a.accept(e4gVar.b, this.b);
                te6 te6Var = r4gVar.a.b;
                if (te6Var != null) {
                    e4gVar.f.put(te6Var, q4gVar);
                    return;
                }
                return;
            default:
                q4g q4gVar2 = (q4g) e4gVar.f.remove((te6) this.d);
                if (q4gVar2 != null) {
                    ((lh9) q4gVar2.b.c).b.accept(e4gVar.b, this.b);
                    q4gVar2.a.a.b = null;
                    return;
                }
                this.b.trySetResult(Boolean.FALSE);
                return;
        }
    }

    public c5g(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    public c5g(q4g q4gVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = q4gVar;
    }

    private final void i(cj9 cj9Var, boolean z) {
    }

    private final void j(cj9 cj9Var, boolean z) {
    }
}
