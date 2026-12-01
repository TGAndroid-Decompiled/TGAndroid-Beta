package defpackage;

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
public final class a17 extends Handler {
    public boolean a;
    public boolean b;
    public final c17 c;

    public a17(c17 c17Var, Looper looper) {
        super(looper);
        this.c = c17Var;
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
        c17 c17Var;
        boolean z;
        pr5 pr5Var;
        os osVar;
        int i;
        b07 b07Var;
        boolean z2;
        i7c i7cVar;
        boolean z3;
        int i2;
        nk8 nk8Var;
        cxb cxbVar;
        i7c i7cVar2;
        c17 c17Var2 = this.c;
        w27 w27Var = c17Var2.g;
        boolean z4 = true;
        if (message.what == 1) {
            yk8 yk8Var = c17Var2.s;
            c17Var2.t();
            cxb T0 = c17Var2.t.T0();
            c17Var2.t();
            yk8 c = yk8Var.c(T0, c17Var2.t.R0(), c17Var2.s.k);
            c17Var2.s = c;
            boolean z5 = this.a;
            boolean z6 = this.b;
            yk8 b0 = w27Var.b0(c);
            v07 v07Var = w27Var.b;
            yk8 a0 = w27Var.a0(b0);
            i7c i7cVar3 = a0.F;
            cxb cxbVar2 = a0.j;
            pr5 N = v07Var.N();
            os osVar2 = (os) v07Var.c;
            int i3 = 0;
            while (i3 < N.size()) {
                b07 b07Var2 = (b07) N.get(i3);
                try {
                    if (!v07Var.Y(b07Var2)) {
                        c17Var = c17Var2;
                        z = z5;
                        pr5Var = N;
                        osVar = osVar2;
                        i = i3;
                    } else {
                        v07Var.F0();
                        xt2 xt2Var = (xt2) osVar2.get(b07Var2);
                        xt2Var.getClass();
                        cxb cxbVar3 = xt2Var.h;
                        v07Var.F0();
                        xt2 xt2Var2 = (xt2) osVar2.get(b07Var2);
                        xt2Var2.getClass();
                        i7c i7cVar4 = xt2Var2.i;
                        if (z5 && cxbVar2.equals(cxbVar3)) {
                            z2 = z4;
                        } else {
                            z2 = false;
                        }
                        if (z6 && i7cVar3.equals(i7cVar4)) {
                            i7cVar = i7cVar4;
                            z3 = z4;
                        } else {
                            i7cVar = i7cVar4;
                            z3 = false;
                        }
                        hz0 S = v07Var.S(b07Var2);
                        if (S != null) {
                            i2 = S.d();
                        } else if (!c17Var2.g(b07Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                        v07Var.F0();
                        xt2 xt2Var3 = (xt2) osVar2.get(b07Var2);
                        v07Var.F0();
                        xt2 xt2Var4 = (xt2) osVar2.get(b07Var2);
                        v07Var.F0();
                        xt2 xt2Var5 = (xt2) osVar2.get(b07Var2);
                        if (xt2Var5 != null) {
                            nk8Var = xt2Var5.e;
                        } else {
                            nk8Var = null;
                        }
                        c17Var2.t();
                        nk8 a = lze.a(nk8Var, c17Var2.t.q());
                        pr5Var = N;
                        try {
                            a07 a07Var = b07Var2.e;
                            a07Var.getClass();
                            z = z5;
                            b07Var = b07Var2;
                            boolean z7 = z2;
                            c17Var = c17Var2;
                            osVar = osVar2;
                            int i4 = i2;
                            i = i3;
                            try {
                                a07Var.h(i4, a0, a, z7, z3);
                                if (z7) {
                                    cxbVar = cxbVar3;
                                } else {
                                    cxbVar = cxbVar2;
                                }
                                if (z3) {
                                    i7cVar2 = i7cVar;
                                } else {
                                    i7cVar2 = i7cVar3;
                                }
                                v07Var.F0();
                                xt2 xt2Var6 = (xt2) osVar.get(b07Var);
                                if (xt2Var6 != null) {
                                    xt2Var6.h = cxbVar;
                                    xt2Var6.i = i7cVar2;
                                }
                            } catch (DeadObjectException unused) {
                                w27Var.b.j0(b07Var);
                                i3 = i + 1;
                                z5 = z;
                                osVar2 = osVar;
                                N = pr5Var;
                                c17Var2 = c17Var;
                                z4 = true;
                            } catch (RemoteException e) {
                                e = e;
                                ald.g("MediaSessionImpl", "Exception in " + b07Var, e);
                                i3 = i + 1;
                                z5 = z;
                                osVar2 = osVar;
                                N = pr5Var;
                                c17Var2 = c17Var;
                                z4 = true;
                            }
                        } catch (DeadObjectException unused2) {
                            c17Var = c17Var2;
                            z = z5;
                            osVar = osVar2;
                            i = i3;
                            b07Var = b07Var2;
                            w27Var.b.j0(b07Var);
                            i3 = i + 1;
                            z5 = z;
                            osVar2 = osVar;
                            N = pr5Var;
                            c17Var2 = c17Var;
                            z4 = true;
                        } catch (RemoteException e2) {
                            e = e2;
                            c17Var = c17Var2;
                            z = z5;
                            osVar = osVar2;
                            i = i3;
                            b07Var = b07Var2;
                            ald.g("MediaSessionImpl", "Exception in " + b07Var, e);
                            i3 = i + 1;
                            z5 = z;
                            osVar2 = osVar;
                            N = pr5Var;
                            c17Var2 = c17Var;
                            z4 = true;
                        }
                    }
                } catch (DeadObjectException unused3) {
                    c17Var = c17Var2;
                    z = z5;
                    pr5Var = N;
                } catch (RemoteException e3) {
                    e = e3;
                    c17Var = c17Var2;
                    z = z5;
                    pr5Var = N;
                }
                i3 = i + 1;
                z5 = z;
                osVar2 = osVar;
                N = pr5Var;
                c17Var2 = c17Var;
                z4 = true;
            }
            boolean z8 = z4;
            this.a = z8;
            this.b = z8;
            return;
        }
        s5d.g(message.what, "Invalid message what=");
    }
}
