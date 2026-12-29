package defpackage;

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
public final class j57 extends Handler {
    public boolean a;
    public boolean b;
    public final l57 c;

    public j57(l57 l57Var, Looper looper) {
        super(looper);
        this.c = l57Var;
        this.a = true;
        this.b = true;
    }

    public final void a(boolean z, boolean z2) {
        boolean z3;
        boolean z4 = false;
        if (this.a && z) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.a = z3;
        if (this.b && z2) {
            z4 = true;
        }
        this.b = z4;
        if (!hasMessages(1)) {
            sendEmptyMessage(1);
        }
    }

    @Override
    public final void handleMessage(Message message) {
        l57 l57Var;
        boolean z;
        fv5 fv5Var;
        bu buVar;
        int i;
        j47 j47Var;
        boolean z2;
        l0f l0fVar;
        boolean z3;
        int i2;
        dq8 dq8Var;
        dqe dqeVar;
        l0f l0fVar2;
        l57 l57Var2 = this.c;
        f77 f77Var = l57Var2.g;
        boolean z4 = true;
        if (message.what == 1) {
            oq8 oq8Var = l57Var2.s;
            l57Var2.t();
            dqe T0 = l57Var2.t.T0();
            l57Var2.t();
            oq8 c = oq8Var.c(T0, l57Var2.t.R0(), l57Var2.s.k);
            l57Var2.s = c;
            boolean z5 = this.a;
            boolean z6 = this.b;
            oq8 b0 = f77Var.b0(c);
            cl2 cl2Var = f77Var.b;
            oq8 a0 = f77Var.a0(b0);
            l0f l0fVar3 = a0.F;
            dqe dqeVar2 = a0.j;
            fv5 t = cl2Var.t();
            bu buVar2 = (bu) cl2Var.c;
            int i3 = 0;
            while (i3 < t.size()) {
                j47 j47Var2 = (j47) t.get(i3);
                try {
                    if (!cl2Var.B(j47Var2)) {
                        l57Var = l57Var2;
                        z = z5;
                        fv5Var = t;
                        buVar = buVar2;
                        i = i3;
                    } else {
                        cl2Var.K();
                        uu2 uu2Var = (uu2) buVar2.get(j47Var2);
                        uu2Var.getClass();
                        dqe dqeVar3 = uu2Var.h;
                        cl2Var.K();
                        uu2 uu2Var2 = (uu2) buVar2.get(j47Var2);
                        uu2Var2.getClass();
                        l0f l0fVar4 = uu2Var2.i;
                        if (z5 && dqeVar2.equals(dqeVar3)) {
                            z2 = z4;
                        } else {
                            z2 = false;
                        }
                        if (z6 && l0fVar3.equals(l0fVar4)) {
                            l0fVar = l0fVar4;
                            z3 = z4;
                        } else {
                            l0fVar = l0fVar4;
                            z3 = false;
                        }
                        l01 x = cl2Var.x(j47Var2);
                        if (x != null) {
                            i2 = x.l();
                        } else if (!l57Var2.g(j47Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                        cl2Var.K();
                        uu2 uu2Var3 = (uu2) buVar2.get(j47Var2);
                        cl2Var.K();
                        uu2 uu2Var4 = (uu2) buVar2.get(j47Var2);
                        cl2Var.K();
                        uu2 uu2Var5 = (uu2) buVar2.get(j47Var2);
                        if (uu2Var5 != null) {
                            dq8Var = uu2Var5.e;
                        } else {
                            dq8Var = null;
                        }
                        l57Var2.t();
                        dq8 a = wvh.a(dq8Var, l57Var2.t.q());
                        fv5Var = t;
                        try {
                            i47 i47Var = j47Var2.e;
                            i47Var.getClass();
                            z = z5;
                            j47Var = j47Var2;
                            boolean z7 = z2;
                            l57Var = l57Var2;
                            buVar = buVar2;
                            int i4 = i2;
                            i = i3;
                            try {
                                i47Var.n(i4, a0, a, z7, z3);
                                if (z7) {
                                    dqeVar = dqeVar3;
                                } else {
                                    dqeVar = dqeVar2;
                                }
                                if (z3) {
                                    l0fVar2 = l0fVar;
                                } else {
                                    l0fVar2 = l0fVar3;
                                }
                                cl2Var.K();
                                uu2 uu2Var6 = (uu2) buVar.get(j47Var);
                                if (uu2Var6 != null) {
                                    uu2Var6.h = dqeVar;
                                    uu2Var6.i = l0fVar2;
                                }
                            } catch (DeadObjectException unused) {
                                f77Var.b.H(j47Var);
                                i3 = i + 1;
                                z5 = z;
                                buVar2 = buVar;
                                t = fv5Var;
                                l57Var2 = l57Var;
                                z4 = true;
                            } catch (RemoteException e) {
                                e = e;
                                tgg.h("MediaSessionImpl", "Exception in " + j47Var, e);
                                i3 = i + 1;
                                z5 = z;
                                buVar2 = buVar;
                                t = fv5Var;
                                l57Var2 = l57Var;
                                z4 = true;
                            }
                        } catch (DeadObjectException unused2) {
                            l57Var = l57Var2;
                            z = z5;
                            buVar = buVar2;
                            i = i3;
                            j47Var = j47Var2;
                            f77Var.b.H(j47Var);
                            i3 = i + 1;
                            z5 = z;
                            buVar2 = buVar;
                            t = fv5Var;
                            l57Var2 = l57Var;
                            z4 = true;
                        } catch (RemoteException e2) {
                            e = e2;
                            l57Var = l57Var2;
                            z = z5;
                            buVar = buVar2;
                            i = i3;
                            j47Var = j47Var2;
                            tgg.h("MediaSessionImpl", "Exception in " + j47Var, e);
                            i3 = i + 1;
                            z5 = z;
                            buVar2 = buVar;
                            t = fv5Var;
                            l57Var2 = l57Var;
                            z4 = true;
                        }
                    }
                } catch (DeadObjectException unused3) {
                    l57Var = l57Var2;
                    z = z5;
                    fv5Var = t;
                } catch (RemoteException e3) {
                    e = e3;
                    l57Var = l57Var2;
                    z = z5;
                    fv5Var = t;
                }
                i3 = i + 1;
                z5 = z;
                buVar2 = buVar;
                t = fv5Var;
                l57Var2 = l57Var;
                z4 = true;
            }
            boolean z8 = z4;
            this.a = z8;
            this.b = z8;
            return;
        }
        i3g.g(message.what, "Invalid message what=");
    }
}
