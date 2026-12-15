package defpackage;

import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
public final class e47 extends Handler {
    public boolean a;
    public boolean b;
    public final g47 c;

    public e47(g47 g47Var, Looper looper) {
        super(looper);
        this.c = g47Var;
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
        g47 g47Var;
        boolean z;
        bv5 bv5Var;
        pt ptVar;
        int i;
        d37 d37Var;
        boolean z2;
        pcc pccVar;
        boolean z3;
        int i2;
        wo8 wo8Var;
        l2c l2cVar;
        pcc pccVar2;
        g47 g47Var2 = this.c;
        z57 z57Var = g47Var2.g;
        boolean z4 = true;
        if (message.what == 1) {
            hp8 hp8Var = g47Var2.s;
            g47Var2.t();
            l2c T0 = g47Var2.t.T0();
            g47Var2.t();
            hp8 c = hp8Var.c(T0, g47Var2.t.R0(), g47Var2.s.k);
            g47Var2.s = c;
            boolean z5 = this.a;
            boolean z6 = this.b;
            hp8 b0 = z57Var.b0(c);
            y37 y37Var = z57Var.b;
            hp8 a0 = z57Var.a0(b0);
            pcc pccVar3 = a0.F;
            l2c l2cVar2 = a0.j;
            bv5 L = y37Var.L();
            pt ptVar2 = (pt) y37Var.c;
            int i3 = 0;
            while (i3 < L.size()) {
                d37 d37Var2 = (d37) L.get(i3);
                try {
                    if (!y37Var.X(d37Var2)) {
                        g47Var = g47Var2;
                        z = z5;
                        bv5Var = L;
                        ptVar = ptVar2;
                        i = i3;
                    } else {
                        y37Var.y0();
                        kv2 kv2Var = (kv2) ptVar2.get(d37Var2);
                        kv2Var.getClass();
                        l2c l2cVar3 = kv2Var.h;
                        y37Var.y0();
                        kv2 kv2Var2 = (kv2) ptVar2.get(d37Var2);
                        kv2Var2.getClass();
                        pcc pccVar4 = kv2Var2.i;
                        if (z5 && l2cVar2.equals(l2cVar3)) {
                            z2 = z4;
                        } else {
                            z2 = false;
                        }
                        if (z6 && pccVar3.equals(pccVar4)) {
                            pccVar = pccVar4;
                            z3 = z4;
                        } else {
                            pccVar = pccVar4;
                            z3 = false;
                        }
                        e01 Q = y37Var.Q(d37Var2);
                        if (Q != null) {
                            i2 = Q.d();
                        } else if (!g47Var2.g(d37Var2)) {
                            break;
                        } else {
                            i2 = 0;
                        }
                        y37Var.y0();
                        kv2 kv2Var3 = (kv2) ptVar2.get(d37Var2);
                        y37Var.y0();
                        kv2 kv2Var4 = (kv2) ptVar2.get(d37Var2);
                        y37Var.y0();
                        kv2 kv2Var5 = (kv2) ptVar2.get(d37Var2);
                        if (kv2Var5 != null) {
                            wo8Var = kv2Var5.e;
                        } else {
                            wo8Var = null;
                        }
                        g47Var2.t();
                        wo8 a = a5f.a(wo8Var, g47Var2.t.q());
                        bv5Var = L;
                        try {
                            c37 c37Var = d37Var2.e;
                            c37Var.getClass();
                            z = z5;
                            d37Var = d37Var2;
                            boolean z7 = z2;
                            g47Var = g47Var2;
                            ptVar = ptVar2;
                            int i4 = i2;
                            i = i3;
                            try {
                                c37Var.h(i4, a0, a, z7, z3);
                                if (z7) {
                                    l2cVar = l2cVar3;
                                } else {
                                    l2cVar = l2cVar2;
                                }
                                if (z3) {
                                    pccVar2 = pccVar;
                                } else {
                                    pccVar2 = pccVar3;
                                }
                                y37Var.y0();
                                kv2 kv2Var6 = (kv2) ptVar.get(d37Var);
                                if (kv2Var6 != null) {
                                    kv2Var6.h = l2cVar;
                                    kv2Var6.i = pccVar2;
                                }
                            } catch (DeadObjectException unused) {
                                z57Var.b.g0(d37Var);
                                i3 = i + 1;
                                z5 = z;
                                ptVar2 = ptVar;
                                L = bv5Var;
                                g47Var2 = g47Var;
                                z4 = true;
                            } catch (RemoteException e) {
                                e = e;
                                nqd.g("MediaSessionImpl", "Exception in " + d37Var, e);
                                i3 = i + 1;
                                z5 = z;
                                ptVar2 = ptVar;
                                L = bv5Var;
                                g47Var2 = g47Var;
                                z4 = true;
                            }
                        } catch (DeadObjectException unused2) {
                            g47Var = g47Var2;
                            z = z5;
                            ptVar = ptVar2;
                            i = i3;
                            d37Var = d37Var2;
                            z57Var.b.g0(d37Var);
                            i3 = i + 1;
                            z5 = z;
                            ptVar2 = ptVar;
                            L = bv5Var;
                            g47Var2 = g47Var;
                            z4 = true;
                        } catch (RemoteException e2) {
                            e = e2;
                            g47Var = g47Var2;
                            z = z5;
                            ptVar = ptVar2;
                            i = i3;
                            d37Var = d37Var2;
                            nqd.g("MediaSessionImpl", "Exception in " + d37Var, e);
                            i3 = i + 1;
                            z5 = z;
                            ptVar2 = ptVar;
                            L = bv5Var;
                            g47Var2 = g47Var;
                            z4 = true;
                        }
                    }
                } catch (DeadObjectException unused3) {
                    g47Var = g47Var2;
                    z = z5;
                    bv5Var = L;
                } catch (RemoteException e3) {
                    e = e3;
                    g47Var = g47Var2;
                    z = z5;
                    bv5Var = L;
                }
                i3 = i + 1;
                z5 = z;
                ptVar2 = ptVar;
                L = bv5Var;
                g47Var2 = g47Var;
                z4 = true;
            }
            boolean z8 = z4;
            this.a = z8;
            this.b = z8;
            return;
        }
        bbd.d(message.what, "Invalid message what=");
    }
}
