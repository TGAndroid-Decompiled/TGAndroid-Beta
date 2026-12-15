package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class mid extends whd {
    public final TaskCompletionSource b;
    public final byte c;
    public final Object d;

    public mid(re6 re6Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = re6Var;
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
    public final void c(ugc ugcVar, boolean z) {
        byte b = this.c;
    }

    @Override
    public final void d(ohd ohdVar) {
        try {
            k(ohdVar);
        } catch (DeadObjectException e) {
            a(rid.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(rid.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override
    public final yb4[] f(ohd ohdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((aid) obj).a.b;
            default:
                aid aidVar = (aid) ohdVar.f.get((re6) obj);
                if (aidVar == null) {
                    return null;
                }
                return aidVar.a.b;
        }
    }

    @Override
    public final boolean g(ohd ohdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((aid) obj).a.c;
            default:
                aid aidVar = (aid) ohdVar.f.get((re6) obj);
                if (aidVar != null && aidVar.a.c) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int h(ohd ohdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((aid) obj).a.d;
            default:
                aid aidVar = (aid) ohdVar.f.get((re6) obj);
                if (aidVar != null) {
                    return aidVar.a.d;
                }
                return -1;
        }
    }

    public final void k(ohd ohdVar) {
        switch (this.c) {
            case 0:
                aid aidVar = (aid) this.d;
                bid bidVar = aidVar.a;
                bidVar.e.a.accept(ohdVar.b, this.b);
                re6 re6Var = bidVar.a.b;
                if (re6Var != null) {
                    ohdVar.f.put(re6Var, aidVar);
                    return;
                }
                return;
            default:
                aid aidVar2 = (aid) ohdVar.f.remove((re6) this.d);
                if (aidVar2 != null) {
                    ((ii9) aidVar2.b.c).b.accept(ohdVar.b, this.b);
                    aidVar2.a.a.b = null;
                    return;
                }
                this.b.trySetResult(Boolean.FALSE);
                return;
        }
    }

    public mid(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    public mid(aid aidVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = aidVar;
    }

    private final void i(ugc ugcVar, boolean z) {
    }

    private final void j(ugc ugcVar, boolean z) {
    }
}
