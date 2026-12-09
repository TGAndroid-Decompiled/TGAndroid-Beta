package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class ogd extends yfd {
    public final TaskCompletionSource b;
    public final byte c;
    public final Object d;

    public ogd(rd6 rd6Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = (byte) 1;
        this.d = rd6Var;
    }

    @Override
    public final void a(Status status) {
        this.b.trySetException(new ap(status));
    }

    @Override
    public final void b(RuntimeException runtimeException) {
        this.b.trySetException(runtimeException);
    }

    @Override
    public final void c(vec vecVar, boolean z) {
        byte b = this.c;
    }

    @Override
    public final void d(qfd qfdVar) {
        try {
            k(qfdVar);
        } catch (DeadObjectException e) {
            a(tgd.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(tgd.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override
    public final ib4[] f(qfd qfdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((cgd) obj).a.b;
            default:
                cgd cgdVar = (cgd) qfdVar.f.get((rd6) obj);
                if (cgdVar == null) {
                    return null;
                }
                return cgdVar.a.b;
        }
    }

    @Override
    public final boolean g(qfd qfdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((cgd) obj).a.c;
            default:
                cgd cgdVar = (cgd) qfdVar.f.get((rd6) obj);
                if (cgdVar != null && cgdVar.a.c) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final int h(qfd qfdVar) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((cgd) obj).a.d;
            default:
                cgd cgdVar = (cgd) qfdVar.f.get((rd6) obj);
                if (cgdVar != null) {
                    return cgdVar.a.d;
                }
                return -1;
        }
    }

    public final void k(qfd qfdVar) {
        switch (this.c) {
            case 0:
                cgd cgdVar = (cgd) this.d;
                dgd dgdVar = cgdVar.a;
                dgdVar.e.a.accept(qfdVar.b, this.b);
                rd6 rd6Var = dgdVar.a.b;
                if (rd6Var != null) {
                    qfdVar.f.put(rd6Var, cgdVar);
                    return;
                }
                return;
            default:
                cgd cgdVar2 = (cgd) qfdVar.f.remove((rd6) this.d);
                if (cgdVar2 != null) {
                    ((jh9) cgdVar2.b.c).b.accept(qfdVar.b, this.b);
                    cgdVar2.a.a.b = null;
                    return;
                }
                this.b.trySetResult(Boolean.FALSE);
                return;
        }
    }

    public ogd(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    public ogd(cgd cgdVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = (byte) 0;
        this.d = cgdVar;
    }

    private final void i(vec vecVar, boolean z) {
    }

    private final void j(vec vecVar, boolean z) {
    }
}
