package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class cdd extends mcd {
    public final TaskCompletionSource b;
    public final byte c;
    public final Object d;

    public cdd(cb6 cb6Var, TaskCompletionSource taskCompletionSource) {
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
    public final void c(qob qobVar, boolean z) {
        byte b = this.c;
    }

    @Override
    public final void d(ecd ecdVar) {
        try {
            k(ecdVar);
        } catch (DeadObjectException e) {
            a(hdd.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(hdd.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override
    public final ga4[] f(ecd ecdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((qcd) obj).a.b;
            default:
                qcd qcdVar = (qcd) ecdVar.f.get((cb6) obj);
                if (qcdVar == null) {
                    return null;
                }
                return qcdVar.a.b;
        }
    }

    @Override
    public final boolean g(ecd ecdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((qcd) obj).a.c;
            default:
                qcd qcdVar = (qcd) ecdVar.f.get((cb6) obj);
                if (qcdVar != null && qcdVar.a.c) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int h(ecd ecdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((qcd) obj).a.d;
            default:
                qcd qcdVar = (qcd) ecdVar.f.get((cb6) obj);
                if (qcdVar != null) {
                    return qcdVar.a.d;
                }
                return -1;
        }
    }

    public final void k(ecd ecdVar) {
        switch (this.c) {
            case 0:
                qcd qcdVar = (qcd) this.d;
                rcd rcdVar = qcdVar.a;
                rcdVar.e.a.accept(ecdVar.b, this.b);
                cb6 cb6Var = rcdVar.a.b;
                if (cb6Var != null) {
                    ecdVar.f.put(cb6Var, qcdVar);
                    return;
                }
                return;
            default:
                qcd qcdVar2 = (qcd) ecdVar.f.remove((cb6) this.d);
                if (qcdVar2 != null) {
                    ((ae9) qcdVar2.b.c).b.accept(ecdVar.b, this.b);
                    qcdVar2.a.a.b = null;
                    return;
                }
                this.b.trySetResult(Boolean.FALSE);
                return;
        }
    }

    public cdd(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    public cdd(qcd qcdVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = qcdVar;
    }

    private final void i(qob qobVar, boolean z) {
    }

    private final void j(qob qobVar, boolean z) {
    }
}
