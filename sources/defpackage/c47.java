package defpackage;

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
public final class c47 extends Handler {
    public boolean a;
    public boolean b;
    public final e47 c;

    public c47(e47 e47Var, Looper looper) {
        super(looper);
        this.c = e47Var;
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
        e47 e47Var;
        boolean z;
        zu5 zu5Var;
        pt ptVar;
        int i;
        b37 b37Var;
        boolean z2;
        ncc nccVar;
        boolean z3;
        int i2;
        uo8 uo8Var;
        j2c j2cVar;
        ncc nccVar2;
        e47 e47Var2 = this.c;
        x57 x57Var = e47Var2.g;
        boolean z4 = true;
        if (message.what == 1) {
            fp8 fp8Var = e47Var2.s;
            e47Var2.t();
            j2c T0 = e47Var2.t.T0();
            e47Var2.t();
            fp8 c = fp8Var.c(T0, e47Var2.t.R0(), e47Var2.s.k);
            e47Var2.s = c;
            boolean z5 = this.a;
            boolean z6 = this.b;
            fp8 b0 = x57Var.b0(c);
            w37 w37Var = x57Var.b;
            fp8 a0 = x57Var.a0(b0);
            ncc nccVar3 = a0.F;
            j2c j2cVar2 = a0.j;
            zu5 L = w37Var.L();
            pt ptVar2 = (pt) w37Var.c;
            int i3 = 0;
            while (i3 < L.size()) {
                b37 b37Var2 = (b37) L.get(i3);
                try {
                    if (!w37Var.X(b37Var2)) {
                        e47Var = e47Var2;
                        z = z5;
                        zu5Var = L;
                        ptVar = ptVar2;
                        i = i3;
                    } else {
                        w37Var.y0();
                        kv2 kv2Var = (kv2) ptVar2.get(b37Var2);
                        kv2Var.getClass();
                        j2c j2cVar3 = kv2Var.h;
                        w37Var.y0();
                        kv2 kv2Var2 = (kv2) ptVar2.get(b37Var2);
                        kv2Var2.getClass();
                        ncc nccVar4 = kv2Var2.i;
                        if (z5 && j2cVar2.equals(j2cVar3)) {
                            z2 = z4;
                        } else {
                            z2 = false;
                        }
                        if (z6 && nccVar3.equals(nccVar4)) {
                            nccVar = nccVar4;
                            z3 = z4;
                        } else {
                            nccVar = nccVar4;
                            z3 = false;
                        }
                        e01 Q = w37Var.Q(b37Var2);
                        if (Q != null) {
                            i2 = Q.d();
                        } else if (!e47Var2.g(b37Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                        w37Var.y0();
                        kv2 kv2Var3 = (kv2) ptVar2.get(b37Var2);
                        w37Var.y0();
                        kv2 kv2Var4 = (kv2) ptVar2.get(b37Var2);
                        w37Var.y0();
                        kv2 kv2Var5 = (kv2) ptVar2.get(b37Var2);
                        if (kv2Var5 != null) {
                            uo8Var = kv2Var5.e;
                        } else {
                            uo8Var = null;
                        }
                        e47Var2.t();
                        uo8 a = y4f.a(uo8Var, e47Var2.t.q());
                        zu5Var = L;
                        try {
                            a37 a37Var = b37Var2.e;
                            a37Var.getClass();
                            z = z5;
                            b37Var = b37Var2;
                            boolean z7 = z2;
                            e47Var = e47Var2;
                            ptVar = ptVar2;
                            int i4 = i2;
                            i = i3;
                            try {
                                a37Var.h(i4, a0, a, z7, z3);
                                if (z7) {
                                    j2cVar = j2cVar3;
                                } else {
                                    j2cVar = j2cVar2;
                                }
                                if (z3) {
                                    nccVar2 = nccVar;
                                } else {
                                    nccVar2 = nccVar3;
                                }
                                w37Var.y0();
                                kv2 kv2Var6 = (kv2) ptVar.get(b37Var);
                                if (kv2Var6 != null) {
                                    kv2Var6.h = j2cVar;
                                    kv2Var6.i = nccVar2;
                                }
                            } catch (DeadObjectException unused) {
                                x57Var.b.g0(b37Var);
                                i3 = i + 1;
                                z5 = z;
                                ptVar2 = ptVar;
                                L = zu5Var;
                                e47Var2 = e47Var;
                                z4 = true;
                            } catch (RemoteException e) {
                                e = e;
                                lqd.g("MediaSessionImpl", "Exception in " + b37Var, e);
                                i3 = i + 1;
                                z5 = z;
                                ptVar2 = ptVar;
                                L = zu5Var;
                                e47Var2 = e47Var;
                                z4 = true;
                            }
                        } catch (DeadObjectException unused2) {
                            e47Var = e47Var2;
                            z = z5;
                            ptVar = ptVar2;
                            i = i3;
                            b37Var = b37Var2;
                            x57Var.b.g0(b37Var);
                            i3 = i + 1;
                            z5 = z;
                            ptVar2 = ptVar;
                            L = zu5Var;
                            e47Var2 = e47Var;
                            z4 = true;
                        } catch (RemoteException e2) {
                            e = e2;
                            e47Var = e47Var2;
                            z = z5;
                            ptVar = ptVar2;
                            i = i3;
                            b37Var = b37Var2;
                            lqd.g("MediaSessionImpl", "Exception in " + b37Var, e);
                            i3 = i + 1;
                            z5 = z;
                            ptVar2 = ptVar;
                            L = zu5Var;
                            e47Var2 = e47Var;
                            z4 = true;
                        }
                    }
                } catch (DeadObjectException unused3) {
                    e47Var = e47Var2;
                    z = z5;
                    zu5Var = L;
                } catch (RemoteException e3) {
                    e = e3;
                    e47Var = e47Var2;
                    z = z5;
                    zu5Var = L;
                }
                i3 = i + 1;
                z5 = z;
                ptVar2 = ptVar;
                L = zu5Var;
                e47Var2 = e47Var;
                z4 = true;
            }
            boolean z8 = z4;
            this.a = z8;
            this.b = z8;
            return;
        }
        zad.d(message.what, "Invalid message what=");
    }
}
