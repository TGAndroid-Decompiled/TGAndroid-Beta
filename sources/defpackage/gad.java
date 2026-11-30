package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class gad extends q9d {
    public final TaskCompletionSource b;
    public final byte c;
    public final Object d;

    public gad(b96 b96Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = b96Var;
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
    public final void c(qkc qkcVar, boolean z) {
        byte b = this.c;
    }

    @Override
    public final void d(i9d i9dVar) {
        try {
            k(i9dVar);
        } catch (DeadObjectException e) {
            a(lad.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(lad.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override
    public final j94[] f(i9d i9dVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((u9d) obj).a.b;
            default:
                u9d u9dVar = (u9d) i9dVar.f.get((b96) obj);
                if (u9dVar == null) {
                    return null;
                }
                return u9dVar.a.b;
        }
    }

    @Override
    public final boolean g(i9d i9dVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((u9d) obj).a.c;
            default:
                u9d u9dVar = (u9d) i9dVar.f.get((b96) obj);
                if (u9dVar != null && u9dVar.a.c) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int h(i9d i9dVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((u9d) obj).a.d;
            default:
                u9d u9dVar = (u9d) i9dVar.f.get((b96) obj);
                if (u9dVar != null) {
                    return u9dVar.a.d;
                }
                return -1;
        }
    }

    public final void k(i9d i9dVar) {
        switch (this.c) {
            case 0:
                u9d u9dVar = (u9d) this.d;
                v9d v9dVar = u9dVar.a;
                v9dVar.e.a.accept(i9dVar.b, this.b);
                b96 b96Var = v9dVar.a.b;
                if (b96Var != null) {
                    i9dVar.f.put(b96Var, u9dVar);
                    return;
                }
                return;
            default:
                u9d u9dVar2 = (u9d) i9dVar.f.remove((b96) this.d);
                if (u9dVar2 != null) {
                    ((ob9) u9dVar2.b.c).b.accept(i9dVar.b, this.b);
                    u9dVar2.a.a.b = null;
                    return;
                }
                this.b.trySetResult(Boolean.FALSE);
                return;
        }
    }

    public gad(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    public gad(u9d u9dVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = u9dVar;
    }

    private final void i(qkc qkcVar, boolean z) {
    }

    private final void j(qkc qkcVar, boolean z) {
    }
}
