package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class vfd extends ffd {
    public final TaskCompletionSource b;
    public final byte c;
    public final Object d;

    public vfd(mc6 mc6Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = mc6Var;
    }

    @Override
    public final void a(Status status) {
        this.b.trySetException(new to(status));
    }

    @Override
    public final void b(RuntimeException runtimeException) {
        this.b.trySetException(runtimeException);
    }

    @Override
    public final void c(bec becVar, boolean z) {
        byte b = this.c;
    }

    @Override
    public final void d(xed xedVar) {
        try {
            k(xedVar);
        } catch (DeadObjectException e) {
            a(agd.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(agd.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override
    public final eb4[] f(xed xedVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((jfd) obj).a.b;
            default:
                jfd jfdVar = (jfd) xedVar.f.get((mc6) obj);
                if (jfdVar == null) {
                    return null;
                }
                return jfdVar.a.b;
        }
    }

    @Override
    public final boolean g(xed xedVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((jfd) obj).a.c;
            default:
                jfd jfdVar = (jfd) xedVar.f.get((mc6) obj);
                if (jfdVar != null && jfdVar.a.c) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int h(xed xedVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((jfd) obj).a.d;
            default:
                jfd jfdVar = (jfd) xedVar.f.get((mc6) obj);
                if (jfdVar != null) {
                    return jfdVar.a.d;
                }
                return -1;
        }
    }

    public final void k(xed xedVar) {
        switch (this.c) {
            case 0:
                jfd jfdVar = (jfd) this.d;
                kfd kfdVar = jfdVar.a;
                kfdVar.e.a.accept(xedVar.b, this.b);
                mc6 mc6Var = kfdVar.a.b;
                if (mc6Var != null) {
                    xedVar.f.put(mc6Var, jfdVar);
                    return;
                }
                return;
            default:
                jfd jfdVar2 = (jfd) xedVar.f.remove((mc6) this.d);
                if (jfdVar2 != null) {
                    ((fg9) jfdVar2.b.c).b.accept(xedVar.b, this.b);
                    jfdVar2.a.a.b = null;
                    return;
                }
                this.b.trySetResult(Boolean.FALSE);
                return;
        }
    }

    public vfd(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    public vfd(jfd jfdVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = jfdVar;
    }

    private final void i(bec becVar, boolean z) {
    }

    private final void j(bec becVar, boolean z) {
    }
}
